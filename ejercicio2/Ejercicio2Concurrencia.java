package ejercicio2;
public class Ejercicio2Concurrencia {

    static class CuentaBancaria {

        private int saldo;

        public CuentaBancaria(int saldoInicial) {
            this.saldo = saldoInicial;
        }

        public synchronized void retirar(String cliente, int monto) {

            System.out.println(cliente + " intenta retirar $" + monto +
                    " | Saldo actual: $" + saldo);

            if (saldo >= monto) {

                try {
                    Thread.sleep(100); 
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                saldo -= monto;

                System.out.println(cliente + " retiro EXITOSO | Saldo restante: $" + saldo);

            } else {

                System.out.println(cliente + " retiro RECHAZADO | Fondos insuficientes");
            }

            System.out.println("---------------------------------------");
        }

        public int getSaldo() {
            return saldo;
        }
    }

    static class Cliente implements Runnable {

        private final CuentaBancaria cuenta;
        private final String nombre;
        private final int monto;

        public Cliente(String nombre, CuentaBancaria cuenta, int monto) {
            this.nombre = nombre;
            this.cuenta = cuenta;
            this.monto = monto;
        }

        @Override
        public void run() {
            cuenta.retirar(nombre, monto);
        }
    }

    public static void main(String[] args) throws InterruptedException {

        System.out.println("=== Simulación de Cuenta Bancaria Compartida ===");
        System.out.println("Saldo inicial: $1000");
        System.out.println("Cada cliente intentará retirar $400");
        System.out.println("---------------------------------------");

        CuentaBancaria cuenta = new CuentaBancaria(1000);

        Thread cliente1 = new Thread(new Cliente("Cliente 1", cuenta, 400));
        Thread cliente2 = new Thread(new Cliente("Cliente 2", cuenta, 400));
        Thread cliente3 = new Thread(new Cliente("Cliente 3", cuenta, 400));

        cliente1.start();
        cliente2.start();
        cliente3.start();

        cliente1.join();
        cliente2.join();
        cliente3.join();

        System.out.println("\n=== RESULTADO FINAL ===");
        System.out.println("Saldo final de la cuenta: $" + cuenta.getSaldo());
    }
}