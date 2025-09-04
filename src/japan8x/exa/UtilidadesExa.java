package japan8x.exa;

import java.util.Locale;
import java.util.Scanner;

public class UtilidadesExa {
	
	public static double[] crearArray(Scanner sc) {
		
		//sc.useLocale(Locale.US);
		int longitud = 0;;			
		//sc = new Scanner(System.in);
		
		while (true) {
		
			System.out.println("\nIntroduce un número entero entre 1 y 100 para la longitud del vector : \n");
			//sc = new Scanner(System.in);
			longitud = sc.nextInt();
			
			if (longitud >=1 && longitud <= 100) break;
		
		}
		
		double vector[] = new double[longitud];
		
		for(int i = 0;i<vector.length;i++) {
			
			Scanner scan = new Scanner(System.in);
			System.out.println("\nIntroduce un número para la componente " + (i+1) + " del vector : \n");
			scan = new Scanner(System.in);
			vector[i] = scan.nextDouble();		
			
		}
		
		return vector;
		
	}
	
	public static void mostrarArray(double vector[]) {
		
		System.out.print("\nVector := [ ");
		
		for(int i = 0;i<vector.length;i++) {
			
			if (i == vector.length-1) {
				System.out.println(" " + vector[i] + " ]");
			} else {
				System.out.print(" " + vector[i] + ", ");
			}
			
		}
		
	}
	
	public static double calcularPromedio(double vector[]) {
		
		double promedio = 0;
		
		for(int i = 0;i<vector.length;i++) {
			
			promedio += vector[i];
			
		}
		
		promedio /= vector.length;
		
		return promedio;
		
	}
	
	public static double[] encontrarExtremos(double vector[]) {
		
		double extremos[] = {vector[0], vector[0]};
		
		double maximo, minimo;
		
		maximo = minimo = vector[0];
		
		for(int i = 1;i<vector.length;i++) {
			
			if (vector[i] > maximo) {
				
				maximo = vector[i];
				
			}
			
			if (vector[i] < minimo) {
				
				minimo = vector[i];
				
			}
			
		}
		
		extremos[0] = minimo;
		extremos[1] = maximo;
		
		return extremos;
		
	}
	
	public static double[] filtrarMayoresQuePromedio(double vector[], double promedio) {
		
		int contador = 0;
		
		//double mayor = promedio;
		
		for(int i = 0;i<vector.length;i++) {
			
			if (vector[i] > promedio) {
				
				contador += 1;
				
			}
			
		}
			
		double mayoresQuePromedio[] = new double[contador];
		
		//System.out.println("contador := " + contador);
		
		
		contador = 0;
			
		for(int i = 0;i<vector.length;i++) {
			
			if (vector[i] > promedio) {
					
				mayoresQuePromedio[contador] = vector[i];
				contador += 1;
				
			}
			
		}
		
		return mayoresQuePromedio;
		
	}
	
}

