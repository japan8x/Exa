package japan8x.exa;

import java.util.Scanner;

public class Exa {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		
		double vector[] = UtilidadesExa.crearArray(sc);
		
		UtilidadesExa.mostrarArray(vector);
		
		double promedio = UtilidadesExa.calcularPromedio(vector);
		
		System.out.println("\nPromedio := " + promedio + "\n");
		
		double extremos[] = UtilidadesExa.encontrarExtremos(vector);
		
		System.out.println("\n( mínimo, máximo ) := ( " + extremos[0] + ", " + extremos[1] + " )\n");
		
		double vectorMayoresQuePromedio[] = UtilidadesExa.filtrarMayoresQuePromedio(vector, promedio);
		
		System.out.print("\nVectorMayoresQuePromedio := [ ");
		
		for(int i = 0;i<vectorMayoresQuePromedio.length;i++) {
			
			if (i == vectorMayoresQuePromedio.length-1) {
				System.out.println(" " + vectorMayoresQuePromedio[i] + " ]");
			} else {
				System.out.print(" " + vectorMayoresQuePromedio[i] + ", ");
			}
			
		}

	}

}
