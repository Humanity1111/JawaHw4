package main.java.ru.aston.hometask4;

public class OneTwoPrint {
    private static final Object lock = new Object();
    private static boolean turnOne = true;

    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            while (true) {
                synchronized (lock) {
                    while (!turnOne) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                    System.out.println("1");
                    try {
                        Thread.sleep(300);
                    } catch (InterruptedException e) {
                    }
                    turnOne = false;
                    lock.notify();
                }
            }
        });

        Thread t2 = new Thread(() -> {
            while (true) {
                synchronized (lock) {
                    while (turnOne) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                    System.out.println("2");
                    try {
                        Thread.sleep(300);
                    } catch (InterruptedException e) {
                    }
                    turnOne = true;
                    lock.notify();
                }
            }
        });

        t1.start();
        t2.start();
    }
}
