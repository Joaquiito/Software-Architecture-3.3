package com.mycompany.ej3.models;

import org.sql2o.Connection;
import util.Sql2oDAO;

import java.util.ArrayList;
import java.util.List;

public class ActorDAO {
    public List<Actor> selectAll() {
        String sql = "select * from actor";
        List<Actor> actors = new ArrayList<Actor>();

        try(Connection con = Sql2oDAO.getSql2o().open()) {
            actors = con.createQuery(sql).executeAndFetch(Actor.class);
        } catch (Exception e){
            System.out.println("Error en select all actors" +e.getMessage());
        }
        return actors;
    }

    public List<Actor> selectAllByDir(String nombre) {
        String selectALLSQL = "SELECT actor.nombre, actor.nacion FROM actor, reparto, pelicula"
                + " WHERE actor.nombre = reparto.nombre"
                + " AND pelicula.titulo = reparto.titulo"
                + " AND pelicula.nombre = :nombre ";
        List<Actor> list = new ArrayList<>();

        try ( Connection con = Sql2oDAO.getSql2o().open()) {
            list = con.createQuery(selectALLSQL)
                    .addParameter("nombre", nombre)
                    .executeAndFetch(Actor.class);

        } catch (Exception e) {
            System.out.println("ERROR SELECT ALL ACTORES FILTER BY DIRECTOR");
        }

        return list;
    }

}
