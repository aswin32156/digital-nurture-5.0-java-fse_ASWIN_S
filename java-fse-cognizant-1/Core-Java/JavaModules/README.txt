To compile and run the Java modules:

1. Compile the com.utils module:
   javac -d mods/com.utils com.utils/module-info.java com.utils/com/utils/StringUtils.java

2. Compile the com.greetings module:
   javac --module-path mods -d mods/com.greetings com.greetings/module-info.java com.greetings/com/greetings/Main.java

3. Run the application:
   java --module-path mods -m com.greetings/com.greetings.Main
