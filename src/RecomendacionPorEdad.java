import java.util.ArrayList;
import java.util.List;

public class RecomendacionPorEdad {
    private int edad;
    private List<String> peliculasPorGenero;
    private List<String> top10Peliculas;
    private List<String> peliculasPorEdadRecomendadas;

    public RecomendacionPorEdad(int edad) {
        this.edad = edad;
        peliculasPorGenero = new ArrayList<>();
        top10Peliculas = new ArrayList<>();
        peliculasPorEdadRecomendadas = new ArrayList<>();
        cargarPeliculas();
    }

    public void cargarPeliculas(){
        if (edad < 12) {
            peliculasPorEdadRecomendadas.add("Cars");
            peliculasPorEdadRecomendadas.add("Toy Story");
            peliculasPorEdadRecomendadas.add("Zootopia");
        }
        else if (edad >= 12 && edad < 18) {
            peliculasPorEdadRecomendadas.add("Back to the Future");
            peliculasPorEdadRecomendadas.add("Ready Player One");
            peliculasPorEdadRecomendadas.add("Harry Potter");
        }
        else {
            peliculasPorEdadRecomendadas.add("Oppenheimer");
            peliculasPorEdadRecomendadas.add("The Godfather");
            peliculasPorEdadRecomendadas.add("No Manches Frida");
        }

        cargarPeliculasPorGenero();
        cargarTop10Peliculas();
    }
    public void cargarPeliculasPorGenero(){
        peliculasPorGenero.add("Comedia");
        peliculasPorGenero.add("Drama");
        peliculasPorGenero.add("Sci-Fi");
        peliculasPorGenero.add("Romance");
        peliculasPorGenero.add("Animacion");
        peliculasPorGenero.add("Accion");
    }
    public void cargarTop10Peliculas(){
        top10Peliculas.add("Back to the Future");
        top10Peliculas.add("Super Mario Bros Movie");
        top10Peliculas.add("No Manches Frida");
        top10Peliculas.add("Oppenheimer");
        top10Peliculas.add("Ready Player One");
        top10Peliculas.add("Zootopia");
        top10Peliculas.add("Cars");
        top10Peliculas.add("Toy Story");
        top10Peliculas.add("Harry Potter");
        top10Peliculas.add("The Godfather");
    }

    public List<String> getPeliculasPorGenero() {
        return peliculasPorGenero;
    }

    public List<String> getTop10Peliculas() {
        return top10Peliculas;
    }

    public List<String> getPeliculasPorEdadRecomendadas() {
        return peliculasPorEdadRecomendadas;
    }


}