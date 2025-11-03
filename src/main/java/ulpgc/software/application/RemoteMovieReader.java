package ulpgc.software.application;

import ulpgc.software.model.Movie;
import ulpgc.software.io.MovieReader;

import java.io.*;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.zip.GZIPInputStream;

public class RemoteMovieReader implements MovieReader {

    private final Function<String, Movie> deserialize;

    public RemoteMovieReader(Function<String, Movie> deserialize) {
        this.deserialize = deserialize;
    }

    @Override
    public List<Movie> getMovies() {
        try {
            return loadFrom(new URL("https://datasets.imdbws.com/title.basics.tsv.gz"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private List<Movie> loadFrom(URL url) throws IOException {
        return loadFrom(url.openConnection());
    }

    private List<Movie> loadFrom(URLConnection connection) throws IOException {
        InputStream stream = unzip(connection.getInputStream());
        return loadFrom(stream);
    }

    private List<Movie> loadFrom(InputStream stream) throws IOException {
        return loadFrom(toReader(stream));
    }

    private List<Movie> loadFrom(BufferedReader reader) throws IOException {
        List<Movie> movies = new ArrayList<>();
        reader.readLine();
        while (true) {
            String line = reader.readLine();
            if (line == null) {break;}
            movies.add(toMovie(line));
        }
        return movies;
    }

    private Movie toMovie(String line) {
        return deserialize.apply(line);
    }

    private BufferedReader toReader(InputStream stream) {
        return new BufferedReader(new InputStreamReader(stream));
    }

    private InputStream unzip(InputStream inputStream) throws IOException {
        return new GZIPInputStream(new BufferedInputStream(inputStream));
    }

}
