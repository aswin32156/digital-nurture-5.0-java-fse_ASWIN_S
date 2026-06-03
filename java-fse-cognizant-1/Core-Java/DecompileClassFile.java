public class DecompileClassFile {
    private String secret = "hidden";

    public String getSecret() {
        return secret;
    }

    public void displayMessage(String msg) {
        System.out.println("Message: " + msg);
    }

    public static void main(String[] args) {
        DecompileClassFile obj = new DecompileClassFile();
        obj.displayMessage("Compile me, then open DecompileClassFile.class in a decompiler.");
    }
}
