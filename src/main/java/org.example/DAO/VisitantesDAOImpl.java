package org.example.DAO;

import org.example.Model.Visitantes;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VisitantesDAOImpl implements VisitantesDAO {
    private final Connection connection;

    public VisitantesDAOImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void crear(Visitantes visitante) throws SQLException {
        // ID_Visitante (int, PRI), Nombre (varchar), Edad (int), Direccion (varchar)
        String sql = "INSERT INTO Visitantes (ID_Visitante, Nombre, Edad, Direccion) VALUES (?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, visitante.getIDVisitante());
            statement.setString(2, visitante.getNombre());
            statement.setInt(3, visitante.getEdad());
            statement.setString(4, visitante.getDireccion());
            statement.executeUpdate();
        }
    }

    @Override
    public Visitantes leer(int visitanteID) throws SQLException {
        String sql = "SELECT ID_Visitante, Nombre, Edad, Direccion FROM Visitantes WHERE ID_Visitante = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, visitanteID);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return new Visitantes(
                        resultSet.getInt("ID_Visitante"),
                        resultSet.getString("Nombre"),
                        resultSet.getInt("Edad"),
                        resultSet.getString("Direccion"));
            }
        }
        return null;
    }

    @Override
    public void actualizar(Visitantes visitante) throws SQLException {
        String sql = "UPDATE Visitantes SET Nombre = ?, Edad = ?, Direccion = ? WHERE ID_Visitante = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, visitante.getNombre());
            statement.setInt(2, visitante.getEdad());
            statement.setString(3, visitante.getDireccion());
            statement.setInt(4, visitante.getIDVisitante());
            statement.executeUpdate();
        }
    }

    @Override
    public void eliminar(int visitanteID) throws SQLException {
        String sql = "DELETE FROM Visitantes WHERE ID_Visitante = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, visitanteID);
            statement.executeUpdate();
        }
    }

    @Override
    public List<Visitantes> listar() throws SQLException {
        List<Visitantes> visitantesList = new ArrayList<>();
        String sql = "SELECT * FROM Visitantes";
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                visitantesList.add(new Visitantes(
                        resultSet.getInt("ID_Visitante"),
                        resultSet.getString("Nombre"),
                        resultSet.getInt("Edad"),
                        resultSet.getString("Direccion")));
            }
        }catch (SQLException e) {
            e.printStackTrace();
        }
        return visitantesList;
    }
}
