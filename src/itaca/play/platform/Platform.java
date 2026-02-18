package itaca.play.platform;

import itaca.play.content.*;
import itaca.play.exceptions.ExistingMovieException;
import itaca.play.util.FileUtils;

import java.util.*;

public class Platform {
    private String name;
    private List<Content> content;
    private Map<Content, Integer> visualizations;

    public Platform(String name) {
        this.name = name;
        this.content = new ArrayList<>();
        this.visualizations = new HashMap<>();
    }

    public void addContent(Content element) {
        Content content = this.searchTitle(element.getTitle());

        if (content != null) {
            throw new ExistingMovieException(element.getTitle());
        }
        FileUtils.writeContent(element);
        this.content.add(element);
    }

    public void reproduce(Content content){
        int currentVisualizations = visualizations.getOrDefault(content, 0);
        System.out.println("Reproduced " + content.getTitle() + " " + currentVisualizations);

        this.countVisualizations(content);
        content.reproduce();
    }

    private void countVisualizations(Content content){
        int currentCount = visualizations.getOrDefault(content, 0);
        visualizations.put(content, currentCount + 1);
    }

    public List<Content> getContent() {
        return content;
    }

    public List<Movie> getMovies() {
        return content.stream()
                .filter(content -> content instanceof Movie)
                .map(filterContent -> (Movie) filterContent)
                .toList();
    }

    public List<Documentary> getDocumentary() {
        return content.stream()
                .filter(content -> content instanceof Documentary)
                .map(filterContent -> (Documentary) filterContent)
                .toList();
    }

    public List<String> getTitles() {
        //classic for loop
        //for (int i = 0; i < content.size(); i++) {
        //    System.out.println(content.get(i).getTitle());
        //}

        // Functional programming
        // Lambda function for for each (more efficient for loop)
        //content.forEach(content -> System.out.println(content.getTitle()));

        //New logic to return data
        return content.stream()
                .map(Content::getTitle)
                .toList();
    }

    public void deleteTitle(Content title){
        this.content.remove(title);
    }

    public Content searchTitle(String title) {
        //Classic for loop
        //for (Content movie : content) {
        //    if (movie.getTitle().equalsIgnoreCase(title)) {
        //        return movie;
        //    }
        //}

        //Functional programming
        //stream function
        return content.stream()
                .filter(content -> content.getTitle().equalsIgnoreCase(title))
                .findFirst()
                .orElse(null);

        // return null;
    }

    public List<ContentSummary> getSummary(){
        return content.stream()
                .map(content -> new ContentSummary(content.getTitle(), content.getDuration(), content.getGender()))
                .toList();
    }

    public List<Content> searchByGender(Gender gender) {

        return content.stream()
                .filter(content -> content.getGender().equals(gender))
                .toList();
    }

    public List<Promo> getPromoContent() {
        return content.stream()
                .filter(content -> content instanceof Promo)
                .map(promoContent -> (Promo) promoContent)
                .toList();
    }

    public int getTotalDuration() {
        return content.stream()
                .mapToInt(Content::getDuration)
                .sum();
    }

    public List<Content> getPopularMovies(int limit) {
        return content.stream()
                .sorted(Comparator.comparingDouble(Content::getRating).reversed())
                .limit(limit)
                .toList();
    }

    public List<Content> getTopRatedMovies() {
        return content.stream()
                .filter( movie -> movie.getRating() >= 4)
                .toList();
    }

    public Content getLongestMovie() {
        return content.stream()
                .max(Comparator.comparingInt(Content::getDuration))
                .orElse(null);
    }

    public Content getShortestMovie() {
        return content.stream()
                .min(Comparator.comparingInt(Content::getDuration))
                .orElse(null);
    }

    public String getName() {
        return name;
    }
}
