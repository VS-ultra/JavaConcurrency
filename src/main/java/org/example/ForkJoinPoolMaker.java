package org.example;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ForkJoinPool;

public class ForkJoinPoolMaker {

    private final ForkJoinPool pool = new ForkJoinPool();

    private final List<Integer> list1 = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    private final List<Integer> list2 = List.of(11,12,13,14,15,16,17,18,19,20);


    public ForkJoinPoolMaker(){}

    public CompletableFuture<Integer> calcAsync(){
        CompletableFuture<Integer> task1 = CompletableFuture.supplyAsync(() ->
                        list1.parallelStream()
                                .mapToInt(n->{
                                    System.out.println("Задача 1 в потоке: " + Thread.currentThread().getName());
                                    return n*n;
                                })
                                .sum(),
                pool
        );

        CompletableFuture<Integer> task2 = CompletableFuture.supplyAsync(() ->
                        list2.parallelStream()
                                .mapToInt(n->{
                                    System.out.println("Задача 2 в потоке: " + Thread.currentThread().getName());
                                    return n*n-n;
                                })
                                .sum(),
                pool
        );

        return task1.thenCombineAsync(task2, (x, y) -> {
            System.out.println("Сложение результатов в потоке: " + Thread.currentThread().getName());
            return x + y;
        },pool);
    }
    public int calculateAndGet(){
        return calcAsync().join();
    }
}
