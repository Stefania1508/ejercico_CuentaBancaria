import java.util.Scanner;

public class CuentaBancaria {
    String titular;
    Integer numeroCuenta;
    Integer saldo;

    public CuentaBancaria(String titular, Integer numeroCuenta, Integer saldo) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
    }

    public void mostrarInfo() {
        System.out.println("Titular:" + titular);
        System.out.println("Numero de cuenta:" + numeroCuenta);
        System.out.println("Saldo:" + saldo);
    }

    // deposito
    public void depositar(Integer monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("Deposito exitoso de" + monto);
        } else {
            System.out.println("No fue posible depositar.");
        }
    }

    // Retiro
    public void retirar(Integer monto) {
        if (monto > 0 && monto <= saldo) {
            saldo -= monto;
            System.out.println("Retiro exitoso de" + monto);
        } else {
            System.out.println("Fondos insuficientes.");
        }
    }

    // Transferencia
    public void transferir(CuentaBancaria destino, Integer monto) {
        if (monto > 0 && monto <= saldo) {
            saldo -= monto;
            destino.depositar(monto);
            System.out.println("Transferencia exitosa de " + monto + " a " + destino.titular);
        } else {
            System.out.println("Fondos insuficientes.");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //cuentas
        System.out.println("Crear cuenta 1");
        System.out.print("Titular: ");
        String titular1 = sc.nextLine();
        System.out.print("Numero de cuenta:");
        Integer numCuenta1 = sc.nextInt();
        System.out.print("Saldo inicial:");
        Integer saldo1 = sc.nextInt();
        CuentaBancaria cuenta1 = new CuentaBancaria(titular1, numCuenta1, saldo1);

        System.out.println(" Crear cuenta 2");
        System.out.print("Titular:");
        String titular2 = sc.nextLine();
        System.out.print("Número de cuenta:");
        Integer numCuenta2 = sc.nextInt();
        System.out.print("Saldo inicial: ");
        Integer saldo2 = sc.nextInt();
        CuentaBancaria cuenta2 = new CuentaBancaria(titular2, numCuenta2, saldo2);

        System.out.println("Datos de cuenta");
        cuenta1.mostrarInfo();
        cuenta2.mostrarInfo();

        System.out.print("Monto a depositar:");
        cuenta1.depositar(sc.nextInt());

        System.out.print("Monto a retirar:");
        cuenta2.retirar(sc.nextInt());

        System.out.println("Datos de cuenta actualizados");
        cuenta1.mostrarInfo();
        cuenta2.mostrarInfo();

}
}
