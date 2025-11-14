package org.example.DAO;

import org.example.Model.Visitantes; // Clase modelo para la tabla Visitantes
import java.sql.SQLException;
import java.util.List;

public interface VisitantesDAO {

    void crear(Visitantes visitante) throws SQLException;

    Visitantes leer(int visitanteID) throws SQLException;

    void actualizar(Visitantes visitante) throws SQLException;

    void eliminar(int visitanteID) throws SQLException;

    List <Visitantes> listar() throws SQLException;
}