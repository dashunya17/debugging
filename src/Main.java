import java.util.Scanner;

public class Main {
    private static final boolean DEBUG = true;

    public static void main(String[] args) {
        debug("Начало программы");
        System.out.println("Введите сколько у вас денег: ");
        Scanner in = new Scanner(System.in);
        int money = in.nextInt();
        debug("Получено денег "+ money);

        System.out.println("Введите цену за шоколадку: ");
        int price = in.nextInt();
        debug("Получена цена " + price);

        System.out.println("Введите кол-во обёрток для получения 1 шоколадки: ");
        int wrap = in.nextInt();
        debug("Введено количество обёрток "+ wrap);
        int priceChocolates = money/price;
        debug("Количество шоколадок за деньги: " + priceChocolates);
        System.out.println(priceChocolates + " получите шоколадок за деньги");
        int total = priceChocolates;
        int wrappers = priceChocolates;

        debug("Цикл для обмена обёрток");
        while (wrappers >= wrap){
            int newChovolates = wrappers / wrap;
            debug("Новых шоколадок " + newChovolates);
            total += newChovolates;
            debug("Всего шоколадок " + total);
            wrappers = wrappers%wrap + newChovolates;
        }
        debug("Конец цикла обмена ");
        System.out.println(total +" получите всего шоколадок ");
        debug("Конец программы ");
    }
    private static void debug(String message){
        if(DEBUG){
            System.out.println("[DEBUG]" + message );
        }
    }
}