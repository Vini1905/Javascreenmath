import br.com.alura.screenmatch.calculos.RecommendationFilter;
import br.com.alura.screenmatch.calculos.TimeCalculator;
import br.com.alura.screenmatch.modelos.Movie;
import br.com.alura.screenmatch.modelos.Series;
import br.com.alura.screenmatch.modelos.Episode;

public class Principal {
    static void main() {
        Movie myMovie = new Movie();
        myMovie.setName( "O Poderoso chefão");
        myMovie.setReleaseDate(1970);
        myMovie.setTotalMinutes(180);
        myMovie.getTotalMinutes();
        System.out.println("Duração do filme: " +myMovie.getTotalMinutes());

        myMovie.exhibitsTechnicalFile();
        myMovie.rates(8);
        myMovie.rates(9);
        System.out.println(myMovie.getTotalRating());
        System.out.println(myMovie.catchAverage());
//        myMovie.sumOfRatings =10;
//        myMovie.totalRating=1;
//        System.out.println(myMovie.catchAverage());
        Series lost = new Series();
        lost.setName("Lost");
        lost.setReleaseDate(2008);
        lost.exhibitsTechnicalFile();
        lost.setSeasons(10);
        lost.setEpisodesPerSeason(10);
        lost.setMinutesPerEpisode(50);
        System.out.println("Duração para maratonar a série:"+lost.getTotalMinutes());

        Movie newMovie = new Movie();
        newMovie.setName( "Avatar");
        newMovie.setReleaseDate(2008);
        newMovie.setTotalMinutes(200);
        newMovie.getTotalMinutes();

        TimeCalculator calculator = new TimeCalculator();
        calculator.includes(myMovie);
        calculator.includes(newMovie);
        calculator.includes(lost);
        System.out.println(calculator.getTimeTotal());

        RecommendationFilter filter= new RecommendationFilter();
        filter.filters(myMovie);
        filter.filters(newMovie);

        Episode episode= new Episode();
        episode.setNumber(1);
        episode.setTotalViews(300);
        filter.filters(episode);
    }
}
