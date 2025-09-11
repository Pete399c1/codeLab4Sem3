package app.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSetter;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class MovieInfoDTO {
    private String Id;
    private String title;
    private  String overview;
    private LocalDate releaseDate;

    public String getReleaseYear(){
        if(releaseDate != null){
            return String.valueOf(releaseDate.getYear());
        }else {
            return null;
        }
    }
}
