package org.example.DAO;

import org.example.Model.UsoAtracciones; // Clase modelo para la tabla Uso_Atracciones
import java.sql.SQLException;
import java.util.List;

public interface UsoAtraccionesDAO {
    void crear(UsoAtracciones usoAtraccion) throws SQLException;

    UsoAtracciones leer(int usoID) throws SQLException;

    void actualizar(UsoAtracciones usoAtraccion) throws SQLException;

    void eliminar(int usoID) throws SQLException;

    List <UsoAtracciones> listar() throws SQLException;
}