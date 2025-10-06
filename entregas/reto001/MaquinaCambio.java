package entregas.reto001;

import java.util.Scanner;

class MaquinaCambio {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final int BILLETE_100 = 100;
        final int BILLETE_50 = 50;
        final int BILLETE_20 = 20;
        final int BILLETE_10 = 10;
        final int BILLETE_5 = 5;
        final int BILLETE_2 = 2;

        System.out.println("¿Cuánto tiene que pagar?");
        int porPagar = scanner.nextInt();

        System.out.println("¿Con cuánto paga?");
        int entregado = scanner.nextInt();

        int porDevolver = entregado - porPagar;

        int billetes100 = porDevolver / BILLETE_100;
        porDevolver = porDevolver - billetes100 * BILLETE_100;

        int billetes50 = porDevolver / BILLETE_50;
        porDevolver = porDevolver - billetes50 * BILLETE_50;

        int billetes20 = porDevolver / BILLETE_20;
        porDevolver = porDevolver - billetes20 * BILLETE_20;

        int billetes10 = porDevolver / BILLETE_10;
        porDevolver = porDevolver - billetes10 * BILLETE_10;

        int billetes5 = porDevolver / BILLETE_5;
        porDevolver = porDevolver - billetes5 * BILLETE_5;

        int billetes2 = porDevolver / BILLETE_2;
        porDevolver = porDevolver - billetes2 * BILLETE_2;

        String mensajeFinal = "";
        mensajeFinal = mensajeFinal
                + ((billetes100 > 0) ? (billetes100 + " billete" + ((billetes100 == 1) ? "" : "s") + " de 100 ") + "\n" : "");
        mensajeFinal = mensajeFinal + ((billetes50 > 0) ? (billetes50 + " billete" + ((billetes50 == 1) ? "" : "s") + " de 50 ") + "\n" : "");
        mensajeFinal = mensajeFinal + ((billetes20 > 0) ? (billetes20 + " billete" + ((billetes20 == 1) ? "" : "s") + " de 20 ") + "\n" : "");
        mensajeFinal = mensajeFinal + ((billetes10 > 0) ? (billetes10 + " billete" + ((billetes10 == 1) ? "" : "s") + " de 10 ") + "\n" : "");
        mensajeFinal = mensajeFinal + ((billetes5 > 0) ? (billetes5 + " billete" + ((billetes5 == 1) ? "" : "s") +  " de 5 ") + "\n" : "");
        mensajeFinal = mensajeFinal + ((billetes2 > 0) ? (billetes2 + " billete" + ((billetes2 == 1) ? "" : "s") +  " de 2 ") + "\n" : "");
        mensajeFinal = mensajeFinal + ((porDevolver > 0) ? (porDevolver + " billete" + ((billetes2 == 1) ? "" : "s") +  " de 1 ") + "\n" : "");

        System.out.println(mensajeFinal);
    }
}