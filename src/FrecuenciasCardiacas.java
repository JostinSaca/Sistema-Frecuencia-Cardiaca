
public class FrecuenciasCardiacas {
    private String nombre;
    private String apellido;
    private int fechaDia;
    private int fechaMes;
    private int fechaAnio;

    public FrecuenciasCardiacas(String nombre, String apellido, int fechaDia, int fechaMes, int fechaAnio) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaDia = fechaDia;
        this.fechaMes = fechaMes;
        this.fechaAnio = fechaAnio;
    }

    public int calcularEdad(int diaActual, int mesActual, int anioActual){
        int edad = anioActual-fechaAnio;
        if(mesActual< fechaMes|| mesActual== fechaMes && diaActual< fechaDia){
            edad--;
        }
        return edad;
    }

    public int calcularFrecuenciaMaxima(int diaActual, int mesActual, int anioActual){
        int edad = calcularEdad(diaActual,mesActual,anioActual);
        return 220-edad;

    }

    public double calcularFrecuenciaMinima(int diaActual, int mesActual, int anioActual){
        int fcMax =calcularFrecuenciaMaxima(diaActual, mesActual,anioActual);
        return fcMax*0.50;
    }

    public double calcularFrecuenciaMaximaRango(int diaActual, int mesActual, int anioActual){
        int fcMax =calcularFrecuenciaMaxima(diaActual,mesActual,anioActual);
        return fcMax*0.85;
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

    public int getFechaDia() {
        return fechaDia;
    }

    public void setFechaDia(int fechaDia) {
        this.fechaDia = fechaDia;
    }

    public int getFechaMes() {
        return fechaMes;
    }

    public void setFechaMes(int fechaMes) {
        this.fechaMes = fechaMes;
    }

    public int getFechaAnio() {
        return fechaAnio;
    }

    public void setFechaAnio(int fechaAnio) {
        this.fechaAnio = fechaAnio;
    }
}



