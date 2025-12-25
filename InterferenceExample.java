import java.util.concurrent.atomic.AtomicInteger;
/**
 * Пример демонстрации проблемы гонки данных и её решения
 * Показывает корректную работу с общими ресурсами в многопоточной среде
 */
class InterferenceExample {
    /** Целевое значение для остановки потоков */
    private static final int HUNDRED_MILLION = 100_000_000;
    /** Счетчик для контроля остановки потоков */
    private AtomicInteger counter = new AtomicInteger();
    /**
     * Проверяет условие остановки потоков
     *
     * @return true если достигнуто целевое значение, иначе false
     */
    boolean stop() {
        return counter.incrementAndGet() > HUNDRED_MILLION;
    }
    /**
     * Основной метод примера
     * Запускает два потока для инкрементирования и выводит результаты
     *
     * @throws InterruptedException если потоки были прерваны
     */
    void example() throws InterruptedException {
        // Создаем и запускаем два потока
        InterferenceThread thread1 = new InterferenceThread(this);
        InterferenceThread thread2 = new InterferenceThread(this);
        System.out.println("Запуск двух потоков для инкрементирования...");
        long startTime = System.currentTimeMillis();
        thread1.start();
        thread2.start();
        // Ожидаем завершения потоков
        thread1.join();
        thread2.join();
        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;
        // Выводим результаты
        System.out.println("Ожидаемое значение: " + HUNDRED_MILLION);
        System.out.println("Фактический результат: " + thread1.getI());
        System.out.println("Время выполнения: " + duration + " мс");
        // Проверяем корректность результата
        if (thread1.getI() == HUNDRED_MILLION) {
            System.out.println("Результат корректен! Потерь данных нет.");
        } else {
            System.out.println("Ошибка! Потеря данных: " + (HUNDRED_MILLION - thread1.getI()));
        }
    }
}