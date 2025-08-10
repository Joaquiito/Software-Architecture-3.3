package util;

import lombok.Getter;

public class Path {
    public static class Web {
        public static final String PELIFILTERDIR = "/api/peliculas/getAllByDir";
        public static final String PELIFILTERACT = "/api/peliculas/getAllByActor";
        public static final String ACTILTERDIR = "/api/actores/getNationalitiesByDirector";
        public static final String VERPELICULA = "/api/usuarios/verPelicula";
        public static final String VERPELICULARECOM = "/api/usuarios/recomendarPeliculas";
    }
}

