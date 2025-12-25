import java.util.concurrent.atomic.AtomicInteger;
/**
 * Класс для потокобезопасного инкрементирования общей переменной
 * Использует AtomicInteger для обеспечения атомарности операций
 */
public class InterferenceThread extends Thread {
    /** Ссылка на checker для проверки условия остановки */
    private final InterferenceExample checker;
    /** Атомарный счетчик для потокобезопасного инкрементирования */
    private static AtomicInteger i = new AtomicInteger();
    /**
     * Конструктор создает поток с указанным checker
     *
     * @param checker объект для проверки условия остановки
     */
    InterferenceThread(InterferenceExample checker) {
        this.checker = checker;
    }
    /**
     * Потокобезопасное увеличение счетчика на 1
     */
    private void increment() {
        i.incrementAndGet();
    }
    /**
     * Возвращает текущее значение счетчика
     *
     * @return текущее значение счетчика
     */
    int getI() {
        return i.get();
    }
    /**
     * Основной метод выполнения потока
     * Инкрементирует счетчик пока не достигнуто условие остановки
     */
    @Override
    public void run() {
        while (!checker.stop()) {
            increment();
        }
    }
}