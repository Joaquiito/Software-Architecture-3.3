package com.mycompany.ej3.controllers;

import com.mycompany.ej3.models.*;
import spark.ModelAndView;
import spark.Request;
import spark.Response;
import spark.Route;
import spark.template.velocity.VelocityTemplateEngine;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class PeliculasVistasController {

    public static Route addPeliculaVista = (Request req, Response res) -> {
        // Logger registraLog = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
        PeliculasVistasDAO pvDAO = new PeliculasVistasDAO();
        UsuarioDAO uDAO = new UsuarioDAO();
        PeliculaDAO pDAO = new PeliculaDAO();
        DirectorDAO dDAO = new DirectorDAO();
        ActorDAO aDAO = new ActorDAO();
        List<String> lista = new ArrayList();
        List<Director> directores = dDAO.selectAll();;
        List<Actor> actores = aDAO.selectAll();
        List<Pelicula> peliculas = pDAO.selectAll();;
        List<Usuario> usuarios = uDAO.selectAll();
        if (req.queryParams("id") != null) {
            PeliculasVistas pv = new PeliculasVistas();
            pv.setId(Integer.parseInt(req.queryParams("id")));
            pv.setTitulo(req.queryParams("titulo"));

            pvDAO.insertPeliculas(pv);
            lista.add("El usuario " + pv.getId() + " vio exitosamente la pelicula " + pv.getTitulo());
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
