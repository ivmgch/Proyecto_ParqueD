package org.example.DAO;

import org.example.Model.Entradas;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class EntradasDAOImpl implements EntradasDAO {
    private final Connection connection;

    public EntradasDAOImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void crear(Entradas entrada) throws SQLException {
        // ID_Entrada (int, PRI), ID_Visitante (int, MUL), Fecha (date), Hora (time), Precio (decimal(10,2))
        String sql = "INSERT INTO Entradas (ID_Entrada, ID_Visitante, Fecha, Hora, Precio) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, entrada.getIDEntrada());
            statement.setInt(2, entrada.getIDVisitante());
            statement.setDate(3, Date.valueOf(entrada.getFecha()));
            statement.setTime(4, Time.valueOf(entrada.getHora()));
            statement.setDouble(5, entrada.getPrecio()); // Usando double
            statement.executeUpdate();
        }
    }

    @Override
    public Entradas leer(int entradaID) throws SQLException {
        String sql = "SELECT ID_Entrada, ID_Visitante, Fecha, Hora, Precio FROM Entradas WHERE ID_Entrada = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, entradaID);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                // Recuperamos Date/Time y convertimos a LocalDate/LocalTime
                LocalDate fecha = resultSet.getDate("Fecha").toLocalDate();
                LocalTime hora = resultSet.getTime("Hora").toLocalTime();

                return new Entradas(
                        resultSet.getInt("ID_Entrada"),
                        resultSet.getInt("ID_Visitante"),
                        fecha,
                        hora,
                        resultSet.getDouble("Precio")); // Usando double
            }
        }
        return null;
    }

    @Override
    public void actualizar(Entradas entrada) throws SQLException {
        String sql = "UPDATE Entradas SET ID_Visitante = ?, Fecha = ?, Hora = ?, Precio = ? WHERE ID_Entrada = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, entrada.getIDVisitante());
            statement.setDate(2, Date.valueOf(entrada.getFecha()));
            statement.setTime(3, Time.valueOf(entrada.getHora()));
            statement.setDouble(4, entrada.getPrecio()); // Usando double
            statement.setInt(5, entrada.getIDEntrada());
            statement.executeUpdate();
        }
    }

    @Override
    public void eliminar(int entradaID) throws SQLException {
        String sql = "DELETE FROM Entradas WHERE ID_Entrada = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, entradaID);
            statement.executeUpdate();
        }
    }

    @Override
    public List<Entradas> listar() throws SQLException {
        List<Entradas> entradasList = new ArrayList<>();
        String sql = "SELECT * FROM Entradas";
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                LocalDate fecha = resultSet.getDate("Fecha").toLocalDate();
                LocalTime hora = resultSet.getTime("Hora").toLocalTime();

                entradasList.add(new Entradas(
                        resultSet.getInt("ID_Entrada"),
                        resultSet.getInt("ID_Visitante"),
                        fecha,
                        hora,
                        resultSet.getDouble("Precio"))); // Usando double
            }
        }catch (SQLException e) {
            e.printStackTrace();
        }
        return entradasList;
    }
}
