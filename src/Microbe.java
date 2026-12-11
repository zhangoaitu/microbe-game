// Класс Microbe описывает одного микроба.
public class Microbe {

    // Поля хранят характеристики микроба.
    // private означает, что напрямую из других классов к ним обратиться нельзя.
    private String name;
    private final String species; // final: вид задаётся при создании и больше не меняется.
    private int energy;
    private double size;
    private int generation;
    private boolean alive;

    // Первый конструктор вызывается при создании нового микроба.
    // Он принимает все четыре начальные характеристики.
    public Microbe(String name, String species, int energy, double size) {

        // Проверяем имя: оно не должно быть null или пустым.
        // Если имя неправильное, используем "microbe".
        if (name != null && !name.isBlank()) {
            this.name = name;
        } else {
            this.name = "microbe";
        }

        // Вид тоже должен быть заполнен.
        // Если его нет, записываем "unknown".
        if (species != null && !species.isBlank()) {
            this.species = species;
        } else {
            this.species = "unknown";
        }

        // Энергия может находиться только в диапазоне от 0 до 100.
        // Если значение вне диапазона, устанавливаем 50.
        if (energy >= 0 && energy <= 100) {
            this.energy = energy;
        } else {
            this.energy = 50;
        }

        // Размер должен быть от 0.5 до 10.0 включительно.
        // Если размер неправильный, устанавливаем 1.0.
        if (size >= 0.5 && size <= 10.0) {
            this.size = size;
        } else {
            this.size = 1.0;
        }

        // Каждый новый микроб начинает с первого поколения.
        this.generation = 1;

        // При создании микроб считается живым.
        this.alive = true;
    }

    // Второй конструктор позволяет создать микроба,
    // передав только имя и вид.
    // this(...) вызывает первый конструктор с энергией 50 и размером 1.0.
    public Microbe(String name, String species) {
        this(name, species, 50, 1.0);
    }

    // Геттеры возвращают значения private-полей.
    // Они позволяют другим классам получать информацию о микробе.

    public String getName() {
        return name;
    }

    public String getSpecies() {
        return species;
    }

    public int getEnergy() {
        return energy;
    }

    public double getSize() {
        return size;
    }

    public int getGeneration() {
        return generation;
    }

    // Для boolean-поля alive используется метод isAlive().
    public boolean isAlive() {
        return alive;
    }

    // Изменяем имя микроба.
    // Если новое имя пустое или null, ничего не меняем и возвращаем false.
    public boolean setName(String name) {
        if (name == null || name.isBlank()) {
            return false;
        }

        this.name = name;
        return true;
    }

    // Изменяем размер микроба.
    // Разрешены только значения от 0.5 до 10.0.
    public boolean setSize(double size) {
        // Такая проверка также отклоняет Double.NaN.
        if (!(size >= 0.5 && size <= 10.0)) {
            return false;
        }

        this.size = size;
        return true;
    }

    // Метод eat() отвечает за получение энергии из еды.
    // food — количество получаемой энергии.
    public boolean eat(int food) {

        // Мёртвый микроб или неположительное количество еды
        // не могут изменить энергию.
        if (!alive || food <= 0) {
            return false;
        }

        // Проверяем, не превысит ли энергия 100.
        // Сравниваем food с 100 - energy, чтобы избежать переполнения int.
        if (food >= 100 - energy) {
            energy = 100;
        } else {
            energy += food;
        }

        return true;
    }

    // Метаболизм показывает, сколько энергии микроб тратит за один ход.
    // Math.ceil округляет результат вверх до целого числа.
    public int metabolism() {
        return (int) Math.ceil(size * 3);
    }

    // Метод live() моделирует один шаг жизни микроба.
    public void live() {

        // Если микроб уже мёртв, ничего не делаем.
        if (!alive) {
            return;
        }

        // Микроб теряет энергию в соответствии со своим метаболизмом.
        energy -= metabolism();

        // Если энергия закончилась, микроб умирает.
        if (energy <= 0) {
            energy = 0;
            alive = false;
        }
    }

    // Микроб может делиться, если он жив и имеет минимум 80 энергии.
    public boolean canDivide() {
        return alive && energy >= 80;
    }

    // Метод divide() создаёт дочерний микроб.
    public Microbe divide() {

        // Если микроб не может делиться, возвращаем null.
        if (!canDivide()) {
            return null;
        }

        // Родитель отдаёт половину своей энергии.
        // Целочисленное деление округляет результат вниз.
        energy = energy / 2;

        // Создаём нового микроба.
        // Его имя получает суффикс с номером следующего поколения.
        Microbe daughter = new Microbe(
            name + "-g" + (generation + 1),
            species,
            energy,
            size
        );

        // Устанавливаем дочернему микробу следующее поколение.
        daughter.generation = generation + 1;

        // Возвращаем созданного микроба.
        return daughter;
    }

    // toString() определяет, как микроб будет выглядеть при выводе в консоль.
    @Override
    public String toString() {

        // Превращаем boolean alive в понятный текст.
        String status;

        if (alive) {
            status = "alive";
        } else {
            status = "dead";
        }

        // String.format позволяет красиво расположить значения в одной строке.
        return String.format(
            "%-12s %-10s gen %d | energy %d | size %.1f | %s",
            name, species, generation, energy, size, status
        );
    }
}