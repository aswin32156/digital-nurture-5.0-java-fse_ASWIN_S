public class UsingJavap {
    public int add(int a, int b) {
        return a + b;
    }

    public void greet(String name) {
        System.out.println("Hello, " + name);
    }

    public static void main(String[] args) {
        System.out.println("Compile this class, then run: javap -c UsingJavap");
    }
}
