package org.example.DAO;

import org.example.Model.Atracciones; // Clase modelo para la tabla Atracciones
import java.sql.SQLException;
import java.util.List;

public interface AtraccionesDAO {

    void crear(Atracciones atraccion) throws SQLException;

    Atracciones leer(int atraccionID) throws SQLException;

    void actualizar(Atracciones atraccion) throws SQLException;

    void eliminar(int atraccionID) throws SQLException;

    List <Atracciones> listar() throws SQLException;
}
