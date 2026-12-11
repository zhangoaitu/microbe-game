// Класс PetriTests проверяет работу Microbe и PetriDish.
public class PetriTests {

    // Счётчики успешных и неуспешных проверок.
    private static int passed = 0;
    private static int failed = 0;

    // Вспомогательный метод для проверки условий.
    // name — название теста, condition — результат проверки.
    private static void check(String name, boolean condition) {

        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {

        // ==================================
        // 1. NORMAL CASES — обычные значения
        // ==================================

        Microbe m1 = new Microbe("Bob", "E.coli", 50, 1.0);

        check("normal name", m1.getName().equals("Bob"));
        check("normal energy", m1.getEnergy() == 50);
        check("normal species", m1.getSpecies().equals("E.coli"));

        // Проверяем второй конструктор с двумя параметрами.
        Microbe defaultMicrobe = new Microbe("Alex", "Bacteria");

        check("default constructor energy", defaultMicrobe.getEnergy() == 50);
        check("default constructor size", defaultMicrobe.getSize() == 1.0);

        // ==================================
        // 2. BOUNDARY CASES — граничные значения
        // ==================================

        // Проверяем минимальные и максимальные разрешённые значения.
        Microbe m2 = new Microbe("Tiny", "Bacteria", 0, 0.5);
        Microbe m3 = new Microbe("Big", "Bacteria", 100, 10.0);

        check("minimum energy", m2.getEnergy() == 0);
        check("minimum size", m2.getSize() == 0.5);
        check("maximum energy", m3.getEnergy() == 100);
        check("maximum size", m3.getSize() == 10.0);

        // ==================================
        // 3. INVALID CASES — неправильные значения
        // ==================================

        Microbe m4 = new Microbe("", "", 500, -3);

        check("invalid name", m4.getName().equals("microbe"));
        check("invalid species", m4.getSpecies().equals("unknown"));
        check("invalid energy", m4.getEnergy() == 50);
        check("invalid size", m4.getSize() == 1.0);

        // Проверяем, что неправильное новое имя не меняет старое.
        check("reject blank name", !m1.setName(""));

        // Проверяем, что неправильный размер отклоняется.
        check("reject invalid size", !m1.setSize(20.0));

        // ==================================
        // 4. EATING — проверка питания
        // ==================================

        Microbe m5 = new Microbe("Food", "E.coli", 90, 1.0);

        // Добавляем 50 энергии. Результат не должен превышать 100.
        m5.eat(50);

        check("energy capped at 100", m5.getEnergy() == 100);

        // ==================================
        // 5. DIVISION — проверка деления
        // ==================================

        Microbe m6 = new Microbe("Parent", "E.coli", 90, 1.0);

        Microbe daughter = m6.divide();

        check("division creates daughter", daughter != null);
        check("parent energy halved", m6.getEnergy() == 45);
        check("daughter generation", daughter.getGeneration() == 2);

        // ==================================
        // 6. PETRI DISH — проверка чашки
        // ==================================

        PetriDish dish = new PetriDish("Test", 2);

        check("add first microbe", dish.add(m1));
        check("add second microbe", dish.add(m2));

        // Третьего микроба добавить нельзя: вместимость равна двум.
        check(
            "dish rejects third microbe",
            !dish.add(new Microbe("Third", "E.coli"))
        );

        // Проверяем получение микробов по индексу.
        check("get valid index", dish.get(0) == m1);
        check("get invalid index", dish.get(10) == null);

        // ==================================
        // 7. FINAL RESULTS — итоги тестирования
        // ==================================

        System.out.println("\n========== TEST RESULTS ==========");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}