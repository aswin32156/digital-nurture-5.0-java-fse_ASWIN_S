import java.lang.reflect.Method;

class SampleClass {
    private String message;

    public SampleClass() {
        this.message = "Hello from SampleClass!";
    }

    public void greet(String name) {
        System.out.println("Hello, " + name + "!");
    }

    public void printMessage() {
        System.out.println(message);
    }
}

public class ReflectionExample {
    public static void main(String[] args) throws Exception {
        Class<?> clazz = Class.forName("SampleClass");
        Object instance = clazz.getDeclaredConstructor().newInstance();

        Method[] methods = clazz.getDeclaredMethods();
        System.out.println("Methods in SampleClass:");
        for (Method method : methods) {
            System.out.println(" - " + method.getName() +
                    " (Parameters: " + method.getParameterCount() + ")");
        }

        System.out.println();
        Method greetMethod = clazz.getMethod("greet", String.class);
        greetMethod.invoke(instance, "Alice");

        Method printMethod = clazz.getMethod("printMessage");
        printMethod.invoke(instance);
    }
}
