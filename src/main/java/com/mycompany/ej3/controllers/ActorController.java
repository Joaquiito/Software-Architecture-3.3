package com.mycompany.ej3.controllers;

import com.mycompany.ej3.models.*;
import spark.*;
import spark.Route;
import spark.template.velocity.VelocityTemplateEngine;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ActorController {

    public static Route getAllNacionFilterByDir = (Request req, Response res) -> {
        DirectorDAO dDAO = new DirectorDAO();
        ActorDAO aDAO = new ActorDAO();
        UsuarioDAO uDAO = new UsuarioDAO();
        PeliculaDAO pDAO = new PeliculaDAO();
        List<String> lista = new ArrayList();
        List<Director> directores = dDAO.selectAll();;
        List<Actor> actores = aDAO.selectAll();
        List<Pelicula> peliculas = pDAO.selectAll();;
        List<Usuario> usuarios = uDAO.selectAll();
        if (req.queryParams("nombre") != null) {
            List<Actor> aux = aDAO.selectAllByDir(req.queryParams("nombre"));
            for (Actor a : aux) {
                lista.add(a.getNacion());
            }
        }
        HashMap model = new HashMap();
        model.put("peliculas", peliculas);
        model.put("usuarios", usuarios);
        model.put("directores", directores);
        model.put("actores", actores);
        model.put("res", lista);
        model.put("template", "templates/main.vtl");
        return new VelocityTemplateEngine().render(new ModelAndView(model, "templates/layout.vtl"));
    };
}
