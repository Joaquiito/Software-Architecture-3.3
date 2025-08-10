package com.mycompany.ej3.models;

import util.Sql2oDAO;
import org.sql2o.Connection;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    public List<Usuario> selectAll(){
        String sql = "SELECT * FROM usuario";
        List<Usuario> usuarios = new ArrayList<>();
        try (Connection con = Sql2oDAO.getSql2o().open()){
            usuarios = con.createQuery(sql).executeAndFetch(Usuario.class);
        }catch (Exception e){
            System.out.println("Error select all usuarios: " + e.getMessage());
        }
        return usuarios;
    }
}
