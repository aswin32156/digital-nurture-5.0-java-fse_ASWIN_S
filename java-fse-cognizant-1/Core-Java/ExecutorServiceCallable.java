import java.util.concurrent.*;

public class ExecutorServiceCallable {
    public static void main(String[] args) throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        Callable<Integer> task1 = () -> {
            Thread.sleep(1000);
            return 10 + 20;
        };

        Callable<Integer> task2 = () -> {
            Thread.sleep(500);
            return 5 * 6;
        };

        Callable<Integer> task3 = () -> {
            Thread.sleep(1500);
            return 100 - 30;
        };

        Future<Integer> future1 = executor.submit(task1);
        Future<Integer> future2 = executor.submit(task2);
        Future<Integer> future3 = executor.submit(task3);

        System.out.println("Task 1 result: " + future1.get());
        System.out.println("Task 2 result: " + future2.get());
        System.out.println("Task 3 result: " + future3.get());

        executor.shutdown();
    }
}
