package main.java.ru.aston.hometask4;

public class Livelock {
    static class Worker {
        private String name;
        private boolean canWork = true;

        public Worker(String name) {
            this.name = name;
        }

        public void workWith(Worker other) {
            while (canWork) {
                if (!other.canWork) {
                    System.out.println(name + " starts working");
                    canWork = false;
                } else {
                    System.out.println(name + " steps aside to let " + other.name + " work");
                    try { Thread.sleep(300); } catch (InterruptedException e) {}
                }
            }
        }
    }

    public static void main(String[] args) {
        Worker ivan = new Worker("Ivan");
        Worker alex = new Worker("Alex");

        Thread t1 = new Thread(() -> ivan.workWith(alex));
        Thread t2 = new Thread(() -> alex.workWith(ivan));

        t1.start();
        t2.start();
    }
}
