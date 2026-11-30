package org.example;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        try (Scanner console = new Scanner(System.in)) {
            System.out.println("1 — ConcurrentSet");
            System.out.println("2 — ForkJoinPoolMaker");
            System.out.println("3 — Демон-поток");

            if (!console.hasNextLine()) {
                return;
            }

            switch (console.nextLine().trim()) {
                case "1":
                    ConcurrentSet worker = new ConcurrentSet();
                    worker.startThreads();
                    worker.joinThreads();
                    System.out.println("Количество итераций потоков: "
                            + worker.getAtomicCounter());
                    break;
                case "2":
                    ForkJoinPoolMaker maker = new ForkJoinPoolMaker();
                    System.out.println("Запускаем вычисления...");
                    int finalResult = maker.calculateAndGet();
                    System.out.println("Final result: " + finalResult);
                    break;
                case "3":
                    System.out.println("Если вам хотите завершить работу, то введите: shutdown");
                    new DeamonWorker().LoaderDeamon(console);
                    break;
                default:
                    System.out.println("Выберите 1, 2 или 3.");
            }
        }
    }
}