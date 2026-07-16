
import java.util.Scanner;

public class nalog {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int doh = 0;
        int rash = 0;
        boolean isContinue = true;

        while (isContinue) {
            showint();
            String operation = sc.nextLine();


            switch (operation) {
                case "end":
                    isContinue=false;
                    break;

                case "1":
                    //System.out.println("выбрали строку 1");
                    System.out.println("Введите сумму дохода: ");
                    doh+=Integer.parseInt(sc.nextLine());
                    break;
                case "2":
                    //System.out.println("выбрали строку 2");
                    System.out.println("Введите сумму расхода: ");
                    rash+=Integer.parseInt(sc.nextLine());
                    break;
                case "3":
                    //System.out.println("выбрали строку 3");
                    chooseTexSystem(doh,rash);
                    break;
                default:
                    System.out.println("Такой команды нет!");
            }
            }
        }
    private static int calculateSimpleTax(int doh) {
        int i = (6 * doh) / 100;
        return i;
    }

    private static int calculateCompleTax(int doh, int rash) {
        int tax = 15 * (doh - rash) / 100;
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

    private static void chooseTexSystem(int doh, int rash) {
        int tax6 = calculateSimpleTax(doh);
        int tax15 = calculateCompleTax(doh, rash);
        if (tax6 == tax15) {
            System.out.println("Можете выбрать любую систему налогообложения");
            System.out.printf("Ваш налог составит:%d рублей\n",tax6);

        } else {
            int minTax = Math.min(tax15, tax6);
            int maxTax = Math.max(tax15, tax6);
            String taxSystem= tax6< tax15?"УСН Доходы":"УСН Доходыминус расходы";
            System.out.println("Мы советуем Вам"+taxSystem);
            System.out.printf("Ваш налог составит:%d рублей\n",minTax);
            System.out.printf("Налог на другой системе:%d рублей\n",maxTax);
            System.out.printf("Экономия:%d рублей\n",maxTax-minTax);
        }

    }
}


