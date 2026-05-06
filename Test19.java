class Game {
    void play() {
        System.out.println("Playing a game...");
    }
}

// Cricket subclass
class Cricket extends Game {
    void play() {
        System.out.println("Playing Cricket 🏏");
    }
}

// Football subclass
class Football extends Game {
    void play() {
        System.out.println("Playing Football ⚽");
    }
}

// Hockey subclass
class Hockey extends Game {
    void play() {
        System.out.println("Playing Hockey 🏑");
    }
}

// Main class
public class Test19{
    public static void main(String[] args) {

        // Parent reference
        Game g;

        // Cricket
        g = new Cricket();
        g.play();

        // Football
        g = new Football();
        g.play();

        // Hockey
        g = new Hockey();
        g.play();
    }
}