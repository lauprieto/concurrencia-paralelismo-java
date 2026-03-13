package ejercicio1;
public class SumaParalela {

    static class SumaParcial implements Runnable {

        private final int inicio;
        private final int fin;
        private final int numeroHilo;
        long resultado = 0;

        SumaParcial(int inicio, int fin, int numeroHilo) {
            this.inicio = inicio;
            this.fin = fin;
            this.numeroHilo = numeroHilo;
        }

        @Override
        public void run() {

            System.out.printf("Hilo %d iniciado → rango [%d - %d]%n",
                    numeroHilo, inicio, fin);

            for (int i = inicio; i <= fin; i++) {
                resultado += i;
            }

            System.out.printf("Hilo %d finalizado → suma parcial = %d%n",
                    numeroHilo, resultado);
        }
    }

    public static void main(String[] args) throws InterruptedException {

        System.out.println("=== Suma Paralela del 1 al 1,000,000 ===");

        SumaParcial tarea1 = new SumaParcial(1, 250000, 1);
        SumaParcial tarea2 = new SumaParcial(250001, 500000, 2);
        SumaParcial tarea3 = new SumaParcial(500001, 750000, 3);
        SumaParcial tarea4 = new SumaParcial(750001, 1000000, 4);

        Thread hilo1 = new Thread(tarea1);
        Thread hilo2 = new Thread(tarea2);
        Thread hilo3 = new Thread(tarea3);
        Thread hilo4 = new Thread(tarea4);

        long tiempoInicio = System.currentTimeMillis();

        hilo1.start();
        hilo2.start();
        hilo3.start();
        hilo4.start();

        hilo1.join();
        hilo2.join();
        hilo3.join();
        hilo4.join();

        long tiempoFin = System.currentTimeMillis();

        long sumaTotal = tarea1.resultado
                + tarea2.resultado
                + tarea3.resultado
                + tarea4.resultado;

        System.out.println("\n--- Resultados parciales ---");
        System.out.println("Hilo 1: " + tarea1.resultado);
        System.out.println("Hilo 2: " + tarea2.resultado);
        System.out.println("Hilo 3: " + tarea3.resultado);
        System.out.println("Hilo 4: " + tarea4.resultado);

        System.out.println("\nSuma total = " + sumaTotal);
        System.out.println("Tiempo de ejecución = " + (tiempoFin - tiempoInicio) + " ms");

        long esperado = (long) 1000000 * (1000000 + 1) / 2;

        System.out.println("Valor esperado = " + esperado);

        if (sumaTotal == esperado) {
            System.out.println("Resultado CORRECTO");
        } else {
            System.out.println("Resultado INCORRECTO");
        }
    }
}