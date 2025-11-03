package ulpgc.software.application;

import ulpgc.software.model.Movie;
import ulpgc.software.tasks.HistogramBuilder;
import ulpgc.software.viewmodel.Histogram;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        List <Movie> movies = new RemoteMovieReader(Main::fromTsv).getMovies();
        Histogram histogram = new HistogramBuilder(movies).build(Movie::year);
        for (int bin : histogram)
            System.out.println(bin + ": " + histogram.count(bin));

    }

    private static Movie fromTsv(String l) {
        return fromTsv(l.split("\t"));
    }

    private static Movie fromTsv(String[] split) {
        return new Movie(split[2], toInt(split[5]), toInt(split[7]));
    }


    private static int toInt(String s) {
        if(s.equals("\\N")) {return 0;}
        return Integer.parseInt(s);
    }

}
