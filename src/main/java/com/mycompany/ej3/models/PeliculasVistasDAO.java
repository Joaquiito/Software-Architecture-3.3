package com.mycompany.ej3.models;

import org.sql2o.Connection;
import util.Sql2oDAO;

public class PeliculasVistasDAO {

    public void insertPeliculas(PeliculasVistas peliculas) {
        String sql = "INSERT INTO peliculas_vistas (titulo, id) VALUES (:titulo, :id)";
        try (Connection con = Sql2oDAO.getSql2o().open()) {
            con.createQuery(sql).bind(peliculas).executeUpdate();
        } catch (Exception e) {
            System.out.println("Error al insertar pelicula vista: " + e.getMessage());
        }
    }

}
