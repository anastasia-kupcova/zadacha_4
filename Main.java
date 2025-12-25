/**
 * Лаунчер для запуска примера многопоточного инкрементирования
 */
public class Main {
    /**
     * Главный метод приложения
     *
     * @param args аргументы командной строки (не используются)
     * @throws InterruptedException если поток был прерван
     */
    public static void main(String[] args) throws InterruptedException {
        new InterferenceExample().example();
    }
}