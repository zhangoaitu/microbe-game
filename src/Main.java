// Main — главный класс, с которого начинается выполнение программы.
public class Main {

    public static void main(String[] args) {

        // Создаём чашку с названием Dish A и вместимостью 12 микробов.
        PetriDish dish = new PetriDish("Dish A", 12);

        // Создаём пять микробов двух разных видов.
        // У некоторых высокая энергия, чтобы показать деление.
        Microbe m1 = new Microbe("Zhangir", "E.coli", 100, 1.0);
        Microbe m2 = new Microbe("Bob", "E.coli", 100, 1.0);
        Microbe m3 = new Microbe("Tiny", "E.coli", 80, 0.5);
        Microbe m4 = new Microbe("Spike", "Bacillus", 100, 10.0);
        Microbe m5 = new Microbe("Heavy", "Bacillus", 100, 8.0);

        // Создаём микроба с неправильными значениями.
        // Конструктор должен автоматически заменить их допустимыми.
        Microbe invalid = new Microbe("", "E.coli", 500, -3);

        // Показываем, что получилось после проверки неправильных значений.
        System.out.println("Invalid microbe:");
        System.out.println(invalid);

        // Добавляем пять основных микробов в чашку.
        dish.add(m1);
        dish.add(m2);
        dish.add(m3);
        dish.add(m4);
        dish.add(m5);

        // Показываем начальное состояние чашки.
        System.out.println("\nInitial dish:");
        dish.printReport();

        // Запускаем восемь шагов симуляции.
        for (int i = 1; i <= 8; i++) {

            // На первом шаге кормим всех микробов.
            // Потом они будут тратить энергию и постепенно умирать.
            if (i == 1) {
                System.out.println("\nFeeding microbes...");
                dish.feedAll(30);
            }

            // Продвигаем симуляцию на один шаг.
            // Метод вернёт число добавленных дочерних микробов.
            int daughters = dish.tick();

            System.out.println("\nDaughters added: " + daughters);

            // Печатаем состояние чашки после каждого шага.
            dish.printReport();

            // Удаляем мёртвых микробов, чтобы освободить ячейки массива.
            int removed = dish.removeDead();

            if (removed > 0) {
                System.out.println("Dead microbes removed: " + removed);
            }
        }

        // В конце показываем итоговые результаты.
        System.out.println("\n========== FINAL RESULTS ==========");

        // Краткая информация о чашке.
        System.out.println(dish);

        // Самый сильный живой микроб.
        System.out.println("Strongest microbe:");
        System.out.println(dish.strongest());

        // Средняя энергия живых микробов.
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}