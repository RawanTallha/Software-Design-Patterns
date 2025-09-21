package PrototypeDesignPattern;

// Prototype interface representing Documents
interface Document extends Cloneable {
    Document clone();

    void configure();
}

class Article implements Document {
    @Override
    public Document clone() {
        return new Article();
    }

    @Override
    public void configure() {
        System.out.println("Configuring Article...");
        // Additional configuration logic
    }
}

class Report implements Document {
    @Override
    public Document clone() {
        return new Report();
    }

    @Override
    public void configure() {
        System.out.println("Configuring Report...");
        // Additional configuration logic
    }
}

class Brochure implements Document {
    @Override
    public Document clone() {
        return new Brochure();
    }

    @Override
    public void configure() {
        System.out.println("Configuring Brochure...");
        // Additional configuration logic
    }
}

public class DocGenerationSystem {
    public static void main(String[] args) {
        Document articlePrototype = new Article();
        Document reportPrototype = new Report();
        Document brochurePrototype = new Brochure();

        // Create and configure documents dynamically
        Document article = articlePrototype.clone();
        article.configure();
        Document report = reportPrototype.clone();
        report.configure();
        Document brochure = brochurePrototype.clone();
        brochure.configure();
    }
}