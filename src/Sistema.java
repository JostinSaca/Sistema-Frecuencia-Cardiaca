import java.util.Scanner;

public class Sistema {
    private Scanner sc;
    public Sistema(){
        sc = new Scanner(System.in);
    }

    public FrecuenciasCardiacas crearPersona(){
        System.out.println("INGRESE LOS SIGUIENTES DATOS DE LA PERSONAS");
        System.out.print("Nombre:");
        String nombre = sc.next();
        System.out.print("Apellido:");
        String apellido = sc.next();
        System.out.println("Fecha de Nacimiento");
        System.out.print("Dia:");
        int dia = sc.nextInt();
        System.out.print("Mes:");
        int mes = sc.nextInt();
        System.out.print("Anio:");
        int anio = sc.nextInt();

        FrecuenciasCardiacas per = new FrecuenciasCardiacas(nombre,apellido,dia,mes,anio);
        return per;
    }

    public void mostrarInformacion(FrecuenciasCardiacas persona){
        System.out.println("INFORMACION PERSONA");
        System.out.println("Nombre:"+persona.getNombre());
        System.out.println("Apellido:"+persona.getApellido());
        System.out.println("FECHA DE Nacimiento");
        System.out.println(persona.getFechaDia()+"/"+persona.getFechaMes()+"/"+ persona.getFechaAnio());
        int edad = persona.CalcularEdad(19,4,2026);
        System.out.println("Edad:"+edad+ "anios");
        int fcMax =persona.calcularFrecuenciaMaxima(19,4,2026);
        double min = persona.calcularFrecuenciaMinima(19,4,2026);
        double max = persona.calcularFrecuenciaMaximaRango(19,4,2026);
        System.out.println("Frecuencia Maxima:"+fcMax);
        System.out.println("Rango de frecuencia:"+min+"-"+max);




    }


}
