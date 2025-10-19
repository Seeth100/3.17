import java.time.LocalDate;
import java.time.Period;

public class PerfilMedico {
    private String primerNombre;
    private String apellido;
    private String sexo;
    private int diaNacimiento;
    private int mesNacimiento;
    private int anioNacimiento;
    private double altura; // en centímetros
    private double peso;   // en kilogramos


    public PerfilMedico(String primerNombre, String apellido, String sexo, int dia, int mes, int anio, double altura, double peso) {
        this.primerNombre = primerNombre;
        this.apellido = apellido;
        this.sexo = sexo;
        this.diaNacimiento = dia;
        this.mesNacimiento = mes;
        this.anioNacimiento = anio;
        this.altura = altura;
        this.peso = peso;
    }


    public void setPrimerNombre(String primerNombre) {
        this.primerNombre = primerNombre; }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    public void setSexo(String sexo) {
        this.sexo = sexo;
    }
    public void setDiaNacimiento(int diaNacimiento) {
        this.diaNacimiento = diaNacimiento;
    }
    public void setMesNacimiento(int mesNacimiento) {
        this.mesNacimiento = mesNacimiento;
    }
    public void setAnioNacimiento(int anioNacimiento) {
        this.anioNacimiento = anioNacimiento;
    }
    public void setAltura(double altura) {
        this.altura = altura;
    }
    public void setPeso(double peso) {
        this.peso = peso;
    }


    public String getPrimerNombre() {
        return primerNombre;
    }
    public String getApellido() {
        return apellido;
    }
    public String getSexo() {
        return sexo;
    }
    public int getDiaNacimiento() {
        return diaNacimiento;
    }
    public int getMesNacimiento() {
        return mesNacimiento;
    }
    public int getAnioNacimiento() {
        return anioNacimiento;
    }
    public double getAltura() {
        return altura;
    }
    public double getPeso() {
        return peso;
    }


    public int calcularEdad() {
        LocalDate fechaNacimiento = LocalDate.of(anioNacimiento, mesNacimiento, diaNacimiento);
        LocalDate hoy = LocalDate.now();
        return Period.between(fechaNacimiento, hoy).getYears();
    }


    public int calcularFrecuenciaMaxima() {
        return 220 - calcularEdad();
    }


    public String calcularFrecuenciaEsperada() {
        int maxima = calcularFrecuenciaMaxima();
        double min = maxima * 0.50;
        double max = maxima * 0.85;
        return String.format("%.0f - %.0f pulsaciones por minuto", min, max);
    }


    public double calcularBMI() {
        double alturaMetros = altura / 100.0;
        return peso / (alturaMetros * alturaMetros);
    }


    public static void mostrarTablaBMI() {
        System.out.println("\n****VALORES DE BMI****");
        System.out.println("Bajo peso: menos de 18.5");
        System.out.println("Normal: entre 18.5 y 24.9");
        System.out.println("Sobrepeso: entre 25 y 29.9");
        System.out.println("Obeso: 30 o más");
    }
}
