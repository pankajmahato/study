package com.shivam151990.multithreading.zpractice;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Runner {

    class BlockingQueue {

        private Queue<Integer> qu;
        private Lock lock;
        private Condition full;
        private Condition empty;
        private int maxCap;

        public BlockingQueue(int maxCap) {
            qu = new LinkedList<>();
            lock = new ReentrantLock();
            full = lock.newCondition();
            empty = lock.newCondition();
            this.maxCap = maxCap;
        }

        public void put(int item) throws InterruptedException {
            lock.lock();
            try {
                while (qu.size() == maxCap) {
                    System.out.println("Queue is full");
                    full.await();
                }
                System.out.println("Item added: " + item);
                qu.offer(item);
                empty.signalAll();
            } finally {
                lock.unlock();
            }
        }

        public Integer get() throws InterruptedException {
            lock.lock();
            try {
                while (qu.isEmpty()) {
                    System.out.println("Queue is Empty");
                    empty.await();
                }
                Integer ele = qu.poll();
                System.out.println("Item Removed from queue");
                full.signalAll();
                return ele;
            } finally {
                lock.unlock();
            }
        }
    }

    public static void main(String[] args) {
    }
}
