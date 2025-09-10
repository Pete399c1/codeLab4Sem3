package app.services;

import app.dtos.MovieInfoDTO;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class MovieInfoService {
    private static final String BASE_URL = "https://api.themoviedb.org/3/search/movie";
    private  static final String API_KEY = "9100c71914a8fc626c60552eba8d8733";

    public static MovieInfoDTO getMovieInfo(String movieName) throws IOException, InterruptedException {
        String encodedMovieName = URLEncoder.encode(movieName, StandardCharsets.UTF_8.toString());

        String encodedURL = String.format("%s?api_key=%s&language=da&query=%s", BASE_URL,API_KEY, encodedMovieName);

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
                // Parse the response body as JSON into a CityInfoDTO
                ObjectMapper objectMapper = new ObjectMapper();

                // TMDb returnerer et JSON-objekt med en "results" array
                JsonNode root = objectMapper.readTree(response.body());
                JsonNode results = root.get("results");

                // Assuming the response is an array and we want the first element
                MovieInfoDTO[] movieInfoArray = objectMapper.readValue(results.toString(), MovieInfoDTO[].class);

                if (movieInfoArray.length > 0) {
                    return movieInfoArray[0]; // Return the first movie info object
                } else {
                    throw new IOException("No movie information found for: " + movieName);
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
}
