package es.educastur;


public class NEmail extends Notificacion{
	
    private String direccion;

    public NEmail (String mensaje, String direccion){
    	super(mensaje);
        this.direccion = direccion;
    }

    public String getDireccion() {
        return direccion;
    }
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    @Override
    public String toString() {
        return "Notificación Email: " +" mensaje="+ mensaje + "direccion=" + direccion;
    }
}
