package com.example.hackerrankMovies.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Movie model class.
 * This class represents a single movie item with three attributes:
 *   - title   (movie title)
 *   - year    (release year)
 *   - imdbId  (unique IMDB identifier)
 *
 * Notes:
 * - Use @JsonProperty to map JSON keys from the external API
 *   ("Title", "Year", "imdbID") to Java fields in camelCase.
 * - Returning JSON from our API will also use camelCase naming.
 */
public class Movie {
    @JsonProperty("Title")
    private String title;

    @JsonProperty("Year")
    private String year;

    @JsonProperty("imdbID")
    private String imdbId;

    public Movie() {}

    public Movie(String title, String year, String imdbId) {
        this.title = title;
        this.year = year;
        this.imdbId = imdbId;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getYear() { return year; }
    public void setYear(String year) { this.year = year; }

    public String getImdbId() { return imdbId; }
    public void setImdbId(String imdbId) { this.imdbId = imdbId; }

    @Override
    public String toString() {
        return "Movie{title='" + title + "', year='" + year + "', imdbId='" + imdbId + "'}";
    }
}
