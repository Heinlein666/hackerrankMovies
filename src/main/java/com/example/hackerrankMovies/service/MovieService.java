package com.example.hackerrankMovies.service;

import com.example.hackerrankMovies.client.HackerrankMovieClient;
import com.example.hackerrankMovies.model.Movie;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * MovieService aggregates paginated results from the external API (via client)
 * and exposes business-level operations:
 *   1) fetch all movies by a given title across all pages
 *   2) fetch a single movie by imdbId within the same title search space
 *
 * Implementation note:
 * - We fetch the first page to determine totalPages,
 *   then iterate with a standard for loop for clarity.
 */
@Service
public class MovieService {

    private final HackerrankMovieClient client;

    public MovieService(HackerrankMovieClient client) {
        this.client = client;
    }

    /**
     * Fetch all movies that match a given title across all pages.
     *
     * @param title the search keyword for the external API ("Title" field)
     * @return aggregated list of Movie; empty if title is blank or calls fail
     */
    public List<Movie> fetchAllMoviesByTitle(String title) {
        List<Movie> all = new ArrayList<>();
        if (title == null || title.isBlank()) {
            return all;
        }

        // First request to determine total pages
        JSONObject firstPage = client.fetchPage(title, 1);
        if (firstPage == null) return all;

        int totalPages = ((Number) firstPage.get("total_pages")).intValue();
        processPage(firstPage, all);

        // Loop through remaining pages
        for (int page = 2; page <= totalPages; page++) {
            JSONObject pageJson = client.fetchPage(title, page);
            if (pageJson != null) {
                processPage(pageJson, all);
            }
        }

        return all;
    }

    /**
     * Fetch a single movie by imdbId by scanning all pages.
     * Since the API does not support imdbId search directly, we
     * iterate over all pages and return once found.
     *
     * @param imdbId the target imdbId
     * @return Movie if found; otherwise null
     */
    public Movie fetchMovieByImdbId(String imdbId) {
        if (imdbId == null || imdbId.isBlank()) {
            return null;
        }

        // We need to try multiple possible titles because API is title-based.
        // For simplicity, we can iterate with a broad keyword, e.g. "waterworld"
        // OR fetch all movies by empty keyword (depends on API behavior).
        String title = "waterworld"; // fixed search term for this assignment

        JSONObject firstPage = client.fetchPage(title, 1);
        if (firstPage == null) return null;

        int totalPages = ((Number) firstPage.get("total_pages")).intValue();
        Movie found = findInPage(firstPage, imdbId);
        if (found != null) return found;

        for (int page = 2; page <= totalPages; page++) {
            JSONObject pageJson = client.fetchPage(title, page);
            if (pageJson == null) continue;
            found = findInPage(pageJson, imdbId);
            if (found != null) return found;
        }
        return null;
    }

    // Helper: process one page and append movies to list
    private void processPage(JSONObject pageJson, List<Movie> all) {
        JSONArray data = (JSONArray) pageJson.get("data");
        if (data == null) return;

        for (Object obj : data) {
            JSONObject m = (JSONObject) obj;
            String titleVal = (String) m.getOrDefault("Title", "");
            String yearVal  = String.valueOf(m.get("Year"));
            String imdbId   = (String) m.getOrDefault("imdbID", "");
            all.add(new Movie(titleVal, yearVal, imdbId));
        }
    }

    // Helper: find a movie by imdbId inside a page
    private Movie findInPage(JSONObject pageJson, String imdbId) {
        JSONArray data = (JSONArray) pageJson.get("data");
        if (data == null) return null;

        for (Object obj : data) {
            JSONObject m = (JSONObject) obj;
            String id = (String) m.get("imdbID");
            if (Objects.equals(imdbId, id)) {
                String titleVal = (String) m.getOrDefault("Title", "");
                String yearVal  = String.valueOf(m.get("Year"));
                return new Movie(titleVal, yearVal, id);
            }
        }
        return null;
    }
}
