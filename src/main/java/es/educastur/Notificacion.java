package es.educastur;

import java.time.LocalDate;
import java.util.Random;


public class Notificacion {
    
    protected long id;
    protected LocalDate fecha;
    protected String mensaje;
    

    public Notificacion (String mensaje){
        this.id = new Random().nextLong();
        this.fecha =LocalDate.now();
        this.mensaje = mensaje;
    }

    public long getId() {
        return id;
    }
    public LocalDate getFecha() {
        return fecha;
    }
    public String getmensaje() {
        return mensaje;
    }

    public void setId(long id) {
        this.id = id;
    }


    @Override
    public String toString() {
        return "Notificacion{" + "id=" + id + ", fecha=" + fecha + ", mensaje=" + mensaje + '}';
    }
}
