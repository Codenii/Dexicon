package app.dexicon.models;

import java.util.List;

public class Species {
    private int id;
    private int nationalDexNumber;
    private String name;
    private Generation generation;
    private List<Type> types;
    private List<Ability> abilities;

    public Species() {
    }

    public Species(int id, int nationalDexNumber, String name, Generation generation, List<Type> types, List<Ability> abilities) {
        setId(id);
        setNatDex(nationalDexNumber);
        setName(name);
        setGen(generation);
        setTypes(types);
        setAbilities(abilities);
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

    public int getNatDex() {
        return nationalDexNumber;
    }

    public void setNatDex(int nationalDexNumber) {
        if (nationalDexNumber <= 0) {
            throw new IllegalArgumentException("National Dex Number must be positive");
        }
        this.nationalDexNumber = nationalDexNumber;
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

    public List<Type> getTypes() {
        return types;
    }

    public void setTypes(List<Type> types) {
        this.types = types;
    }

    public List<Ability> getAbilities() {
        return abilities;
    }

    public void setAbilities(List<Ability> abilities) {
        this.abilities = abilities;
    }
}
