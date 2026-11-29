import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Clase principal que ejecuta los casos de uso concretos del Sistema de Gestión de Biblioteca.
 */
public class SistemaBiblioteca {

    public static void main(String[] args) {
        System.out.println("==========================================================");
        System.out.println("       SISTEMA DE GESTIÓN DE BIBLIOTECA - EJECUCIÓN       ");
        System.out.println("==========================================================\n");

        // 1. Inicialización de la biblioteca
        Biblioteca biblioteca = new Biblioteca();

        // 2. Creación y registro del catálogo de libros
        Libro libro1 = new Libro("Cien años de soledad", "Gabriel García Márquez", "Realismo mágico");
        Libro libro2 = new Libro("El amor en los tiempos del cólera", "Gabriel García Márquez", "Novela");
        Libro libro3 = new Libro("La vorágine", "José Eustasio Rivera", "Novela clásica");
        Libro libro4 = new Libro("El olvido que seremos", "Héctor Abad Faciolince", "Biografía");
        Libro libro5 = new Libro("Clean Code", "Robert C. Martin", "Ingeniería de Software");

        biblioteca.agregarLibro(libro1);
        biblioteca.agregarLibro(libro2);
        biblioteca.agregarLibro(libro3);
        biblioteca.agregarLibro(libro4);
        biblioteca.agregarLibro(libro5);

        // 3. Creación y registro de usuarios
        Usuario usuario1 = new Usuario("Camila", "Restrepo", "1036954120");
        Usuario usuario2 = new Usuario("Mateo", "Giraldo", "71258963");

        biblioteca.registrarUsuario(usuario1);
        biblioteca.registrarUsuario(usuario2);

        // 4. Caso de uso: Búsqueda de libros por autor y título
        System.out.println("\n--- 1. BÚSQUEDAS EN EL CATÁLOGO ---");
        System.out.println("Libros de 'García Márquez':");
        biblioteca.buscarPorAutor("García Márquez").forEach(l -> System.out.println("  -> " + l));

        System.out.println("Libros con título 'Clean':");
        biblioteca.buscarPorTitulo("Clean").forEach(l -> System.out.println("  -> " + l));

        // 5. Caso de uso: Préstamos exitosos y validación del límite máximo (MAX_PRESTAMOS = 3)
        System.out.println("\n--- 2. GESTIÓN DE PRÉSTAMOS Y LÍMITE DE USUARIO ---");
        System.out.println("Préstamo 1 (Camila -> Cien años de soledad): " +
                (biblioteca.prestarLibro(usuario1, libro1) ? "APROBADO" : "RECHAZADO"));

        System.out.println("Préstamo 2 (Camila -> El amor en los tiempos del cólera): " +
                (biblioteca.prestarLibro(usuario1, libro2) ? "APROBADO" : "RECHAZADO"));

        System.out.println("Préstamo 3 (Camila -> La vorágine): " +
                (biblioteca.prestarLibro(usuario1, libro3) ? "APROBADO" : "RECHAZADO"));

        // Intento de 4to préstamo (debe fallar porque Camila ya tiene 3 libros)
        System.out.println("Préstamo 4 (Camila -> El olvido que seremos [Excede límite]): " +
                (biblioteca.prestarLibro(usuario1, libro4) ? "APROBADO" : "RECHAZADO"));

        // Intento de préstamo de un libro ya prestado (debe fallar por disponibilidad)
        System.out.println("Préstamo 5 (Mateo -> Cien años de soledad [No disponible]): " +
                (biblioteca.prestarLibro(usuario2, libro1) ? "APROBADO" : "RECHAZADO"));

        // 6. Caso de uso: Devolución de libro y liberación de cupo
        System.out.println("\n--- 3. DEVOLUCIÓN Y NUEVO PRÉSTAMO ---");
        boolean devuelto = biblioteca.devolverLibro(usuario1, libro1);
        System.out.println("Devolución (Camila devuelve 'Cien años de soledad'): " + (devuelto ? "EXITOSA" : "FALLIDA"));
        System.out.println("¿'Cien años de soledad' disponible nuevamente?: " + libro1.estaDisponible());

        // Ahora Camila tiene cupo (2/3) y Mateo puede llevarse el libro devuelto
        System.out.println("Nuevo préstamo (Mateo -> Cien años de soledad): " +
                (biblioteca.prestarLibro(usuario2, libro1) ? "APROBADO" : "RECHAZADO"));

        System.out.println("Nuevo préstamo (Camila -> Clean Code): " +
                (biblioteca.prestarLibro(usuario1, libro5) ? "APROBADO" : "RECHAZADO"));

        // 7. Caso de uso: Auditoría e historial completo de préstamos
        System.out.println("\n--- 4. HISTORIAL GENERAL DE PRÉSTAMOS ---");
        for (Prestamo p : biblioteca.consultarPrestamos()) {
            System.out.println("  * " + p);
        }

        System.out.println("\n--- ESTADO FINAL DE USUARIOS ---");
        System.out.println("  * " + usuario1);
        System.out.println("  * " + usuario2);
    }
}

// ============================================================================
// CLASE LIBRO
// ============================================================================
class Libro {
    private String titulo;
    private String autor;
    private String genero;
    private boolean disponible;

    public Libro(String titulo, String autor, String genero) {
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
        this.disponible = true;
    }

    public boolean estaDisponible() {
        return disponible;
    }

    public void marcarPrestado() {
        actualizarDisponibilidad(false);
    }

    public void marcarDisponible() {
        actualizarDisponibilidad(true);
    }

    protected void actualizarDisponibilidad(boolean estado) {
        this.disponible = estado;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getGenero() {
        return genero;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Libro)) return false;
        Libro libro = (Libro) o;
        return Objects.equals(titulo, libro.titulo) && Objects.equals(autor, libro.autor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(titulo, autor);
    }

    @Override
    public String toString() {
        return String.format("'%s' - %s [%s] (%s)",
                titulo, autor, genero, disponible ? "Disponible" : "Prestado");
    }
}

// ============================================================================
// CLASE USUARIO
// ============================================================================
class Usuario {
    public static final int MAX_PRESTAMOS = 3;

    private String nombre;
    private String apellido;
    private String identificacion;
    private List<Libro> librosPrestados;

    public Usuario(String nombre, String apellido, String identificacion) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.identificacion = identificacion;
        this.librosPrestados = new ArrayList<>();
    }

    public boolean puedePrestar() {
        return librosPrestados.size() < getLimitePrestamos();
    }

    public void agregarLibro(Libro libro) {
        if (puedePrestar() && libro != null) {
            librosPrestados.add(libro);
        }
    }

    public void quitarLibro(Libro libro) {
        librosPrestados.remove(libro);
    }

    protected int getLimitePrestamos() {
        return MAX_PRESTAMOS;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public List<Libro> getLibrosPrestados() {
        return Collections.unmodifiableList(librosPrestados);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Usuario)) return false;
        Usuario usuario = (Usuario) o;
        return Objects.equals(identificacion, usuario.identificacion);
    }

    @Override
    public int hashCode() {
        return Objects.hash(identificacion);
    }

    @Override
    public String toString() {
        return String.format("%s %s (ID: %s) - Libros en poder: %d/%d",
                nombre, apellido, identificacion, librosPrestados.size(), getLimitePrestamos());
    }
}

// ============================================================================
// CLASE PRESTAMO
// ============================================================================
class Prestamo {
    private Libro libro;
    private Usuario usuario;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;

    public Prestamo(Libro libro, Usuario usuario) {
        this.libro = libro;
        this.usuario = usuario;
        this.fechaPrestamo = LocalDate.now();
        this.fechaDevolucion = null;
    }

    public boolean estaActivo() {
        return fechaDevolucion == null;
    }

    public void cerrar() {
        if (estaActivo()) {
            this.fechaDevolucion = LocalDate.now();
        }
    }

    public Libro getLibro() {
        return libro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    @Override
    public String toString() {
        String estado = estaActivo() ? "ACTIVO" : "CERRADO (Devuelto: " + fechaDevolucion + ")";
        return String.format("Libro: '%s' | Usuario: %s %s | Fecha préstamo: %s | Estado: %s",
                libro.getTitulo(), usuario.getNombre(), usuario.getApellido(), fechaPrestamo, estado);
    }
}

// ============================================================================
// CLASE BIBLIOTECA
// ============================================================================
class Biblioteca {
    private List<Libro> libros;
    private List<Usuario> usuarios;
    private List<Prestamo> prestamos;

    public Biblioteca() {
        this.libros = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        this.prestamos = new ArrayList<>();
    }

    public void agregarLibro(Libro libro) {
        if (libro != null && !libros.contains(libro)) {
            libros.add(libro);
        }
    }

    public void registrarUsuario(Usuario usuario) {
        if (usuario != null && !usuarios.contains(usuario)) {
            usuarios.add(usuario);
        }
    }

    public boolean prestarLibro(Usuario usuario, Libro libro) {
        if (!validarCondicionesPrestamo(usuario, libro)) {
            return false;
        }
        libro.marcarPrestado();
        usuario.agregarLibro(libro);
        prestamos.add(new Prestamo(libro, usuario));
        return true;
    }

    public boolean devolverLibro(Usuario usuario, Libro libro) {
        Prestamo prestamoActivo = buscarPrestamoActivo(usuario, libro);
        if (prestamoActivo == null) {
            return false;
        }
        prestamoActivo.cerrar();
        libro.marcarDisponible();
        usuario.quitarLibro(libro);
        return true;
    }

    public List<Libro> buscarPorTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            return Collections.emptyList();
        }
        String criterio = titulo.trim().toLowerCase();
        return libros.stream()
                .filter(l -> l.getTitulo().toLowerCase().contains(criterio))
                .collect(Collectors.toList());
    }

    public List<Libro> buscarPorAutor(String autor) {
        if (autor == null || autor.isBlank()) {
            return Collections.emptyList();
        }
        String criterio = autor.trim().toLowerCase();
        return libros.stream()
                .filter(l -> l.getAutor().toLowerCase().contains(criterio))
                .collect(Collectors.toList());
    }

    public List<Prestamo> consultarPrestamos() {
        return Collections.unmodifiableList(prestamos);
    }

    private boolean validarCondicionesPrestamo(Usuario usuario, Libro libro) {
        return usuario != null && libro != null
                && usuarios.contains(usuario)
                && libros.contains(libro)
                && libro.estaDisponible()
                && usuario.puedePrestar();
    }

    private Prestamo buscarPrestamoActivo(Usuario usuario, Libro libro) {
        if (usuario == null || libro == null) return null;
        for (Prestamo p : prestamos) {
            if (p.estaActivo() && p.getUsuario().equals(usuario) && p.getLibro().equals(libro)) {
                return p;
            }
        }
        return null;
    }
}