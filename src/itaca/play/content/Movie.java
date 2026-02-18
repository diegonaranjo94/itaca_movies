package itaca.play.content;

public class Movie extends Content {
    public Movie(String title, int duration, Gender gender, double rating) {
        super(title, duration, gender, rating);
    }

    @Override
    public void reproduce() {
        System.out.println("Reproducing movie: " + getTitle());
    }
}
