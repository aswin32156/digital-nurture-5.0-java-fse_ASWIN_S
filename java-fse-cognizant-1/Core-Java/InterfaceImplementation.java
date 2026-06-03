interface Playable {
    void play();
}

class Guitar implements Playable {
    @Override
    public void play() {
        System.out.println("Guitar is playing: Strum strum...");
    }
}

class Piano implements Playable {
    @Override
    public void play() {
        System.out.println("Piano is playing: Plink plonk...");
    }
}

public class InterfaceImplementation {
    public static void main(String[] args) {
        Playable guitar = new Guitar();
        Playable piano = new Piano();

        guitar.play();
        piano.play();
    }
}
