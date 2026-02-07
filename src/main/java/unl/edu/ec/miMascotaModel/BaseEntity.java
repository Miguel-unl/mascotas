package unl.edu.ec.miMascotaModel;

import java.io.Serializable;
import java.util.UUID;

public class BaseEntity implements Serializable {
    private String id;
    private boolean deleted; // "Soft delete": para no borrar historial, solo ocultarlo

    public BaseEntity() {
        this.id = UUID.randomUUID().toString();
        this.deleted = false;
    }

    // Getters y Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public boolean isDeleted() { return deleted; }
    public void setDeleted(boolean deleted) { this.deleted = deleted; }
}