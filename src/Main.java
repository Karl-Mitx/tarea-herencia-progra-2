import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
       Alumno JoseCarlos = new Alumno("0909-24-1234");
       Alumno ElPresi = new Alumno("0909-24-14251");
       Alumno Armando = new Alumno("0909-24-1239");
       Alumno Eduardo = new Alumno("0909-24-1235");
       Alumno Jibion = new Alumno("0909-24-1236");
       int JoseCarlosEdad = 19;
       int ElPresiEdad = 16;
       int ArmandoEdad = 14;
       int EduardoEdad = 10;
       int JibionEdad = 7;

        System.out.println(ElPresi.getCarne());
        System.out.println(JoseCarlos.getCarne());
        System.out.println(Armando.getCarne());
        System.out.println(Eduardo.getCarne());
        System.out.println(Jibion.getCarne());

        RecomendacionPorEdad recomendacionPorEdad1 = new RecomendacionPorEdad(JoseCarlosEdad);
        RecomendacionPorEdad recomendacionPorEdad2 = new RecomendacionPorEdad(ElPresiEdad);
        RecomendacionPorEdad recomendacionPorEdad3 = new RecomendacionPorEdad(ArmandoEdad);
        RecomendacionPorEdad recomendacionPorEdad4 = new RecomendacionPorEdad(EduardoEdad);
        RecomendacionPorEdad recomendacionPorEdad5 = new RecomendacionPorEdad(JibionEdad);

        System.out.println("Peliculas recomendadas para Jose Carlos: " + recomendacionPorEdad1.getPeliculasPorEdadRecomendadas());
        System.out.println("Peliculas recomendadas para ElPresi: " + recomendacionPorEdad2.getPeliculasPorEdadRecomendadas());
        System.out.println("Peliculas recomendadas para Armando: " + recomendacionPorEdad3.getPeliculasPorEdadRecomendadas());
        System.out.println("Peliculas recomendadas para Eduardo: " + recomendacionPorEdad4.getPeliculasPorEdadRecomendadas());
        System.out.println("Peliculas recomendadas para Jibion: " + recomendacionPorEdad5.getPeliculasPorEdadRecomendadas());


        System.out.println("Ingrese el Carne de un nuevo Alumno");

        Scanner sc = new Scanner(System.in);
        Alumno Lesly = new Alumno(sc.next());
        System.out.println("Se ha registrado el Alumno, con el siguiente Carne");
        System.out.println(Lesly.getCarne());

    }

}