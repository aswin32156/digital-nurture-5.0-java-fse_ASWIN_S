import java.util.concurrent.Executors;
import java.util.stream.IntStream;

public class VirtualThreadsExample {
    public static void main(String[] args) throws InterruptedException {
        long start = System.currentTimeMillis();

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            IntStream.range(0, 100_000).forEach(i -> {
                executor.submit(() -> {
                    System.out.println("Virtual thread " + i + " running on " + Thread.currentThread());
                });
            });
        }

        long end = System.currentTimeMillis();
        System.out.println("Launched 100,000 virtual threads in " + (end - start) + "ms");
    }
}
