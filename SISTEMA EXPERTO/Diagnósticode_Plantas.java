import java.util.Scanner;

public class Diagnósticode_Plantas {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("¿La planta tiene hojas amarillas? (Si/No)");
        String hojasAmarillas = sc.nextLine();

        if (hojasAmarillas.equalsIgnoreCase("Si")) {
            System.out.println("¿La tierra está seca? (Si/No)");
            String tierraSeca = sc.nextLine();

            if (tierraSeca.equalsIgnoreCase("Si")) {
                System.out.println("Diagnóstico: Falta de agua.");
            } else {
                System.out.println("Diagnóstico: Otro posible problema (no identificado).");
            }

        } else {
            System.out.println("¿La planta tiene hojas marrones? (Si/No)");
            String hojasMarrones = sc.nextLine();

            if (hojasMarrones.equalsIgnoreCase("Si")) {
                System.out.println("¿La tierra está húmeda? (Si/No)");
                String tierraHumeda = sc.nextLine();

                if (tierraHumeda.equalsIgnoreCase("Si")) {
                    System.out.println("Diagnóstico: Exceso de agua.");
                } else {
                    System.out.println("Diagnóstico: Otro posible problema (no identificado).");
                }

            } else {
                System.out.println("¿La planta tiene manchas blancas en las hojas? (Si/No)");
                String manchas = sc.nextLine();

                if (manchas.equalsIgnoreCase("Si")) {
                    System.out.println("Diagnóstico: Hongo.");
                } else {
                    System.out.println("¿La planta está débil? (Si/No)");
                    String debil = sc.nextLine();

                    if (debil.equalsIgnoreCase("Si")) {
                        System.out.println("¿Las hojas se caen? (Si/No)");
                        String hojasCaen = sc.nextLine();

                        if (hojasCaen.equalsIgnoreCase("Si")) {
                            System.out.println("Diagnóstico: Falta de nutrientes.");
                        } else {
                            System.out.println("Diagnóstico: Otro problema no registrado.");
                        }
                    } else {
                       
                        System.out.println("¿Las hojas están mordidas? (Si/No)");
                        String mordidas = sc.nextLine();

                        if (mordidas.equalsIgnoreCase("Si")) {
                            System.out.println("Diagnóstico: Plaga de insectos.");
                        } else {
                           
                            System.out.println("¿La planta no florece? (Si/No)");
                            String noFlorece = sc.nextLine();

                            if (noFlorece.equalsIgnoreCase("Si")) {
                                System.out.println("¿Recibe poca luz? (Si/No)");
                                String pocaLuz = sc.nextLine();

                                if (pocaLuz.equalsIgnoreCase("Si")) {
                                    System.out.println("Diagnóstico: Falta de luz solar.");
                                } else {
                                    System.out.println("Diagnóstico: Otro problema no identificado.");
                                }
                            } else {
                                System.out.println("No se pudo determinar el problema.");
                            }
                        }
                    }
                }
            }
        }

        sc.close();
    }
    
}
