package biblioteca;

import biblioteca.controlador.Controlador;
import biblioteca.modelo.Modelo;
import biblioteca.vista.Vista;


public class AppBiblioteca {


    public static void main(String[] args) {
        // Crear instancias del modelo y la vista
        Modelo modelo = new Modelo();
        Vista vista = new Vista();

        // Crear el controlador pasándole el modelo y la vista
        Controlador controlador = new Controlador(modelo, vista);

        // Iniciar la aplicación
        controlador.comenzar();

        // Terminar la aplicación
        controlador.terminar();
    }
}