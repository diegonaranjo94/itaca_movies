package itaca.play.util;

import itaca.play.content.Content;
import itaca.play.content.Documentary;
import itaca.play.content.Gender;
import itaca.play.content.Movie;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FileUtils {

    public static final String FILE_NAME = "content.txt";
    public static final String SEPARATOR = "|";

    public static void writeContent(Content content) {
        String line = String.join(SEPARATOR,
                content.getTitle(),
                String.valueOf(content.getDuration()),
                content.getGender().name(),
                String.valueOf(content.getRating()),
                content.getReleaseDate().toString()
        );

        String finalLine;

        if (content instanceof Documentary documentary) {
            finalLine = "DOCUMENTARY" + SEPARATOR + line + SEPARATOR + documentary.getNarrator();
        } else {
            finalLine = "MOVIE" + SEPARATOR + line;
        }

        try {
            Files.writeString(Paths.get(FILE_NAME),
                    finalLine + System.lineSeparator(),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    public static List<Content> readContent() {
        List<Content> moviesFromFile = new ArrayList<>();

        try {
            List<String> lines = Files.readAllLines(Paths.get(FILE_NAME));

            lines.forEach(line -> {
                String[] data = line.split("\\" + SEPARATOR);

                String contentType = data[0];

                if (("MOVIE".equals(contentType) && data.length == 6) || ("DOCUMENTARY".equals(contentType) && data.length == 7)) {
                    String title = data[1];
                    int duration = Integer.parseInt(data[2]);
                    Gender gender = Gender.valueOf(data[3].toUpperCase());
                    double rating = data[4].isBlank() ? 0 : Double.parseDouble(data[4]);
                    LocalDate date = LocalDate.parse(data[5]);

                    Content content;

                    if ("MOVIE".equals(contentType)) {
                        content = new Movie(title, duration, gender, rating);
                    } else {
                        String narrator = data[6];
                        content = new Documentary(title, duration, gender, rating, narrator);
                    }

                    content.setReleaseDate(date);

                    moviesFromFile.add(content);
                }
            });
        } catch (IOException e) {
            System.out.println("Error reading content.txt: " + e.getMessage());
        }
        return moviesFromFile;
    }
}
