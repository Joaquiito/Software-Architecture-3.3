package com.mycompany.ej3.models;

import org.sql2o.Connection;
import util.Sql2oDAO;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class PeliculaDAO {

    public List<Pelicula> selectAll() {
        String sql = "SELECT * FROM pelicula";
        List<Pelicula> peliculas = new ArrayList<>();
        try (Connection con = Sql2oDAO.getSql2o().open()) {
            peliculas = con.createQuery(sql).executeAndFetch(Pelicula.class);
        } catch (Exception e) {
            System.out.println("Error al seleccionar todas las peliculas: " + e.getMessage());
        }
        return peliculas;
    }

    public List<Pelicula> selectByDir(String nombre) {
        String sql = "SELECT * FROM pelicula WHERE nombre = :nombre";
        List<Pelicula> peliculas = new ArrayList<>();
        try (Connection con = Sql2oDAO.getSql2o().open()) {
            peliculas = con.createQuery(sql).addParameter("nombre", nombre).executeAndFetch(Pelicula.class);
        } catch (Exception e) {
            System.out.println("Error al seleccionar todas las peliculas por director: " + e.getMessage());
        }
        return peliculas;
    }

    public List<Pelicula> selectByActor(String nombre) {
        String sql = "SELECT pelicula.titulo, anio, nacion, idioma, color, resumen, pelicula.nombre FROM pelicula, reparto"
                + " WHERE pelicula.titulo = reparto.titulo"
                + " AND reparto.nombre = :nombre";
        List<Pelicula> peliculas = new ArrayList<>();
        try (Connection con = Sql2oDAO.getSql2o().open()) {
            peliculas = con.createQuery(sql).addParameter("nombre", nombre).executeAndFetch(Pelicula.class);
        } catch (Exception e) {
            System.out.println("Error al seleccionar todas las peliculas por actor: " + e.getMessage());
        }
        return peliculas;
    }

    public List<Pelicula> recommend(int id) {
        String sql1 = "SELECT pelicula.nombre as director, COUNT(*) as cantidad FROM peliculas_vistas, pelicula "
                + " WHERE pelicula.titulo = peliculas_vistas.titulo"
                + " AND peliculas_vistas.id = :id"
                + " GROUP BY pelicula.nombre"; // Asegúrate que pelicula.nombre es el nombre del director

        List<Pelicula> peliculasRecomendadas = new ArrayList<>(); // Lista vacía para devolver si no hay rec.
        List<Map<String, Object>> directoresVistos = new ArrayList<>();

        String directorFavorito = null; // Usar null para indicar que aún no se ha encontrado
        int maxVistas = -1; // Empezar en -1 para que la primera cuenta (>=0) sea mayor

        try (Connection con = Sql2oDAO.getSql2o().open()) {
            // 1. Encontrar el director más visto por el usuario
            directoresVistos = con.createQuery(sql1)
                    .addParameter("id", id)
                    .executeAndFetchTable()
                    .asList();

            if (directoresVistos.isEmpty()) {
                System.out.println("Usuario con id " + id + " no ha visto películas o no se encontraron directores.");
                return peliculasRecomendadas; // Devuelve lista vacía
            }

            for (Map<String, Object> fila : directoresVistos) {
                Object cantidadObj = fila.get("cantidad");
                Object directorObj = fila.get("director");

                // Validar que ambos valores existen y no son null
                if (cantidadObj != null && directorObj != null) {
                    try {
                        // Sql2o a menudo devuelve Long para COUNT(*)
                        int cantidadActual = ((Number) cantidadObj).intValue();

                        if (cantidadActual > maxVistas) {
                            maxVistas = cantidadActual;
                            directorFavorito = directorObj.toString();
                        }
                    } catch (ClassCastException | NumberFormatException e) {
                        System.err.println("Error al procesar fila de director: " + fila + " - " + e.getMessage());
                        // Considera si quieres continuar o detenerte aquí
                    }
                } else {
                    System.out.println("Advertencia: Fila con valor nulo encontrado. Cantidad: " + cantidadObj + ", Director: " + directorObj);
                }
            }

            // 2. Si se encontró un director favorito, buscar otras películas de él
            if (directorFavorito != null) {
                System.out.println("Director favorito encontrado para usuario " + id + ": " + directorFavorito + " (" + maxVistas + " vistas)");

                String sql2 = "SELECT * FROM pelicula " // Asume que Pelicula tiene mapeo para todas las columnas de 'pelicula'
                        + "WHERE pelicula.nombre = :nombreDirector " // Usa un nombre de parámetro diferente para claridad
                        + "AND titulo NOT IN (SELECT titulo FROM peliculas_vistas WHERE peliculas_vistas.id = :userId)"; // Usa otro nombre de parámetro

                peliculasRecomendadas = con.createQuery(sql2)
                        .addParameter("nombreDirector", directorFavorito)
                        .addParameter("userId", id) // Usa el parámetro userId
                        .executeAndFetch(Pelicula.class);

                System.out.println("Se encontraron " + peliculasRecomendadas.size() + " recomendaciones.");

            } else {
                System.out.println("No se pudo determinar un director favorito para el usuario id: " + id);
            }

        } catch (Exception e) {
            // Imprime la traza completa para un mejor diagnóstico
            System.err.println("Error grave al seleccionar peliculas recomendadas para id " + id + ": " + e.getMessage());
            e.printStackTrace(); // ¡MUY útil para depurar!
        }

        return peliculasRecomendadas; // Devuelve la lista (puede estar vacía)
    }

}
