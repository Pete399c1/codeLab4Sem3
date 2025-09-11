package app.services;

import app.dtos.MovieInfoDTO;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

public class MovieInfoService {
    private static final String URL_NAME = "https://api.themoviedb.org/3/search/movie";
    private static  final String URL_ID = "https://api.themoviedb.org/3/movie";
    private static  final  String URL_RATING = "https://api.themoviedb.org/3/discover/movie";
    private  static final String API_KEY = System.getenv("api_key");


    private static final ObjectMapper objectMapper = new ObjectMapper()
            .registerModule(new JavaTimeModule());

    public static MovieInfoDTO getMovieInfoByTitle(String movieTitle) throws IOException {
        String encodedMovieTitle = URLEncoder.encode(movieTitle, StandardCharsets.UTF_8.toString());

        String encodedURL = String.format("%s?api_key=%s&language=da&query=%s", URL_NAME,API_KEY, encodedMovieTitle);

        try {
            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest
                    .newBuilder()
                    .version(HttpClient.Version.HTTP_1_1)
                    .uri(new URI(encodedURL))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // Check if the response is successful (status code 200)
            if (response.statusCode() == HttpURLConnection.HTTP_OK) {
                // TMDb returnerer et JSON-objekt med en "results" array
                JsonNode root = objectMapper.readTree(response.body());
                JsonNode results = root.get("results");

                // Assuming the response is an array and we want the first element
                MovieInfoDTO[] movieInfoArray = objectMapper.readValue(results.toString(), MovieInfoDTO[].class);

                if (movieInfoArray.length > 0) {
                    return movieInfoArray[0]; // Return the first movie info object
                } else {
                    throw new IOException("No movie information found for: " + movieTitle);
                }
            } else {
                throw new IOException("Failed to fetch data from API. HTTP status code: " + response.statusCode());
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static MovieInfoDTO getMovieById(String idmbId) throws IOException, InterruptedException {

        String encodedURL = String.format("%s/%s?api_key=%s&language=da",URL_ID,idmbId,API_KEY);

        try {
            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest
                    .newBuilder()
                    .version(HttpClient.Version.HTTP_1_1)
                    .uri(URI.create(encodedURL))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // Check if the response is successful (status code 200)
            if (response.statusCode() == HttpURLConnection.HTTP_OK) {
                // get the object directly
                return objectMapper.readValue(response.body(), MovieInfoDTO.class);


            } else {
                throw new IOException("Failed to fetch data from API. HTTP status code: " + response.statusCode());
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    /*
    public static List<MovieInfoDTO> getByRating (double minRating, double maxRating) throws IOException, InterruptedException {
        String encodedURL = String.format(
                "%s?api_key=%s&vote_average.gte=%.1f&vote_average.lte=%.1f",
                URL_RATING, API_KEY, minRating, maxRating
        );


        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest
                .newBuilder()
                .version(HttpClient.Version.HTTP_1_1)
                .uri(URI.create(encodedURL))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == HttpURLConnection.HTTP_OK) {
            JsonNode root = objectMapper.readTree(response.body());
            JsonNode results = root.get("results");

            MovieInfoDTO[] movies = objectMapper.readValue(results.toString(), MovieInfoDTO[].class);
            return Arrays.asList(movies);
        } else {
            throw new IOException("Failed to fetch movies by rating. HTTP status code: " + response.statusCode());
        }
    }
     */

}
