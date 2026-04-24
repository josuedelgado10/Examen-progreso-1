public class EjercicioHotel {
    private String nombre;
    private String cedula;
    private int edad;
    private String tipoHabitacion;
    private int numerodehabitaciones;

    public EjercicioHotel(String nombre,String cedula, int edad, String tipoHabitacion, int numerodehabitaciones){
        this.nombre= nombre;
        this.cedula = cedula;
        if( edad > 18) { this.edad = edad;}
        else{ System.out.println("Debe ser mayor de edad para registrarse");}
        this.tipoHabitacion = tipoHabitacion;
        if(tipoHabitacion.equalsIgnoreCase("suite")&& numerodehabitaciones >2){
            this.numerodehabitaciones= 2;}
            else{ this.numerodehabitaciones= numerodehabitaciones;}
        }

    public int CalcularPago() {
        int tarifa = 0;
        if (tipoHabitacion.equalsIgnoreCase("Sencilla")) {
            tarifa = 40;
        } else if (tipoHabitacion.equalsIgnoreCase("doble")) {
            tarifa = 60;
        } else if (tipoHabitacion.equalsIgnoreCase("suite")) {
            tarifa = 80;
        }
        return tarifa* numerodehabitaciones;

    }

    public String Registro(){
        return cedula.substring(cedula.length()-5,cedula.length()-1);
    }



    public String getNombre(){
        return nombre;
    }
    public String getCedula(){
        return cedula;
    }
    public int getEdad() {
        return edad;
    }
    public String getTipoHabitacion() {
        return tipoHabitacion;
    }
    public int getNumerodehabitaciones() {
        return numerodehabitaciones;
    }



}
