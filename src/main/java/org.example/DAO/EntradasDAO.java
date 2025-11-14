package org.example.DAO;

import org.example.Model.Entradas; // Clase modelo para la tabla Entradas
import java.sql.SQLException;
import java.util.List;

public interface EntradasDAO {

    void crear(Entradas entrada) throws SQLException;

    Entradas leer(int entradaID) throws SQLException;

    void actualizar(Entradas entrada) throws SQLException;

    void eliminar(int entradaID) throws SQLException;

    List <Entradas> listar() throws SQLException;
}