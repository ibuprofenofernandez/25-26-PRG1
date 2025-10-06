package entregas.reto001;

import java.util.Scanner;

public class ConversorDuracion {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final int SEGUNDOS_POR_MINUTO = 60;
        final int MINUTOS_POR_HORA = 60;
        final int SEGUNDOS_POR_HORA = SEGUNDOS_POR_MINUTO * MINUTOS_POR_HORA;
        final int HORAS_POR_DIA = 24;
        final int SEGUNDOS_POR_DIA = HORAS_POR_DIA * SEGUNDOS_POR_HORA;

        System.out.println("¿Cuántos segundos desea convertir?");
        int segundos = scanner.nextInt();

        int dias = segundos / SEGUNDOS_POR_DIA;
        segundos = segundos - (dias * SEGUNDOS_POR_DIA);
        int horas = segundos / SEGUNDOS_POR_HORA;
        segundos = segundos - (horas * SEGUNDOS_POR_HORA);
        int minutos = segundos / SEGUNDOS_POR_MINUTO;
        segundos = segundos - (minutos * SEGUNDOS_POR_MINUTO);

        System.out.println(dias + " dia" + (dias > 1 ? "s" : ""));
        System.out.println(horas + " hora" + (horas > 1 ? "s" : ""));
        System.out.println(minutos + " minuto" + (minutos > 1 ? "s" : ""));
        System.out.println(segundos + " segundo" + (segundos > 1 ? "s" : ""));

    }
}
