package es.educastur;

public enum TipoPago {
	
	EFECTIVO('E', "efectivo"),
	TRANSFERENCIA('T', "transferencia"),
	CREDITO('C', "targeta de crédito");
    
    private char codigo;    
    private String nombre;


    TipoPago (char codigo, String numero){
        this.codigo = codigo;
        this.nombre = nombre;
    }

    public char getCodigo() {
        return codigo;
    }
    public String getNombre() {
        return nombre;
    }
    }
