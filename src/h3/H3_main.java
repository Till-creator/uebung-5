package h3;

public class H3_main {
    public static void main(String[] args) {

        int[][] einheiten = {
                {50000, 20000, 10000, 5000, 2000,
                 1000,  500,   200,   100,  50,
                 20,    10,    5,     2,    1},
                {0, 0, 0, 0, 0,
                 0, 0, 0, 0, 0,
                 0, 0, 0, 0, 0}
        };

        int input = 6279;

        for (int i = 0; i < einheiten[0].length; i++) {
            int wert = einheiten[0][i];

            if (input >= wert) {
                int anzahl = input / wert;
                einheiten[1][i] = anzahl;
                input = input % wert;
            }
        }

        System.out.println("Werte-Zeile:");
        for (int i = 0; i < einheiten[0].length; i++) {
            System.out.print(einheiten[0][i] + " ");
        }
        System.out.println();

        System.out.println("Anzahl-Zeile:");
        for (int i = 0; i < einheiten[1].length; i++) {
            System.out.print(einheiten[1][i] + " ");
        }
        System.out.println();
    }
}
