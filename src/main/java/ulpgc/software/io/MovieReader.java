package ulpgc.software.io;

import ulpgc.software.model.Movie;

import java.io.IOException;
import java.util.List;

public interface MovieReader {
    List<Movie> getMovies() throws IOException;
}
