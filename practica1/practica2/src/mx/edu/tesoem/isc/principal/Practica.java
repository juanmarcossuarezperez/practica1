package practica2.src.mx.edu.tesoem.isc.principal;
import practica2.src.mx.edu.tesoem.isc.informacion.datos.Datos;
public class Practica {

    public static void main(String[] args) {
        Datos Datos = new Datos("Alexis",25,"Alexis@gmail.com");

        System.out.println("Nombre: " + Datos.getNombre());
        System.out.println("Edad: " + Datos.getEdad());
        System.out.println("Correo: " + Datos.getCorreo());
    }
}
