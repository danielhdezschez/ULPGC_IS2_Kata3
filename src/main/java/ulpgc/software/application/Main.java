package ulpgc.software.application;

import ulpgc.software.model.Movie;

import java.io.IOException;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        try {
            RemoteMovieReader remoteMovieReader = new RemoteMovieReader();
            List<Movie> movies = remoteMovieReader.getMovies();
            for (Movie movie : movies) {
                System.out.println(movie);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
