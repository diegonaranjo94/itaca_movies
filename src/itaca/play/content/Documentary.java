package itaca.play.content;

public class Documentary extends Content implements Promo {
    private String narrator;

    public Documentary(String title, int duration, Gender gender) {
        super(title, duration, gender);
    }

    public Documentary(String title, int duration, Gender gender, double rating, String narrator) {
        super(title, duration, gender, rating);
        this.narrator = narrator;
    }

    public void reproduce() {
        System.out.println("Reproducing documentary: " + getTitle() + " narrated by: " + getNarrator());
    }

    @Override
    public String promote() {
        return "Find the documentary " + this.getTitle() + " narrated by " + this.getNarrator() + " now in Itaca Play!";
    }

    public String getNarrator() {
        return narrator;
    }
}
