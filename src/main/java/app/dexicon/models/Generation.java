package app.dexicon.models;

public class Generation {
    private int id;
    private int number;
    private String name;

    public Generation() {
    }

    public Generation(int id, int number, String name) {
        setId(id);
        setNumber(number);
        setName(name);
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

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        if (number <= 0 || number >= 11) {
            throw new IllegalArgumentException("Generation number must be between 1 and 10");
        }
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name;
    }
}
