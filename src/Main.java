import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //1.Сумма и среднее массива Ввод: `n`, затем `n` целых. Вывести: сумму и среднее (с 2 знаками после запятой).
        Scanner sc = new Scanner(System.in);
/*        int sum = 0;
        int sred = 0;
        System.out.println("Введите количество элементов массива");
        int n = sc.nextInt();
        int[] ch = new int[n];
        for (int i = 0; i < n ; i++) {
            System.out.println("Введите "+ i + " элемент");
            ch[i] = sc.nextInt();
            sum += ch[i];
        }
        sred = sum / ch.length;
        System.out.println("Сумма массива " + sum);
        System.out.println("Cреднее массива " + (Math.round(sred * 100)/100));*/
        //2.Минимум, максимум и их индексы Ввод: `n`, затем `n` целых. Вывести: значения `min` и `max`, а также наименьшие индексы их вхождений.
        /*int min = Integer.MAX_VALUE;
        int indexMin = 0;
        int max = Integer.MIN_VALUE;
        int indexMax = 0;
        System.out.println("Введите количество элементов массива");
        int n = sc.nextInt();
        int[] ch = new int[n];
        for (int i = 0; i < n ; i++) {
            System.out.println("Введите "+ i + " элемент");
            ch[i] = sc.nextInt();
            if (ch[i] > max) {
                max = ch[i];
                indexMax = i;
            } else if (ch[i] < min) {
                min = ch[i];
                indexMin = i;
            }
        }
        System.out.println("Максимальное значение массива " + max + " Индекс элемента " + indexMax +" Минимальное значение массива " + min +" Индекс элемента " + indexMin);*/
        //3. Подсчёт положительных/отрицательных/нулей Ввод: `n`, затем `n` целых. Вывести: три числа — сколько `>0`, `<0` и `==0`.
/*        System.out.println("Введите количество элементов массива");
        int n = sc.nextInt();
        int[] ch = new int[n];
        int nol = 0;
        int plus = 0;
        int minus = 0;
        for (int i = 0; i < n ; i++) {
            System.out.println("Введите "+ i + " элемент");
            ch[i] = sc.nextInt();
            if (ch[i] > 0) {
                plus++;
            } else if (ch[i] == 0) {
                nol++;
            } else {
                minus++;
            }
        }
        System.out.println(">0 " + plus + " <0 " + minus + " =0 " + nol);*/
        }
    }