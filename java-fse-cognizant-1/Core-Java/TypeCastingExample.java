public class TypeCastingExample {
    public static void main(String[] args) {
        double doubleVal = 9.78;
        int intVal = (int) doubleVal;
        System.out.println("Original double: " + doubleVal);
        System.out.println("Double cast to int: " + intVal);

        int anotherInt = 100;
        double anotherDouble = anotherInt;
        System.out.println("Original int: " + anotherInt);
        System.out.println("Int cast to double: " + anotherDouble);
    }
}
