package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class ConcurrentSet {

    private final AtomicInteger atomicCounter = new AtomicInteger(0);
    private final Set<String> concurrentSet = ConcurrentHashMap.newKeySet();
    private final List<Thread> threads = new ArrayList<>();

    public ConcurrentSet(){
        initializeThreads(concurrentSet);
        for(String el : concurrentSet){
            Thread thread = new Thread(()->{
                String threadName = Thread.currentThread().getName();

                while (true){

                    atomicCounter.incrementAndGet();

                    System.out.println("Работает поток: " + threadName);

                    if(concurrentSet.remove(threadName)){
                        System.out.println(threadName + " - поток удален");
                    }
                    if(concurrentSet.isEmpty()){
                        break;
                    }else{
                        Thread.yield();
                    }
                }

            }, el);
            threads.add(thread);
        }
    }

    private void initializeThreads(Set<String> set){
        for (int i = 1; i<=32; i++){
            set.add("Thread-" + i);
        }
    }

    public void startThreads(){
        for(Thread thread : threads){
            thread.start();
        }
    }

    public void joinThreads() throws InterruptedException {
        for(Thread thread : threads){
            thread.join();
        }
    }

    public AtomicInteger getAtomicCounter() {
        return atomicCounter;
    }

}

