import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

class Libro {

    String isbn;
    String nombre;
    boolean disponible;

    public Libro(String isbn, String nombre) {

        this.isbn = isbn;
        this.nombre = nombre;
        disponible = true;
    }

    public void mostrarInfo() {

        System.out.println("ISBN: " + isbn);
        System.out.println("Nombre: " + nombre);
        System.out.println("Disponible: " + disponible);
    }
}

class Biblioteca {

    ArrayList<Libro> libros = new ArrayList<>();

    public void agregarLibro(Libro libro) {

        libros.add(libro);
    }

    public void consultarLibros() {

        for (Libro libro : libros) {

            libro.mostrarInfo();
            System.out.println("----------------");
        }
    }

    // Prestar libro
    public void prestarLibro(String isbn) {

        for (Libro libro : libros) {

            if (libro.isbn.equals(isbn)) {


                if (libro.disponible == true) {

                    libro.disponible = false;
                    System.out.println("Libro prestado.");

                } else {

                    System.out.println("El libro no esta disponible.");
                }

                return;
            }
        }

        System.out.println("Libro no encontrado.");
    }

    public void devolverLibro(String isbn, LocalDate fechaLimite) {

        for (Libro libro : libros) {

            if (libro.isbn.equals(isbn)) {

                libro.disponible = true;

                System.out.println("Libro devuelto.");


                if (fechaLimite.isBefore(LocalDate.now())) {

                    aplicarMulta();
                }

                return;
            }
        }

        System.out.println("Libro no encontrado.");
    }

    // Aplicar multa
    public void aplicarMulta() {

        System.out.println("Multa por entregar tarde.");
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Biblioteca biblioteca = new Biblioteca();

        biblioteca.agregarLibro(new Libro("1", "Maison Margiela"));
        biblioteca.agregarLibro(new Libro("2", "Massimo Dutti"));

        int opcion = 0;

        while (opcion != 5) {

            System.out.println("\n--- BIBLIOTECA ---");
            System.out.println("1. Ver libros");
            System.out.println("2. Prestar libro");
            System.out.println("3. Devolver libro");
            System.out.println("4. Verificar inventario");
            System.out.println("5. Salir");
            System.out.print("Opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:

                    biblioteca.consultarLibros();
                    break;

                case 2:

                    System.out.print("ISBN: ");
                    String isbnPrestamo = sc.nextLine();

                    biblioteca.prestarLibro(isbnPrestamo);
                    break;

                case 3:

                    System.out.print("ISBN: ");
                    String isbnDevolver = sc.nextLine();

                    System.out.print("Fecha limite (AAAA-MM-DD): ");
                    String fechaTexto = sc.nextLine();

                    LocalDate fecha = LocalDate.parse(fechaTexto);

                    biblioteca.devolverLibro(isbnDevolver, fecha);
                    break;

                case 4:

                    biblioteca.consultarLibros();
                    break;

                case 5:

                    System.out.println("Fin del programa.");
                    break;

                default:

                    System.out.println("Opcion invalida.");
            }
        }
    }
}