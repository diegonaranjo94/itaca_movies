package itaca.play.content;

import java.time.LocalDate;

public abstract class Content {
    private String title;
    private String description;
    private int duration;
    private Gender gender;
    private LocalDate releaseDate;
    private double rating;
    private boolean available;

    public Content(String title, int duration, Gender gender) {
        this.title = title;
        this.duration = duration;
        this.gender = gender;
        this.releaseDate = LocalDate.now();
        this.available = true;
    }

    public Content(String title, int duration, Gender gender, double rating) {
        this(title, duration, gender);
        this.rate(rating);
    }

    public abstract void reproduce();

    public String getInfo() {
        return  title + " (" + releaseDate.getYear() + ")\n" +
                "Gender: " + gender + "\n" +
                "Rating: " + rating + "/5";
    }

    public void rate(double rating) {
        if (rating >= 0 && rating <= 5) {
            this.rating = rating;
        }
    }

    public boolean isPopular() {
        return rating >= 4;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public int getDuration() {
        return duration;
    }

    public Gender getGender() {
        return gender;
    }

    public double getRating() {
        return rating;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
