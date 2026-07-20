import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int income = 0;
        int expenses = 0;
        boolean isContinue = true;

        while (isContinue) {
            showint();
            String operation = scanner.nextLine();


            switch (operation) {
                case "end":
                    isContinue = false;
                    break;

                case "1":
                    System.out.println("Введите сумму дохода: ");
                    income += Integer.parseInt(scanner.nextLine());
                    break;
                case "2":
                    System.out.println("Введите сумму расхода: ");
                    expenses += Integer.parseInt(scanner.nextLine());
                    break;
                case "3":
                    chooseTexSystem(income, expenses);
                    break;
                default:
                    System.out.println("Такой команды нет!");
            }
        }
    }

    private static int calculateSimpleTax(int income) {
        int tax = (6 * income) / 100;
        return tax;
    }

    private static int calculateCompleTax(int income, int expenses
    ) {
        int tax = 15 * (income - expenses) / 100;
        if (tax > 0) {
            return tax;
        } else {
            return 0;
        }
    }

    private static void showint() {
        System.out.println("Выберите операцию и введите её номер:\n" +
                "1. Добавить новый доход\n" +
                "2. Добавить новый расход\n" +
                "3. Выбрать систему налогообложения");
    }

    private static void chooseTexSystem(int income, int expenses) {
        int tax6 = calculateSimpleTax(income);
        int tax15 = calculateCompleTax(income, expenses);
        if (tax6 == tax15) {
            System.out.println("Можете выбрать любую систему налогообложения");
            System.out.printf("Ваш налог составит:%d рублей\n", tax6);

        } else {
            int minTax = Math.min(tax15, tax6);
            int maxTax = Math.max(tax15, tax6);
            String taxSystem = tax6 < tax15 ? "УСН Доходы" : "УСН Доходыминус расходы";
            System.out.println("Мы советуем Вам" + taxSystem);
            System.out.printf("Ваш налог составит:%d рублей\n", minTax);
            System.out.printf("Налог на другой системе:%d рублей\n", maxTax);
            System.out.printf("Экономия:%d рублей\n", maxTax - minTax);
        }

    }
}


