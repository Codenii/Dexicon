package app.dexicon.models;

public class DexEntry {
    public enum Status {
        CAUGHT,
        SEEN
    }

    private int id;
    private Game game;
    private Species species;
    private Status status;
    private boolean shiny;
    private int shinyCount;
    private int regionalDexNumber;

    public DexEntry() {
    }

    public DexEntry(int id, Game game, Species species, Status status, boolean shiny, int shinyCount, int regionalDexNumber) {
        setId(id);
        setGame(game);
        setSpecies(species);
        setStatus(status);
        setShiny(shiny);
        setShinyCount(shinyCount);
        setRegionalDexNum(regionalDexNumber);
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

    public Game getGame() {
        return game;
    }

    public void setGame(Game game) {
        this.game = game;
    }

    public Species getSpecies() {
        return species;
    }

    public void setSpecies(Species species) {
        this.species = species;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public boolean isShiny() {
        return shiny;
    }

    public void setShiny(boolean shiny) {
        this.shiny = shiny;
    }

    public int getShinyCount() {
        return shinyCount;
    }

    public void setShinyCount(int shinyCount) {
        if (shinyCount < 0) {
            throw new IllegalArgumentException("Shiny Count must be positive");
        }
        this.shinyCount = shinyCount;
    }

    public int getRegionalDexNum() {
        return regionalDexNumber;
    }

    public void setRegionalDexNum(int regionalDexNumber) {
        if (regionalDexNumber <= 0) {
            throw new IllegalArgumentException("Regional Dex Number must be positive");
        }
        this.regionalDexNumber = regionalDexNumber;
    }
}
