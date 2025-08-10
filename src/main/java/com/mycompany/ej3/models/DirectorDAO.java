package com.mycompany.ej3.models;

import org.sql2o.Connection;
import util.Sql2oDAO;

import java.util.ArrayList;
import java.util.List;

public class DirectorDAO {
    public List<Director> selectAll() {
        String sql = "select * from director";
        List<Director> directors = new ArrayList<Director>();
        try (Connection con = Sql2oDAO.getSql2o().open()) {
            directors = con.createQuery(sql).executeAndFetch(Director.class);
        }catch (Exception e){
            System.out.println("Error al seleccionar todos los directores" + e.getMessage());
        }
        return directors;
    }
}
