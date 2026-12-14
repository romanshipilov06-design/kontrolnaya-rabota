public class Main {
    public static void main(String[] args) {

        Cinema cinema = new Cinema();

        Movie m1 = new Movie("F1", "наруто",
                "Фантастика", 50, 12);

        Movie m2 = new Movie("F2", "блич",
                "Фантастика", 60, 12);

        Movie m3 = new Movie("F3", "биби",
                "Драма", 20, 12);

        Movie m4 = new Movie("F4", "Шрек",
                "Мультфильм", 80, 6);

        Movie m5 = new Movie("F5", "67",
                "Мультфильм", 67, 6);

        Movie m6 = new Movie("F6", "роблоксбой",
                "Драма", 228, 18);

        cinema.add(m1);
        cinema.add(m2);
        cinema.add(m3);
        cinema.add(m4);
        cinema.add(m5);
        cinema.add(m6);

        System.out.println("Все фильмы:");
        cinema.getAll().forEach(System.out::println);

        System.out.println("\nПоиск F1:");
        System.out.println(cinema.findByCode("F1").orElse(null));

        System.out.println("\nПоиск F100:");
        System.out.println(cinema.findByCode("F100"));

        System.out.println("\nФантастика короче 160 минут:");
        System.out.println(
                cinema.titlesShorterThan("Фантастика", 160)
        );

        System.out.println("\nГруппировка по возрасту:");
        cinema.groupByAgeLimit().forEach((age, movies) ->
                System.out.println(age + "+ : " + movies)
        );

        System.out.println("\nУдаление F6:");
        System.out.println(cinema.remove("F6"));

        try {
            Movie invalid = new Movie(
                    "", "Тест", "Драма", -10, 20
            );
        } catch (IllegalArgumentException e) {
            System.out.println("\nОшибка конструктора: " + e.getMessage());
        }

        try {
            cinema.add(new Movie(
                    "F1", "Другой фильм", "Комедия", 100, 12
            ));
        } catch (IllegalArgumentException e) {
            System.out.println("\nОшибка добавления: " + e.getMessage());
        }
    }
}