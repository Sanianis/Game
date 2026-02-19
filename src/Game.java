import java.util.Random;
import java.util.Scanner;

public class Game {
    public static void main(String []arg){
        Random random = new Random();

        System.out.println("Игра \"Кинуть кости\"");
        System.out.println("Отгадайте число от 1 до 100");
        System.out.println("Команда: RESULT - показать статистику\n");

        int attempts = 0;
        int best = Integer.MAX_VALUE;
        Scanner scanner = new Scanner(System.in);

        while (true) {
            int randomNum = random.nextInt(100) + 1;
            System.out.println("Введите число (1-100) или команду:");
            boolean gamewon = false;
            while (!gamewon) {
                String input = scanner.nextLine().trim();
                if (input.equalsIgnoreCase("Result")) {
                    System.out.println("Статистика: \nРезультат " + attempts);
                    if (best == Integer.MAX_VALUE) {
                        System.out.println("Игра не сыграна");
                    } else {
                        System.out.println("Лучший результат " + best);

                    }
                    continue;
                }
                try {
                    int num = Integer.parseInt(input);
                    attempts++;

                    if (num < 1 || num > 100) {
                        System.out.println("Введите число от 1 до 100");
                        continue;

                    }
                    if (num == randomNum) {
                        gamewon = true;
                        if (attempts < best) {
                            best = attempts;
                            System.out.println("Новый рекорд!");

                        }
                        System.out.println("Вы угадали!");
                        System.out.println("Результат " + attempts);
                        System.out.println("Лучший результат " + best);
                        attempts = 0;
                    } else if (num < randomNum) {
                        System.out.println("Я сам в шоке, но, загаданное число больше, брат");
                    } else {
                        System.out.println("Не ожидал от тебя такого. Загаданное число меньше, брат");
                    }
                }
                catch (NumberFormatException e){
                    System.out.println("Неизвестная команда");
                }
            }
        }



    }
}
