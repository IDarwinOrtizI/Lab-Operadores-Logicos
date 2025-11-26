
package Ejercicio;

import java.util.Scanner;

public class ValidadorPerfilUsuario {
    public static void datosusuario(){
        Scanner scanner = new Scanner(System.in);
        String nombreUsuario;
        int edad;
        double saldoCuenta;
        boolean esPremium;

        System.out.println("Digite su nombre");
        nombreUsuario = scanner.nextLine();
        scanner.nextLine();

        System.out.println("Digite su edad");
        edad = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Digite su saldo en la cuenta");
        saldoCuenta = scanner.nextDouble();
        scanner.nextLine();

        System.out.println("Digite si cuenta con premium (true o false)");
        esPremium = scanner.nextBoolean();
        scanner.nextLine();

        //Se pasan los datos
        Acceso(nombreUsuario,edad,saldoCuenta,esPremium);
    }

    public static void Acceso(String nombreUsuario, int edad, double saldoCuenta, boolean esPremium){
        //Acceso Exclusivo
        boolean accesoExclusivo = (edad >= 18) && esPremium;
        System.out.println("¿Puede A La Parte Exclusiva ?"+accesoExclusivo);

        //Califica Promocion
        boolean promocion = (saldoCuenta>1000) || (edad<25);
        System.out.println("¿Eres beneficiario De La Promocion? "+promocion);

        //perfil inCompleto
        boolean perfilinCompleto = (saldoCuenta == 0) || "invitado".equals(nombreUsuario);
        System.out.println("¿Su perfil esta completo? "+!perfilinCompleto);

        //Perfil Activo Total
        boolean perfilActivo = (!perfilinCompleto) && (accesoExclusivo || promocion);
        System.out.println("¿Tu Perfil Es Activo Total? "+perfilActivo);
    }
}
