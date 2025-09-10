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
        MovieInfoDTO movieInfoDTO = MovieInfoService.getMovieInfo("Godzilla");
        System.out.println(movieInfoDTO);
    }
}