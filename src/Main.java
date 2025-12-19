//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int salary = 15000;
        int total = 0;
        int i = 0;
        while (total < 2_459_000) {
            total += salary;
            i++;
        }
        System.out.println("Месяц " + i + ", сумма накоплений равна " + total + " рублей");

        i = 1;
        while (i <= 10) {
            System.out.print(i + " ");
            i++;
        }
        System.out.println();
        i--;
        for (;i >= 1; i--) {
            System.out.print(i + " ");
        }
        System.out.println();

        int population = 12_000_000;
        for (int y = 0; y <= 10; y++) {
            population += population / 1000 * (17 - 8);
            System.out.println("Год " + y + ", численность населения составляет " + population);
        }

        int month = 0;
        int deposit = 15_000;
        while (deposit < 12_000_000) {
            month++;
            deposit *= 1.07;
            System.out.println("Месяц " + month + ", накоплено " + deposit);
        }
        // Пожалуй, правильнее было бы использовать здесь переменную float для точности вычислений, но в целочисленных ответ более... приятен для восприятия, поэтому оставил в таком виде

        deposit = 15_000;
        month = 0;
        while (deposit < 12_000_000) {
            month++;
            deposit *= 1.07;
            if (month % 6 == 0) {
                System.out.println("Месяц " + month + ", накоплено " + deposit);
            }
        }

        deposit = 15_000;
        month = 0;
        while (month < 108) {
            month++;
            deposit *= 1.07;
            if (month % 6 == 0) {
                System.out.println("Месяц " + month + ", накоплено " + deposit);
            }
        }

        int friday = 3;
        while (friday <= 31){
            System.out.println("Сегодня пятница, " + friday + "-е число. Необходимо подготовить отчет");
            friday += 7;
        }

        int startCount = 1825;
        int endCount = 2125;
        int cometYear = 0;
        do {
            cometYear += 79;
            if (cometYear >= startCount && cometYear <= endCount){
                System.out.println(cometYear);
            }
        } while (cometYear <= endCount);
    }
}