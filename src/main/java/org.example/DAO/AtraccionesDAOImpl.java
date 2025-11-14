package org.example.DAO;

import org.example.Model.Atracciones;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AtraccionesDAOImpl implements AtraccionesDAO {
    private final Connection connection;

    public AtraccionesDAOImpl(Connection connection) {
        this.connection = connection;
    }
    @Override
    public void crear(Atracciones atraccion) throws SQLException {
        // ID_Atraccion (int, PRI), Nombre (varchar), Descripcion (varchar), AlturaMinima (decimal(3,2)), Precio (decimal(10,2))
        String sql = "INSERT INTO Atracciones (ID_Atraccion, Nombre, Descripcion, AlturaMinima, Precio) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, atraccion.getIDAtraccion());
            statement.setString(2, atraccion.getNombre());
            statement.setString(3, atraccion.getDescripcion());
            statement.setDouble(4, atraccion.getAlturaMinima()); // decimal
            statement.setDouble(5, atraccion.getPrecio());       // decimal
            statement.executeUpdate();
        }
    }
    @Override
    public Atracciones leer(int atraccionID) throws SQLException {
        String sql = "SELECT ID_Atraccion, Nombre, Descripcion, AlturaMinima, Precio FROM Atracciones WHERE ID_Atraccion = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, atraccionID);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return new Atracciones(
                    resultSet.getInt("ID_Atraccion"),
                    resultSet.getString("Nombre"),
                    resultSet.getString("Descripcion"),
                    resultSet.getDouble("AlturaMinima"),
                    resultSet.getDouble("Precio"));
            }
        }
        return null;
    }
    @Override
    public void actualizar(Atracciones atraccion) throws SQLException {
        String sql = "UPDATE Atracciones SET Nombre = ?, Descripcion = ?, AlturaMinima = ?, Precio = ? WHERE ID_Atraccion = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, atraccion.getNombre());
            statement.setString(2, atraccion.getDescripcion());
            statement.setDouble(3, atraccion.getAlturaMinima());
            statement.setDouble(4, atraccion.getPrecio());
            statement.setInt(5, atraccion.getIDAtraccion());
            statement.executeUpdate();
        }
    }
    @Override
    public void eliminar(int atraccionID) throws SQLException {
        String sql = "DELETE FROM Atracciones WHERE ID_Atraccion = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, atraccionID);
            statement.executeUpdate();
        }
    }
    @Override
    public List<Atracciones> listar() throws SQLException {
        List<Atracciones> atraccionesList = new ArrayList<>();
        String sql = "SELECT * FROM Atracciones";
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                atraccionesList.add(new Atracciones(
                        resultSet.getInt("ID_Atraccion"),
                        resultSet.getString("Nombre"),
                        resultSet.getString("Descripcion"),
                        resultSet.getDouble("AlturaMinima"),
                        resultSet.getDouble("Precio")));
            }
        }catch (SQLException e) {
            e.printStackTrace();
        }
        return atraccionesList;
    }
}
