import java.util.Objects;

public class Movie {
    private final String code;
    private final String title;
    private final String genre;
    private final int durationMin;
    private final int ageLimit;

    public Movie(String code, String title, String genre,
                 int durationMin, int ageLimit) {

        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("ошибка код фильма");
        }

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("ошибка название");
        }

        if (genre == null || genre.isBlank()) {
            throw new IllegalArgumentException("ошибка жанр");
        }

        if (durationMin <= 0) {
            throw new IllegalArgumentException("Длительность меньше 0");
        }

        if (ageLimit < 0 || ageLimit > 18) {
            throw new IllegalArgumentException("Возраст не 0 до 18");
        }

        this.code = code;
        this.title = title;
        this.genre = genre;
        this.durationMin = durationMin;
        this.ageLimit = ageLimit;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public int getDurationMin() {
        return durationMin;
    }

    public int getAgeLimit() {
        return ageLimit;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Movie)) return false;

        Movie movie = (Movie) o;
        return code.equals(movie.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }

    @Override
    public String toString() {
        return title + " (" + genre + ", " +
                durationMin + " мин., " + ageLimit + "+)";
    }
}