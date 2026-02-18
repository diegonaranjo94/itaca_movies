package itaca.play;

import itaca.play.content.*;
import itaca.play.platform.Platform;
import itaca.play.util.FileUtils;
import itaca.play.util.ScannerUtils;

import java.util.List;

public class Main {

    public static final String VERSION = "1.0.0";
    public static final String APP_NAME = "Itaca Play";

    //menu options
    public static final int ADD_CONTENT = 1;
    public static final int SHOW_ALL = 2;
    public static final int FIND_TITLE = 3;
    public static final int FIND_GENDER = 4;
    public static final int GET_POPULARS = 5;
    public static final int GET_TOP_POPULARS = 6;
    public static final int GET_BY_TYPE = 7;
    public static final int GET_LONGEST = 8;
    public static final int GET_SHORTEST = 9;
    public static final int REPRODUCE_CONTENT = 10;
    public static final int DELETE = 11;
    public static final int EXIT = 12;

    public static void main(String[] args) {
        System.out.println(APP_NAME + " " + VERSION);

        Platform platform = new Platform(APP_NAME);

        CreateContent(platform);

        System.out.println("Mas de " + platform.getTotalDuration() + " minutes of content");

        platform.getPromoContent().forEach(promo -> System.out.println(promo.promote()));

        while (true) {
            int choseOption = ScannerUtils.capturNumber("""
                    Type the option you need:
                    1. Add content
                    2. Show all
                    3. Search by title
                    4. Search by Gender
                    5. Get populars
                    6. Get top populars
                    7. Get content by type
                    8. Get longest content
                    9. Get shortest content
                    10. Reproduce
                    11. Delete
                    12. Exit
                    """);

            System.out.println("Chosen option: " + choseOption);

            switch (choseOption) {
                case ADD_CONTENT -> {
                    int contentType = ScannerUtils.capturNumber("\n" + "What type of content would you like to add? \n  1. for movie \n  2. for documentary");
                    String name = ScannerUtils.capturText("Name to add: ");
                    Gender gender = ScannerUtils.captureGender("Gender to add: ");
                    int duration = ScannerUtils.capturNumber("Duration: ");
                    double rating = ScannerUtils.capturDouble("Rating: ");

                    try {
                        if (contentType == 1) {
                            platform.addContent(new Movie(name, duration, gender, rating));
                        } else {
                            String narrator = ScannerUtils.capturText("Narrator: ");
                            platform.addContent(new Documentary(name, duration, gender, rating, narrator));
                        }
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                }
                case SHOW_ALL -> {
                    List<ContentSummary> contentSummaries = platform.getSummary();
                    contentSummaries.forEach(summary -> System.out.println(summary.title()));
                }
                case FIND_TITLE -> {
                    String title = ScannerUtils.capturText("Title to search: ");
                    Content content = platform.searchTitle(title);

                    if(content != null) {
                        System.out.println(content.getInfo());
                    } else {
                        System.out.println(title + " not found.");
                    }
                }
                case FIND_GENDER -> {
                    Gender gender = ScannerUtils.captureGender("Gender to search: ");
                    List<Content> contentByGender = platform.searchByGender(gender);
                    System.out.println(contentByGender.size() + " movies found for gender " + gender + ":" + "\n");

                    contentByGender.forEach(content -> System.out.println(content.getInfo() + "\n"));
                }
                case GET_POPULARS -> {
                    int moviesToShow = ScannerUtils.capturNumber("Movies to show: ");
                    List<Content> popularContent = platform.getPopularMovies(moviesToShow);
                    popularContent.forEach(content -> System.out.println(content.getInfo() + "\n"));
                }
                case GET_TOP_POPULARS -> {
                    System.out.println("\n" + "Top movies are: ");
                    List<Content> topContents = platform.getTopRatedMovies();
                    topContents.forEach(content -> System.out.println(content.getInfo() + "\n"));
                }

                case GET_BY_TYPE -> {
                    int contentType = ScannerUtils.capturNumber("\n" + "What type of content would you like to search? \n  1. for movie \n  2. for documentary");

                    if (contentType == 1) {
                        List<Movie> movies =  platform.getMovies();
                        movies.forEach(movie -> System.out.println(movie.getInfo() + "\n"));
                    } else {
                        List<Documentary> documentaries = platform.getDocumentary();
                        documentaries.forEach(documentary -> System.out.println(documentary.getInfo() + "\n"));
                    }
                }
                case GET_LONGEST -> {
                    System.out.println("\n" + "Longest movies to show: ");
                    Content longestContent = platform.getLongestMovie();

                    if(longestContent != null) {
                        System.out.println(longestContent.getInfo());
                    } else {
                        System.out.println("Error 500");
                    }
                }
                case GET_SHORTEST -> {
                    System.out.println("Shortest movies to show: ");
                    Content shortestContent = platform.getShortestMovie();

                    if (shortestContent != null) {
                        System.out.println(shortestContent.getInfo());
                    } else  {
                        System.out.println("Error 500");
                    }
                }
                case REPRODUCE_CONTENT -> {
                    String name = ScannerUtils.capturText("Name of content to reproduce: ");
                    Content content = platform.searchTitle(name);

                    if(content != null) {
                        platform.reproduce(content);
                    } else  {
                        System.out.println(name + " not found.");
                    }
                }
                case DELETE -> {
                    String title = ScannerUtils.capturText("Title to delete: ");
                    Content content = platform.searchTitle(title);

                    if(content != null) {
                        platform.deleteTitle(content);
                        System.out.println(title + " deleted.");
                    } else {
                        System.out.println(title + " not found.");
                    }
                }
                case EXIT -> System.exit(0);
            }

        }

    }

    private static void CreateContent(Platform platform) {

        platform.getContent().addAll(FileUtils.readContent());

    }

}
