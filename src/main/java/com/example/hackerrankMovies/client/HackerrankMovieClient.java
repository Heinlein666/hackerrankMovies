package com.example.hackerrankMovies.client;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

/**
 * Client for calling the external HackerRank Movie API.
 * Responsible only for:
 *   - building the request URL
 *   - performing the HTTP request
 *   - returning the parsed JSONObject
 */
@Component
public class HackerrankMovieClient {

    private static final String BASE_URL = "https://jsonmock.hackerrank.com/api/movies/search/";
    private final RestTemplate restTemplate;
    private final JSONParser parser = new JSONParser();

    public HackerrankMovieClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public JSONObject fetchPage(String title, int page) {
        try {
            URI uri = UriComponentsBuilder.fromHttpUrl(BASE_URL)
                    .queryParam("Title", title)
                    .queryParam("page", page)
                    .build(true)
                    .toUri();

            String body = restTemplate.getForObject(uri, String.class);
            if (body == null) return null;

            return (JSONObject) parser.parse(body);
        } catch (Exception e) {
            return null;
        }
    }
}
