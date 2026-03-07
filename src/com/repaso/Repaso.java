package com.repaso;

import java.util.Scanner;

public class Repaso {

	static Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
		int opcion=0;
		do{
			System.out.println("1. Ciclos y Operaciones Numéricas");
			System.out.println("2. Condiciones y Dividibilidad");
			System.out.println("3. Uso de switch");
			System.out.println("4. Análisis Numérico");
			System.out.println("5. Patrones y Transformaciones");
			System.out.println("6. Salir");
			opcion = pedirEntero("Ingrese la opción: ");
			
			switch(opcion) {
			case 1:
				System.out.println("\nCiclos y Operaciones Numéricas");
				ciclosOperaciones(0);
				pausar();
				break;
			case 2:
				System.out.println("\nCondiciones y Dividibilidad");
				condicionesYDivisibilidad(0);
				pausar();
				break;
			case 3:
				System.out.println("\nUso de switch");
				usoDeSwitch(0);
				pausar();
				break;
			case 4:
				System.out.println("\nAnálisis Numérico");
				analisisNumerico(0);
				pausar();
				break;
			case 5:
				System.out.println("\nPatrones y Transformaciones");
				patronesYTransformaciones(0);
				pausar();
				break;
			case 6:
				System.out.println("\nSalir\n");
				System.out.println("Usted ha salido del programa...");
				break;
				default: System.out.println("Usted ingreso una opción inválida.\n");
			}
			
		}while(opcion!=6);
		
		sc.close();
	}
	public static int pedirEntero(String pedir) {
		System.out.print(pedir);
		return sc.nextInt();
	}
	public static double pedirDouble(String pedir) {
		System.out.print(pedir);
		return sc.nextDouble();
	}
	public static void pausar() {
		System.out.println("\nPresione Enter para continuar...");
		sc.nextLine();
		sc.nextLine();
	}
	//Método con los Ciclos y Operadores con los ejercicios del 1 al 5
	public static void ciclosOperaciones(int opcion) {
		do {
			System.out.println("1. Ejercicio 1");
			System.out.println("2. Ejercicio 2");
			System.out.println("3. Ejercicio 3");
			System.out.println("4. Ejercicio 4");
			System.out.println("5. Ejercicio 5");
			System.out.println("6. Salir");
			opcion = pedirEntero("Ingrese una opción: ");
			switch(opcion) {
			case 1:
				System.out.println("\nEjercicio 1");
				ejercicio1(0);
				pausar();
				break;
			case 2:
				System.out.println("\nEjercicio 2");
				ejercicio2(0);
				pausar();
				break;
			case 3:
				System.out.println("\nEjercicio 3");
				ejercicio3(0);
				pausar();
				break;
			case 4:
				System.out.println("\nEjercicio 4");
				ejercicio4(0);
				pausar();
				break;
			case 5:
				System.out.println("\nEjercicio 5");
				ejercicio5(0);
				pausar();
				break;
			case 6: 
				System.out.println("\nSalir");
				break;
				default: System.out.println("Usted ingreso una opción inválida.\n");
			}
		} while(opcion!=6);
	}
	//Devuelve la suma de los números divisibles entre 1 a número
	public static void ejercicio1(int numero) {
		int suma=0;
		numero = pedirEntero("Ingrese un valor: ");
		 for(int i=1;i<=numero;i++){
			 if(i%4==0){
				 suma +=i;	 
			 }
		 }
		 System.out.println("La suma de los números divisibles es: "+ suma);
	}
	//Devuelve el factorial de un número, los numeros negativos no
	public static void ejercicio2(int numero) {
		boolean validar = false;
		do {
		try {
			numero = pedirEntero("Ingrese un valor positivo: ");
			System.out.println("El factorial de " + numero + " es: " + factorial(numero));
			validar = true;
		}catch(IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}
		}while(!validar);
	}
	public static int factorial(int numero) {
		if(numero<0){
			throw new IllegalArgumentException("Error: Usted ha utilizado un número negativo!");		
		}
		if(numero==0 || numero==1) {
			return 1;
		} else {
			return numero*factorial(numero-1);
		}
	}
	//Pide una cantidad de numeros y devuelve la cantidad de numeros positivos, negativos y ceros ingresados
	public static void ejercicio3(int numero) {
		int positivos=0, cero=0, negativos=0;
		int cantidad = pedirEntero("Ingrese la cantidad de números: ");
		for (int i=0; i<cantidad; i++) {
			numero = pedirEntero("Ingrese un numero: ");
			if (numero<0) {
				negativos++;
			} else if (numero==0) {
				cero++;
			} else {
				positivos++;
			}
		}
		System.out.println("La cantidad de numeros positivos es: "+ positivos);
		System.out.println("La cantidad de numeros negativos es: "+ negativos);
		System.out.println("La cantidad de ceros es: "+ cero);
	}
	//Devuelve el promedio de la suma de los números pares de entre 1 a número
	public static void ejercicio4(int numero) {
		double promedio=0; 
		int suma=0, contador=0;
		numero = pedirEntero("Ingrese un número: ");
		for(int i=1; i<=numero; i++) {
			if(i%2==0) {
				suma += i;
				contador++;	
			}
		}
		promedio = suma/contador;
		System.out.println("El promedio de los números pares de 1 hasta el " + numero + " es: " + promedio);
	}
	//Devuelve la suma de los dígitos del número ingresado
	public static void ejercicio5(int numero) {
		numero = Math.abs(pedirEntero("Ingrese un número: "));
		int suma=0;
		while (numero>0) {
			suma+=numero%10;
			numero /=10;
		}
		System.out.println("La suma de los dígitos es: "+suma);
	}
	//Método de Condiciones y Divisibilidad con los ejercicios del 6 al 8
	public static void condicionesYDivisibilidad(int opcion) {
		do {
			System.out.println("1. Ejercicio 6");
			System.out.println("2. Ejercicio 7");
			System.out.println("3. Ejercicio 8");
			System.out.println("4. Salir");
			opcion = pedirEntero("Ingrese una opción: ");
			switch(opcion) {
			case 1:
				System.out.println("\nEjercicio 6");
				ejercicio6(0);
				pausar();
				break;
			case 2:
				System.out.println("\nEjercicio 7");
				ejercicio7(0);
				pausar();
				break;
			case 3:
				System.out.println("\nEjercicio 8");
				ejercicio8(0);
				pausar();
				break;
			case 4:
				System.out.println("\nSalir");
				break;
				default: System.out.println("Usted ingreso una opción inválida.\n");
			}
		} while(opcion!=4);
			
	}
	//Examina si el número ingresado es multiplo de 7 o 10, ambos o de ninguno.
	public static void ejercicio6(int numero) {
		numero=pedirEntero("Ingrese un número: ");
		if (numero%7==0 && numero%11==0) {
		System.out.println("El numero "+numero+" es multiplo de 7 y de 11");
		} else if(numero%7==0) {
			System.out.println("El número "+numero+" es multipo de 7");
		} else if(numero%11==0) {
			System.out.println("El numero "+numero+"es multiplo de 11");
		}else {
			System.out.println("El numero "+numero+" no es mutiplo de 7 o de 11");
		}
	}
	//Devuelve todos los números divisibles entre 3 pero no entre 2 desde 1 a número
	public static void ejercicio7(int numero) {
		numero = pedirEntero("Ingrese un número: ");
		System.out.print("Los numeros divisibles entre 3 y que no son divisibles entre 2 son: ");
		for(int i=1;i<=numero;i++) {
			if(i%3==0 && i%2!=0) {
				System.out.print(i+" ");
			}
		}
	}
	//Devuelve según la hora ingresada si es de madrugada, mañana, tarde o noche
	public static void ejercicio8(int hora) {
		hora=pedirEntero("Ingrese la hora: ");
		if(hora>=0 && hora<6) {
			System.out.println("Madrugada");
		}else if(hora>=6 && hora<12) {
			System.out.println("Mañana");
		}else if(hora>=12 && hora<19) {
			System.out.println("Tarde");
		}else {
			System.out.println("Noche");
		}
	}
	//Método de Uso de Switch con los ejercicios del 9 al 10
	public static void usoDeSwitch(int opcion) {
		do {
			System.out.println("1. Ejercicio 9");
			System.out.println("2. Ejercicio 10");
			System.out.println("3. Salir");
			opcion = pedirEntero("Ingrese una opción: ");
			switch(opcion) {
			case 1:
				System.out.println("\nEjercicio 9");
				ejercicio9(0);
				pausar();
				break;
			case 2:
				System.out.println("\nEjercicio 10");
				ejercicio10(0);
				pausar();
				break;
			case 3:
				System.out.println("\nSalir");
				break;
				default: System.out.println("Usted ingreso una opción inválida.\n");
			}
		} while(opcion!=3);
	}
	//Pide ingresar un número de entre 1 a 5 y devuelve su número Romano
	public static void ejercicio9(int numero) {
		numero = pedirEntero("Ingrese un número de 1 a 5: ");
		switch(numero) {
		case 1: System.out.println("Romano: I");
			break;
		case 2: System.out.println("RomanoII");
		break;
		case 3: System.out.println("Romano: III");
		break;
		case 4: System.out.println("Romano: IV");
		break;
		case 5: System.out.println("Romano: V");
		break;
		default: System.out.println("Usted ingreso una opción inválida.\n");
		}
	}
	//Ingresa dos números y según la operación que elija el usuario los suma, resta o multiplica
	public static void ejercicio10(int opcion) {
		int num1=pedirEntero("Ingrese el primer número: ");
		int num2=pedirEntero("Ingrese el segundo número: ");
		
		System.out.println("1. Sumar\n2. Restar\n3. Mulplicar");
		opcion=pedirEntero("Ingrese la opción: ");
		switch(opcion) {
		case 1:
			int suma =num1+num2;
			System.out.println("La suma es: "+suma);
			break;
		case 2:
			int resta =num1-num2;
			System.out.println("La resta es: "+resta);
			break;
		case 3:
			int multiplicar =num1*num2;
			System.out.println("La multiplicación es: "+multiplicar);
			break;
		}
	}
	//Método de Análisis Numéricos con los ejercicios del 11 al 15
	public static void analisisNumerico(int opcion) {
		do {
			System.out.println("1. Ejercicio 11");
			System.out.println("2. Ejercicio 12");
			System.out.println("3. Ejercicio 13");
			System.out.println("4. Ejercicio 14");
			System.out.println("5. Ejercicio 15");
			System.out.println("6. Salir");
			opcion = pedirEntero("Ingrese una opción: ");
			switch(opcion) {
			case 1:
				System.out.println("\nEjercicio 11");
				ejercicio11(0,0);
				pausar();
				break;
			case 2:
				System.out.println("\nEjercicio 12");
				ejercicio12(0);
				pausar();
				break;
			case 3:
				System.out.println("\nEjercicio 13");
				ejercicio13(0);
				pausar();
				break;
			case 4:
				System.out.println("\nEjercicio 14");
				ejercicio14(0);
				pausar();
				break;
			case 5:
				System.out.println("\nEjercicio 15");
				ejercicio15(0);
				pausar();
				break;
			case 6: 
				System.out.println("\nSalir");
				break;
				default: System.out.println("Usted ingreso una opción inválida.\n");
			}
		} while(opcion!=6);
	}
	//Pide ingresar dos números y evalua cual es el número mayor, menor y su diferencia absoluta, osea que no importa si uno de los numeros es negativo
	public static void ejercicio11(int a, int b) {
		a=pedirEntero("Ingrese el número a: ");
		b=pedirEntero("Ingrese el número b: ");
		
		if(a>b) {
			System.out.println("El número mayor es: "+a);
			System.out.println("El número menor es: "+b);
		}else {
			System.out.println("El número mayor es: "+b);
			System.out.println("El número menor es: "+a);
		}
		int resta=Math.abs(a-b);
		System.out.println("La diferencia absoluta es: "+resta);
	}
	//Pide un número y hace la tabla de dividir de ese número, si se ingresa 0 da error
	public static void ejercicio12(int numero) {
		boolean validar=false;
		do {
			try {
				numero = pedirEntero("Ingrese un número: ");
				if(numero==0) {
					throw new IllegalArgumentException("Error: no se puede dividir entre 0!\n");
				}
				validar=true; 
			}catch(IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
		}while(!validar);
		System.out.println("Tabla del "+numero);
		for(int i=numero;i<=numero*10;i+=numero) {
			int division=i/numero;
			System.out.println(i+" / "+numero+" = "+division);
		}
	}
	//Pide ingresar un número y devuelve la cantidad de dígitos pares de ese número
	public static void ejercicio13(int numero) {
		numero = Math.abs(pedirEntero("Ingrese un número: "));
		int pares=0, cantidad=0;
		while (numero>0) {
			pares=numero%10;
			numero /=10;
			if(pares%2==0) {
				cantidad++;
			}
		}
		System.out.println("La cantidad de dígitos pares es: " + cantidad);
	}
	//Pide un número y lo examina para saber si es un número triangulo o no
	public static void ejercicio14(int numero) {
		numero = pedirEntero("Ingrese un numero: ");
		int suma = 0;
	    int k = 0;    
	    while (suma < numero) {
	        k++;
	        suma += k;
	    }
	    if (suma == numero) {
	        System.out.println("El "+ numero + " es triangular (k=" + k + ")");
	    } else {
	        System.out.println("El "+numero + " no es triangular");
	    }
	}
	//Pide una cantidad de numeros y devuelve el promedio de la suma de todos lo números negativos ingresados
	public static void ejercicio15(double numero) {
		double suma=0, divisor=0, promedio=0;
		int cantidad=pedirEntero("Ingrese la cantidad de numeros: ");
		for(int i=0; i<cantidad;i++) {
			numero=pedirDouble("Ingrese un número: ");
			if (numero<0) {
				divisor++;
				suma += numero;
				promedio = suma/divisor;
			}
		}
		if(promedio<0) {
			System.out.println("El promedio de los números negativos es: "+promedio);
		} else {
			System.out.println("No hay numeros negativos");
		}
	}
	//Método Patrones y Transformaciones con los ejercicios del 16 al 20
	public static void patronesYTransformaciones(int opcion) {
		do {
			System.out.println("1. Ejercicio 16");
			System.out.println("2 .Ejercicio 17");
			System.out.println("3. Ejercicio 18");
			System.out.println("4. Ejercicio 19");
			System.out.println("5. Ejercicio 20");
			System.out.println("6. Salir");
			opcion = pedirEntero("Ingrese una opción: ");
			switch(opcion) {
			case 1:
				System.out.println("\nEjercicio 16");
				ejercicio16(0);
				pausar();
				break;
			case 2:
				System.out.println("\nEjercicio 17");
				ejercicio17(0);
				pausar();
				break;
			case 3:
				System.out.println("\nEjercicio 18");
				ejercicio18(0);
				pausar();
				break;
			case 4:
				System.out.println("\nEjercicio 19");
				ejercicio19(0);
				pausar();
				break;
			case 5:
				System.out.println("\nEjercicio 20");
				ejercicio20(0);
				pausar();
				break;
			case 6: 
				System.out.println("\nSalir");
				break;
				default: System.out.println("Usted ingreso una opción inválida.\n");
			}
		} while(opcion!=6);
	}
	//Pide una cantidad y devuelve la cantidad ingresada de números multiplos de 6 
	public static void ejercicio16(int numero) {
		numero=pedirEntero("Ingrese la cantidad de multiplos: ");
		System.out.print("Los primeros "+numero+" multiplos de 6 son: ");
		for(int i=0; i<numero*6;i++) {
			if(i%6==0) {
				System.out.print(i+" ");
			}
		}
	}
	//Pide un número y evalua si ese número es potencia de 2
	public static void ejercicio17(int numero) {
		int potencia=1;
		numero =pedirEntero("Ingrese un número: ");
		while(potencia<numero) {
			potencia*=2;
		}
		if(potencia==numero) {
			System.out.println("El numero "+numero+" es potencia de 2");
		}else {
			System.out.println("El numero "+numero+" no es potencia de 2");
		}
	} 
	//Pide un número e invierte el orden de los digitos del número ingresado
	public static void ejercicio18(int numero) {
		numero=pedirEntero("Ingrese un número: ");
		int invertir=0;
		System.out.print("El número invertido es: ");
		while (numero>0) {
			invertir =numero%10;
			numero /=10;
		System.out.print(invertir);
		}
		
	}
	//Pide un número y devuelve si la suma de los numeros de entre 1 a numero ingresado es par o impar
	public static void ejercicio19(int numero) {
		int suma=0;
		numero=pedirEntero("Ingrese un número: ");
		for(int i=1;i<numero;i++) {
			suma+=i;
		}
		if(suma%2==0) {
			System.out.println("La suma de los números de 1 a "+numero+" es par");
		} else {
			System.out.println("La suma de los números de 1 a "+numero+" es impar");
		}
	}
	//Pide ingresar una temperatura en °C y la devuelve n °F
	public static void ejercicio20(double numero) {
		double farenheit=0;
		numero =pedirEntero("Ingrese la temperatura en °C: ");
		farenheit=(numero*9/5)+32;
		System.out.print("La temperatura en °F es: "+ farenheit +" °F");
	}
}
