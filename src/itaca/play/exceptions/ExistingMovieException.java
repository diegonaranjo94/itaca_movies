package itaca.play.exceptions;

public class ExistingMovieException  extends RuntimeException {
    public ExistingMovieException(String title) {
        super("The Content " + title + " is already exists.");
    }

}
