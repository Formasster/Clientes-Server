package es.educastur;
import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner; 
import es.educastur.NIE;
import es.educastur.NIF;
import es.educastur.TipoPago;



public class Cliente {
    
    private Documentacion id;
    private String nombre;
    private String telefono;
    private String direccion;
    private Date fechaNac;
    private boolean suscripcion=false;
    private TipoPago pagoPref= TipoPago.EFECTIVO;
    private ArrayList<Notificacion> notificaciones;
	private static ArrayList<Cliente> clientes = new ArrayList<>();



   
    public Cliente(Documentacion id, String nombre, String telefono, String direccion, Date fechaNac, boolean suscripcion, char pagoPref) {
		this.id = id;
		this.nombre = nombre;
		this.telefono = telefono;
		this.direccion = direccion;
		this.fechaNac = fechaNac;
		this.suscripcion = suscripcion;
		this.pagoPref = pagoPref;
		this.notificaciones = new ArrayList<>();
	}
    

	public static Cliente nuevoCliente(){
		Scanner sc = new Scanner(System.in);
		Cliente cliente = ;

       String id, nombre, telefono, direccion, fechaNac, suscripcion="", pagoPref;
            System.out.println("INTRODUZCA LOS DATOS DEL NUEVO CLIENTE(return para terminar): ");
            System.out.println("ID:");
            id=sc.nextLine();

        
        System.out.println("NUEVO USUARIO:");
        System.out.println();
        System.out.println("______________");
        System.out.println("ID:");
        id=sc.nextLine();
        System.out.println("NOMBRE:");
        nombre=sc.nextLine();
        do{
            System.out.println("TELEFONO:");
            telefono=sc.next();
        }while(!telefono.matches("[6-7][0-9]{8}")); 
        System.out.println("DIERCCIÓN:");
        direccion=sc.nextLine();
        do{
        	System.out.println("FECHA DE NACIMIENTO:");
        	fechaNac=sc.nextLine();
        }while(!LocalDate.parse(fechaNac.formatted("dd/MM/yyyy"))); 
        
        
        System.out.println("SUSCRIPCIÓN:");
        suscripcion=sc.nextLine();
        System.out.println("TIPO DE PAGO PREFERENTE(E,T,):");
        pagoPref=sc.nextLine();
        Cliente nuevo = new Cliente(id, nombre, telefono, direccion, fechaNac, suscripcion, pagoPref);
		clientes.add(nuevo);

		LocalDate.parse(fechaNac, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        
	 } 

	 public ArrayList<Notificacion> getNotificaciones() {
		return notificaciones;
	}

	public int infoClientes(){

	}

	public void notificacionesEn(){

	}

	

    public Documentacion getId() {
		return id;
	}

	public void setId(Documentacion id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public Date getFechaNac() {
		return fechaNac;
	}

	public void setFechaNac(Date fechaNac) {
		this.fechaNac = fechaNac;
	}

	public boolean isSuscripcion() {
		return suscripcion;
	}

	public void setSuscripcion(boolean suscripcion) {
		this.suscripcion = suscripcion;
	}

	public char getPagoPref() {
		return pagoPref;
	}

	public void setPagoPref(char pagoPref) {
		this.pagoPref = pagoPref;
	}



	}

  