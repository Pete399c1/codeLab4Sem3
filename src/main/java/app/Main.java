package app;


import app.config.HibernateConfig;

import app.dtos.MovieInfoDTO;
import app.services.MovieInfoService;
import jakarta.persistence.EntityManagerFactory;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        MovieInfoDTO movieInfoDTO = MovieInfoService.getMovieInfoByTitle("Godzilla");
        //System.out.println(movieInfoDTO);

        MovieInfoDTO movieInfoDTO1 = MovieInfoService.getMovieById("tt15398776");
        //System.out.println(movieInfoDTO1.getOverview());

        MovieInfoDTO movieInfoDTO2 = MovieInfoService.getMovieById("tt0241527");
        //System.out.println(movieInfoDTO2);

        //List<MovieInfoDTO> movieInfoDTO3 = MovieInfoService.getByRating(8.5,9.0);
        //System.out.println(movieInfoDTO3);
    }
}