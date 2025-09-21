package PrototypeDesignPattern;

// Prototype interface representing player avatars
interface GameLevel extends Cloneable {
    GameLevel clone();

    void customizePlacment();
}

// Concrete implementation of the Prototype pattern for a Player Avatar
class Terrain implements GameLevel {
    @Override
    public GameLevel clone() {
        return new Terrain();
    }

    @Override
    public void customizePlacment() {
        System.out.println("Loading the terrain placment...");
        // Additional customization logic
    }
}

class Obstacles implements GameLevel {
    @Override
    public GameLevel clone() {
        return new Obstacles();
    }

    @Override
    public void customizePlacment() {
        System.out.println("Loading the obstacles placment...");
        // Additional customization logic
    }
}

class Enemy implements GameLevel {
    @Override
    public GameLevel clone() {
        return new Enemy();
    }

    @Override
    public void customizePlacment() {
        System.out.println("Loading the enemy placment...");
        // Additional customization logic
    }
}

// Client class for game avatar customization
public class GameDev {
    public static void main(String[] args) {
        GameLevel articlePrototype = new Terrain();
        GameLevel reportPrototype = new Obstacles();
        GameLevel brochurePrototype = new Enemy();

        // Create and configure documents dynamically
        GameLevel article = articlePrototype.clone();
        article.customizePlacment();
        GameLevel report = reportPrototype.clone();
        report.customizePlacment();
        GameLevel brochure = brochurePrototype.clone();
        brochure.customizePlacment();
    }
}