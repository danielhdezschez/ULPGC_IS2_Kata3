package ulpgc.software.application;

import ulpgc.software.model.Movie;
import ulpgc.software.io.MovieReader;

import java.io.*;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.GZIPInputStream;

public class RemoteMovieReader implements MovieReader, Closeable {

    public static final String url = "https://datasets.imdbws.com/title.basics.tsv.gz";
    public final BufferedReader reader;

    public RemoteMovieReader() throws IOException {
        reader = createReader(createConnection());
        reader.readLine();
    }

    private BufferedReader createReader(URLConnection connection) throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(connection.getInputStream());
        GZIPInputStream gzipInputStream = new GZIPInputStream(bufferedInputStream);
        InputStreamReader inputStreamReader = new InputStreamReader(gzipInputStream);
        return new BufferedReader(inputStreamReader);
    }

    private URLConnection createConnection() throws IOException {
        URLConnection urlConnection = new URL(url).openConnection();
        urlConnection.connect();
        return urlConnection;

    }

    @Override
    public List<Movie> getMovies() throws IOException {
        List<Movie> movies = new ArrayList<>();
        while (true) {
            Movie movie = readMovieLine();
            if (movie == null) {break;}
            movies.add(movie);
        }
        return  movies;
    }

    private Movie readMovieLine() throws IOException {
        String line = this.reader.readLine();
        if (line == null) {return null;}
        Movie movie = createMovie(line);
        return movie;
    }

    private Movie createMovie(String line) {
        String[] dataMovie = line.split("\t");
        return new Movie(dataMovie[2], ToInt(dataMovie[7]));
    }

    private int ToInt(String s) {
        if(s.equals("\\N")) {return 0;}
        return Integer.parseInt(s);
    }

    @Override
    public void close() throws IOException {
        this.reader.close();
    }
}
