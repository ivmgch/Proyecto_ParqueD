package org.example.DAO;

import org.example.Model.UsoAtracciones;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class UsoAtraccionesDAOImpl implements UsoAtraccionesDAO {
    private final Connection connection;

    public UsoAtraccionesDAOImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void crear(UsoAtracciones usoAtraccion) throws SQLException {
        // ID_Uso (int, PRI), ID_Entrada (int, MUL), ID_Atraccion (int, MUL), Fecha (date), Hora (time)
        String sql = "INSERT INTO Uso_Atracciones (ID_Uso, ID_Entrada, ID_Atraccion, Fecha, Hora) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, usoAtraccion.getIDUso());
            statement.setInt(2, usoAtraccion.getIDEntrada());
            statement.setInt(3, usoAtraccion.getIDAtraccion());
            statement.setDate(4, Date.valueOf(usoAtraccion.getFecha()));
            statement.setTime(5, Time.valueOf(usoAtraccion.getHora()));
            statement.executeUpdate();
        }
    }

    @Override
    public UsoAtracciones leer(int usoID) throws SQLException {
        String sql = "SELECT ID_Uso, ID_Entrada, ID_Atraccion, Fecha, Hora FROM Uso_Atracciones WHERE ID_Uso = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, usoID);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                LocalDate fecha = resultSet.getDate("Fecha").toLocalDate();
                LocalTime hora = resultSet.getTime("Hora").toLocalTime();

                return new UsoAtracciones(
                        resultSet.getInt("ID_Uso"),
                        resultSet.getInt("ID_Entrada"),
                        resultSet.getInt("ID_Atraccion"),
                        fecha,
                        hora);
            }
        }
        return null;
    }

    @Override
    public void actualizar(UsoAtracciones usoAtraccion) throws SQLException {
        String sql = "UPDATE Uso_Atracciones SET ID_Entrada = ?, ID_Atraccion = ?, Fecha = ?, Hora = ? WHERE ID_Uso = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, usoAtraccion.getIDEntrada());
            statement.setInt(2, usoAtraccion.getIDAtraccion());
            statement.setDate(3, Date.valueOf(usoAtraccion.getFecha()));
            statement.setTime(4, Time.valueOf(usoAtraccion.getHora()));
            statement.setInt(5, usoAtraccion.getIDUso());
            statement.executeUpdate();
        }
    }

    @Override
    public void eliminar(int usoID) throws SQLException {
        String sql = "DELETE FROM Uso_Atracciones WHERE ID_Uso = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, usoID);
            statement.executeUpdate();
        }
    }

    @Override
    public List<UsoAtracciones> listar() throws SQLException {
        List<UsoAtracciones> usoAtraccionesList = new ArrayList<>();
        String sql = "SELECT * FROM Uso_Atracciones";
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                LocalDate fecha = resultSet.getDate("Fecha").toLocalDate();
                LocalTime hora = resultSet.getTime("Hora").toLocalTime();

                usoAtraccionesList.add(new UsoAtracciones(
                        resultSet.getInt("ID_Uso"),
                        resultSet.getInt("ID_Entrada"),
                        resultSet.getInt("ID_Atraccion"),
                        fecha,
                        hora));
            }
        }catch (SQLException e) {
            e.printStackTrace();
        }
        return usoAtraccionesList;
    }
}