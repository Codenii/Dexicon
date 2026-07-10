package app.dexicon.db;

import app.dexicon.models.Ability;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public interface AbilityInterface {
  Ability create(Ability ability);

  Optional<Ability> findById(int id);

  Optional<Ability> findByName(String name);

  List<Ability> findAll();

  void update(Ability ability);

  void delete(int id);

  boolean existsByName(String name);
}

public class AbilityDAO implements AbilityInterface {

  private final DataSource dataSource;

  public AbilityDAO(DataSource dataSource) {
    this.dataSource = dataSource;
  }

  @Override
  public Ability create(Ability ability) {
    String sql = "INSERT INTO abilites (name) VALUES (?)";

    try (Connection conn = dataSource.getConnection();
        PreparedStatement statement = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
      statement.setString(1, ability.getName());

      int affectedRows = statement.executeUpdate();

      if (affectedRows == 0) {
        throw new SQLException("Creating ability failed");
      }

      try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
        if (generatedKeys.next()) {
          ability.setId(generatedKeys.getInt(1));
        } else {
          throw new SQLException("Creating ability failed. No ID obtained");
        }
      }
    } catch (SQLException e) {
      throw new RuntimeException("Error creating ability:", e);
    }

    return ability;
  }

  @Override
  public Optional<Ability> findById(int id) {
    String sql = "SELECT id, name FROM abilities WHERE id = ?";

    try (Connection conn = dataSource.getConnection();
        PreparedStatement statement = conn.prepareStatement(sql)) {
      statement.setInt(1, id);

      try (ResultSet rs = statement.executeQuery()) {
        if (rs.next()) {
          return Optional.of(mapRowToAbility(rs));
        }
        return Optional.empty();
      }
    } catch (SQLException e) {
      throw new RuntimeException("Error finding ability by ID:", e);
    }
  }

  @Override
  public Optional<Ability> findByName(String name) {
    String sql = "SELECT id, name FROM abilites WHERE name = ?";

    try (Connection conn = dataSource.getConnection();
        PreparedStatement statement = conn.prepareStatement(sql)) {

      statement.setString(1, name);

      try (ResultSet rs = statement.executeQuery()) {
        if (rs.next()) {
          return Optional.of(mapRowToAbility(rs));
        }
        return Optional.empty();
      }
    } catch (SQLException e) {
      throw new RuntimeException("Error finding ability by name:", e);
    }
  }

  @Override
  public List<Ability> findAll() {
    String sql = "SELECT id, name FROM abilities";
    List<Ability> abilities = new ArrayList<>();

    try (Connection conn = dataSource.getConnection();
        PreparedStatement statement = conn.prepareStatement(sql);
        ResultSet rs = statement.executeQuery()) {

      while (rs.next()) {
        abilities.add(mapRowToAbility(rs));
      }
    } catch (SQLException e) {
      throw new RuntimeException("Error finding all abilites:", e);
    }

    return abilites;
  }

  @Override
  public void update(Ability ability) {
    String sql = "UPDATE abilites SET name = ? WHERE id = ?";

    try (Connection conn = dataSource.getConnection();
        PreparedStatement statement = conn.prepareStatement(sql)) {

      statement.setString(1, ability.getName());
      statement.setInt(2, ability.getId());

      int affectedRows = statement.executeUpdate();

      if (affectedRows == 0) {
        throw new SQLException("Upating ability failed");
      }
    } catch (SQLException e) {
      throw new RuntimeException("Error updating ability:", e);
    }
  }

  @Override
  public void delete(int id) {
    String sql = "DELETE FROM abilites WHERE id = ?";

    try (Connection conn = dataSource.getConnection();
        PreparedStatement statement = conn.prepareStatement(sql)) {

      statement.setInt(1, id);

      int affectedRows = statement.executeUpdate();

      if (affectedRows == 0) {
        throw new SQLException("Deleting ability failed");
      }
    } catch (SQLException e) {
      throw new RuntimeException("Error deleting ability:", e);
    }
  }

  @Override
  public boolean existsByName(String name) {
    return findByName(name).isPresent();
  }

  private Ability mapRowToAbility(ResultSet rs) throws SQLException {
    Ability ability = new Ability();
    ability.setId(rs.getInt("id"));
    ability.setName(rs.getString("name"));

    return ability;
  }
}
