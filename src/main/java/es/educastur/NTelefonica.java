package es.educastur;

public class NTelefonica extends Notificacion{
	
    private String numero;

    public NTelefonica (String mensaje, String numero){
    	super(mensaje);
        this.numero = numero;
    }
    public String getNumero() {
        return numero;
    }
    public void setNumero(String numero) {
        this.numero = numero;
    }

    @Override
    public String toString() {
        return "NTelefonica{" +" mensaje="+ mensaje  + "numero=" + numero + '}';
    }
}


