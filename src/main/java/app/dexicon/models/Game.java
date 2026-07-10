package app.dexicon.models;

public class Game {
    private int id;
    private String name;
    private Generation generation;

    public Game() {
    }

    public Game(int id, String name, Generation generation) {
        setId(id);
        setName(name);
        setGen(generation);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be positive");
        }
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name.trim();
    }

    public Generation getGen() {
        return generation;
    }

    public void setGen(Generation generation) {
        this.generation = generation;
    }
}
