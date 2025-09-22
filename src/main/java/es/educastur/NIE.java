package es.educastur;
    
    public class NIE extends Documentacion {
    
    private char letraInicial;

    public NIE (String numero, char letraInicial, char letraFinal){
        this.numero = numero;
        this.letraInicial = letraInicial;
        this.letraFinal = letraFinal;
    }

   
    public char getLetraInicial() {
        return letraInicial;
    }

    public void setLetraInicial(char letraInicial) {
        this.letraInicial = letraInicial;
    }
    
    @Override 
    
    public boolean validar() {
    	return (letraInicial == 'X' || letraInicial == 'Y' || letraInicial == 'Z')&&
    			numero.length() == 7 &&
    			Character.isLetter(letraFinal);
    }
    
    @Override
    
    public void mostrar() {
    	System.out.println("NIE: " + letraInicial + numero + "-" + letraFinal);
    }

    @Override
    public String toString() {
        return "NIE{" + "numero=" + numero + ", letraInicial=" + letraInicial + ", letraFinal=" + letraFinal + '}';
    }

}

