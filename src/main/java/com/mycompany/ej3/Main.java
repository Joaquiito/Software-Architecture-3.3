package com.mycompany.ej3;

import com.mycompany.ej3.controllers.ActorController;
import com.mycompany.ej3.controllers.PeliculaController;
import com.mycompany.ej3.controllers.PeliculasVistasController;
import util.Path;

import static spark.Spark.get;

public class Main {
    public static void main(String[] args) {
        get(Path.Web.PELIFILTERDIR, PeliculaController.getAllMoviesFilterByDirector);
        get(Path.Web.PELIFILTERACT, PeliculaController.getGetAllMoviesFilterByActor);
        get(Path.Web.ACTILTERDIR, ActorController.getAllNacionFilterByDir);
        get(Path.Web.VERPELICULA, PeliculasVistasController.addPeliculaVista);
        get(Path.Web.VERPELICULARECOM, PeliculaController.recomendMovies);
    }
}