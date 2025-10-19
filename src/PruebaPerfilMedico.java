import java.util.Scanner;

public class PruebaPerfilMedico {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese su primer nombre: ");
        String nombre = entrada.nextLine();

        System.out.print("Ingrese su apellido: ");
        String apellido = entrada.nextLine();

        System.out.print("Ingrese su sexo (M/F): ");
        String sexo = entrada.nextLine();

        System.out.print("Ingrese su día de nacimiento: ");
        int dia = entrada.nextInt();

        System.out.print("Ingrese su mes de nacimiento: ");
        int mes = entrada.nextInt();

        System.out.print("Ingrese su año de nacimiento: ");
        int anio = entrada.nextInt();

        System.out.print("Ingrese su altura (en cm): ");
        double altura = entrada.nextDouble();

        System.out.print("Ingrese su peso (en kg): ");
        double peso = entrada.nextDouble();


        PerfilMedico persona = new PerfilMedico(nombre, apellido, sexo, dia, mes, anio, altura, peso);


        System.out.println("\n****PERFIL MÉDICO****");
        System.out.printf("Nombre: %s %s%n", persona.getPrimerNombre(), persona.getApellido());
        System.out.printf("Sexo: %s%n", persona.getSexo());
        System.out.printf("Fecha de nacimiento: %02d/%02d/%d%n", persona.getDiaNacimiento(),
                persona.getMesNacimiento(), persona.getAnioNacimiento());
        System.out.printf("Altura: %.1f cm%n", persona.getAltura());
        System.out.printf("Peso: %.1f kg%n", persona.getPeso());


        System.out.println("\n=== RESULTADOS DE SALUD ===");
        System.out.printf("Edad: %d años%n", persona.calcularEdad());
        System.out.printf("Frecuencia cardíaca máxima: %d ppm%n", persona.calcularFrecuenciaMaxima());
        System.out.printf("Rango de frecuencia cardíaca esperada: %s%n", persona.calcularFrecuenciaEsperada());
        System.out.printf("Índice de masa corporal (BMI): %.1f%n", persona.calcularBMI());


        PerfilMedico.mostrarTablaBMI();

        entrada.close();
    }
}