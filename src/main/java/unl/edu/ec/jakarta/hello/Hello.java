package unl.edu.ec.jakarta.hello;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

public class Hello {

    @Named
    @RequestScoped

        private String nombre;
        private String apellido;

        public void guardar() {
            System.out.println("Cliente guardado: " + nombre + " " + apellido);
        }

        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public String getApellido() {
            return apellido;
        }

        public void setApellido(String apellido) {
            this.apellido = apellido;
        }
    }

