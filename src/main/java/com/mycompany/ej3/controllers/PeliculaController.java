package com.mycompany.ej3.controllers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.mycompany.ej3.models.*;
import spark.ModelAndView;
import spark.Request;
import spark.Response;
import spark.Route;
import spark.template.velocity.VelocityTemplateEngine;


public class PeliculaController {

    public static Route getAllMoviesFilterByDirector = (Request req, Response res) -> {
        PeliculaDAO pDAO = new PeliculaDAO();
        DirectorDAO dDAO = new DirectorDAO();
        ActorDAO aDAO = new ActorDAO();
        UsuarioDAO uDAO = new UsuarioDAO();
        List<Pelicula> lista = new ArrayList<>();
        List<Director> directores = dDAO.selectAll();;
        List<Actor> actores = aDAO.selectAll();
        List<Pelicula> peliculas = pDAO.selectAll();;
        List<Usuario> usuarios = uDAO.selectAll();
        if (req.queryParams("nombre") != null) {
            lista = pDAO.selectByDir(req.queryParams("nombre"));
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

    public static Route getGetAllMoviesFilterByActor = (Request req, Response res) -> {
        PeliculaDAO pDAO = new PeliculaDAO();
        DirectorDAO dDAO = new DirectorDAO();
        ActorDAO aDAO = new ActorDAO();
        UsuarioDAO uDAO = new UsuarioDAO();
        List<Pelicula> lista = new ArrayList<>();
        List<Director> directores = dDAO.selectAll();;
        List<Actor> actores = aDAO.selectAll();
        List<Pelicula> peliculas = pDAO.selectAll();;
        List<Usuario> usuarios = uDAO.selectAll();

        if (req.queryParams("nombre") != null) {
            lista = pDAO.selectByActor(req.queryParams("nombre"));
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

    public static Route recomendMovies = (Request req, Response res) -> {
        // Logger registraLog = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
        UsuarioDAO uDAO = new UsuarioDAO();
        PeliculaDAO pDAO = new PeliculaDAO();
        DirectorDAO dDAO = new DirectorDAO();
        ActorDAO aDAO = new ActorDAO();
        List<Pelicula> lista = new ArrayList();
        List<Director> directores = dDAO.selectAll();;
        List<Actor> actores = aDAO.selectAll();
        List<Pelicula> peliculas = pDAO.selectAll();;
        List<Usuario> usuarios = uDAO.selectAll();
        if (req.queryParams("id") != null) {
            lista = pDAO.recommend(Integer.parseInt(req.queryParams("id")+""));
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
