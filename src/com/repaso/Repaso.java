package com.repaso;

import java.util.Scanner;


public class Repaso {

	static Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
		prueba();
;	}
	public static int pedirEntero(String pedir) {
		System.out.println(pedir);
		return sc.nextInt();
	}
	public static double pedirDouble(String pedir) {
		System.out.println(pedir);
		return sc.nextDouble();
	}
	public static String pedirString(String pedir) {
		System.out.println(pedir);
		return sc.nextLine();
	}
	public static void ciclosOperaciones(int numero) {
		int suma=0;
		numero = pedirEntero("Ingrese un valor");
		 for(int i=1;i<=numero;i++){
			 if(i%4==0){
				 suma +=i;	 
			 }
		 }
		 System.out.println("La suma de los números divisibles es: "+ suma);
	}
	public static void prueba() {
		int a,b;
		String letra;
		a=pedirEntero("Ingrese un número");
		sc.nextLine();
		letra=pedirString("Ingrese una palabra");
		b =pedirEntero("Ingrese un valor");
		System.out.println("Los número y la letra son: "+a+" , "+b+" , "+letra);
	}
	/*public static void sumaNumero() {
		Integer numero=0;
		Integer digitos=0;
		numero = pedirEntero("Ingrese un número");
		digitos = numero.toString();
	}*/
}
