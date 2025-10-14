package co.edu.uniquindio.fx10.repositorio;

import co.edu.uniquindio.fx10.modelo.Moto;
import java.util.ArrayList;

/**
 * Repositorio centralizado para gestionar los productos
 * Singleton para garantizar una única instancia en toda la aplicación
 */
public class MotosRepository {
    private static MotosRepository instancia;
    private ArrayList<Moto> motos;

    private MotosRepository() {
        motos = new ArrayList<>();
        cargarDatosEjemplo();
    }

    /**
     * Obtiene la instancia única del repositorio
     */
    public static MotosRepository getInstancia() {
        if (instancia == null) {
            instancia = new MotosRepository();
        }
        return instancia;
    }

    /**
     * Carga algunos productos de ejemplo
     */
    private void cargarDatosEjemplo() {
    }

    /**
     * Obtiene todos los productos
     */
    public ArrayList<Moto> getMotos() {
        return motos;
    }

    /**
     * Agrega un nuevo producto
     */
    public void agregarProducto(Moto producto) {
        motos.add(producto);
    }

    /**
     * Elimina un producto
     */
    public boolean eliminarProducto(Moto producto) {
        return motos.remove(producto);
    }

    /**
     * Busca un producto por código
     */
    public Moto buscarPorCodigo(String codigo) {
        return motos.stream()
                .filter(p -> p.getPlaca().equals(codigo))
                .findFirst()
                .orElse(null);
    }

    /**
     * Obtiene la cantidad de productos
     */
    public int getCantidadProductos() {
        return motos.size();
    }
}

