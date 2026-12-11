// Класс PetriDish представляет чашку Петри.
public class PetriDish {

    // Название чашки. final означает, что его нельзя изменить после создания.
    private final String label;

    // Массив хранит микробов.
    // В отличие от ArrayList, размер массива нельзя увеличить после создания.
    private final Microbe[] slots;

    // count показывает, сколько ячеек массива занято микробами.
    private int count;

    // tickNumber хранит номер текущего шага времени.
    private int tickNumber;

    // Конструктор создаёт чашку Петри с названием и вместимостью.
    public PetriDish(String label, int capacity) {

        // Проверяем название чашки.
        if (label != null && !label.isBlank()) {
            this.label = label;
        } else {
            this.label = "dish";
        }

        // Вместимость должна быть от 1 до 100.
        // Если значение неправильное, создаём массив на 10 ячеек.
        if (capacity >= 1 && capacity <= 100) {
            slots = new Microbe[capacity];
        } else {
            slots = new Microbe[10];
        }

        // В начале чашка пустая, а время равно нулю.
        count = 0;
        tickNumber = 0;
    }

    // Геттеры возвращают информацию о чашке.
    public String getLabel() {
        return label;
    }

    public int getCount() {
        return count;
    }

    public int getTickNumber() {
        return tickNumber;
    }

    // Вместимость равна длине массива.
    public int getCapacity() {
        return slots.length;
    }

    // Добавляет микроба в первую свободную ячейку массива.
    public boolean add(Microbe m) {

        // Нельзя добавить null или микроба в заполненную чашку.
        if (m == null || count >= slots.length) {
            return false;
        }

        // Записываем микроба в ячейку с индексом count.
        slots[count] = m;

        // Увеличиваем количество микробов на один.
        count++;

        return true;
    }

    // Возвращает микроба по индексу.
    public Microbe get(int index) {

        // Проверяем, существует ли такой индекс среди занятых ячеек.
        if (index < 0 || index >= count) {
            return null;
        }

        return slots[index];
    }

    // Кормит каждого микроба одинаковым количеством еды.
    public void feedAll(int portion) {

        // Проходим по всем занятым ячейкам массива.
        for (int i = 0; i < count; i++) {
            slots[i].eat(portion);
        }
    }

    // Один tick — один шаг жизни всей колонии.
    public int tick() {

        // Увеличиваем номер шага времени.
        tickNumber++;

        // Запоминаем количество микробов ДО начала обработки.
        // Благодаря этому новые дочерние микробы не будут обработаны в этом tick.
        int before = count;

        // Сначала каждый существовавший микроб проживает один шаг.
        for (int i = 0; i < before; i++) {
            slots[i].live();
        }

        // Счётчик успешно добавленных дочерних микробов.
        int daughtersAdded = 0;

        // Затем проверяем возможность деления у тех же микробов,
        // которые находились в чашке до начала tick.
        for (int i = 0; i < before; i++) {

            // divide() вернёт нового микроба или null.
            Microbe daughter = slots[i].divide();

            // Если дочь создана и успешно добавлена в чашку,
            // увеличиваем счётчик.
            if (daughter != null && add(daughter)) {
                daughtersAdded++;
            }
        }

        // Возвращаем количество добавленных дочерних микробов.
        return daughtersAdded;
    }

    // Считает количество живых микробов.
    public int countAlive() {
        int aliveCount = 0;

        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                aliveCount++;
            }
        }

        return aliveCount;
    }

    // Находит живого микроба с наибольшим количеством энергии.
    public Microbe strongest() {

        // Пока самый сильный микроб не найден.
        Microbe strongest = null;

        for (int i = 0; i < count; i++) {

            Microbe current = slots[i];

            // Мёртвых микробов не учитываем.
            if (current.isAlive()) {

                // Если это первый живой микроб или у него больше энергии,
                // запоминаем его как самого сильного.
                if (strongest == null ||
                    current.getEnergy() > strongest.getEnergy()) {

                    strongest = current;
                }
            }
        }

        return strongest;
    }

    // Вычисляет среднюю энергию только живых микробов.
    public double averageEnergy() {
        int totalEnergy = 0;
        int aliveCount = 0;

        for (int i = 0; i < count; i++) {

            if (slots[i].isAlive()) {
                totalEnergy += slots[i].getEnergy();
                aliveCount++;
            }
        }

        // Если живых микробов нет, возвращаем 0.0.
        if (aliveCount == 0) {
            return 0.0;
        }

        // Приводим totalEnergy к double,
        // чтобы получить дробный результат при делении.
        return (double) totalEnergy / aliveCount;
    }

    // Удаляет мёртвых микробов и сдвигает живых влево.
    public int removeDead() {

        int removed = 0;

        // newCount показывает позицию, куда записывать следующего живого микроба.
        int newCount = 0;

        // Перебираем все занятые ячейки.
        for (int i = 0; i < count; i++) {

            if (slots[i].isAlive()) {

                // Переносим живого микроба в начало массива,
                // если перед ним были мёртвые.
                slots[newCount] = slots[i];
                newCount++;

            } else {

                // Если микроб мёртв, увеличиваем количество удалённых.
                removed++;
            }
        }

        // Очищаем старые ячейки, которые больше не используются.
        for (int i = newCount; i < count; i++) {
            slots[i] = null;
        }

        // Обновляем количество микробов.
        count = newCount;

        return removed;
    }

    // Печатает подробный отчёт о чашке и каждом микробе.
    public void printReport() {

        // Сначала выводим общую информацию.
        System.out.println(
            "\n--- " + label +
            " | tick " + tickNumber +
            " | " + countAlive() + " alive / " +
            count + " in dish (capacity " + slots.length + ") ---"
        );

        // Затем выводим каждого микроба.
        for (int i = 0; i < count; i++) {
            System.out.println("  " + slots[i]);
        }
    }

    // Возвращает краткую информацию о чашке.
    @Override
    public String toString() {
        return String.format(
            "%s: %d/%d microbes, %d alive, avg energy %.1f",
            label, count, slots.length, countAlive(), averageEnergy()
        );
    }
}