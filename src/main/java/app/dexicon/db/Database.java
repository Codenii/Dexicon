package app.dexicon.db;

import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {
  private static Database instance;
  private Connection connection;
  private static final String DB_DIR =
      System.getProperty("user.home") + File.separator + ".dexicon";
  private static final String DB_FILE = DB_DIR + File.separator + "dexicon.db";
  private static final String JDBC_URL = "jdbc:sqlite:" + DB_FILE;

  private AbilityDAO abilityDAO;
  private DexEntryDAO dexEntryDAO;
  private GameDAO gameDAO;
  private GenerationDAO generationDAO;
  private HuntDAO huntDAO;
  private SpeciesDAO speciesDAO;
  private TypeDAO typeDAO;

  private Database() throws SQLException, IOException {
    initDbDirectory();
    connect();
    initSchema();
  }

  public static synchronized Database getInstance() throws SQLException, IOException {
    if (instance == null) {
      instance = new Database();
    }
    return instance;
  }

  public Connection getConnection() {
    return connection;
  }

  private void initDbDirectory() throws IOException {
    File dir = new File(DB_DIR);
    if (!dir.exists()) {
      if (!dir.mkdirs()) {
        throw new IOException("Failed to create database directory: " + DB_DIR);
      }
    }
  }

  private void initSchema() throws SQLException {
    abilityDAO.createTable();
    typeDAO.createTable();
    generationDAO.createTable();
    speciesDAO.createTable();
    gameDAO.createTable();
    dexEntryDAO.createTable();
    huntDAO.createTable();
  }

  private void connect() throws SQLException {
    connection = DriverManager.getConnection(JDBC_URL);
    try (Statement statement = connection.createStatement()) {
      statement.execute("PRAGMA foreign_keys = ON;");
    }

    // Create DAO instances
    this.abilityDAO = new AbilityDAO(connection);
    this.dexEntryDAO = new DexEntryDAO(connection);
    this.gameDAO = new GameDAO(connection);
    this.generationDAO = new GenerationDAO(connection);
    this.huntDAO = new HuntDAO(connection);
    this.speciesDAO = new SpeciesDAO(connection);
    this.typeDAO = new TypeDAO(connection);
  }

  public void close() {
    if (connection != null) {
      try {
        connection.close();
      } catch (SQLException e) {
        System.err.println("Error closing database: " + e.getMessage());
      }
    }
  }

  public AbilityDAO getAbilityDAO() {
    return abilityDAO;
  }

  public DexEntryDAO getDexEntryDAO() {
    return dexEntryDAO;
  }

  public GameDAO getGameDAO() {
    return gameDAO;
  }

  public GenerationDAO getGenerationDAO() {
    return generationDAO;
  }

  public HuntDAO getHuntDAO() {
    return huntDAO;
  }

  public SpeciesDAO getSpeciesDAO() {
    return speciesDAO;
  }

  public TypeDAO getTypeDAO() {
    return typeDAO;
  }
}
