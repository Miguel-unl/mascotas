package unl.edu.ec.jakarta.hello;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/hello")
public class HelloWorldResource {

    @GET
    public String hello() {
        return "Hola bienvenido al sistema Mascota";
    }
}


