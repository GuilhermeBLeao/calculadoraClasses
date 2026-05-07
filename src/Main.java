import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Calculadora calc = new Calculadora();
			
		int soma1, soma2, subtrai1, subtrai2, multiplica1, multiplica2, divide1, divide2;
		
		try (Scanner sc = new Scanner(System.in)){
		System.out.println("Ola, por favor digite um valor inteiro para realizar a soma: ");
		soma1 = sc.nextInt();
		System.out.println("Por favor digite mais um valor inteiro para realizar a soma: ");
		soma2 = sc.nextInt();
		System.out.println("Por favor digite um valor inteiro para realizar a subtracao: ");
		subtrai1 = sc.nextInt();
		System.out.println("Por favor digite mais um valor inteiro para realizar a subtracao: ");
		subtrai2 = sc.nextInt();
		System.out.println("Por favor digite um valor inteiro para realizar a multiplicacao: ");
		multiplica1 = sc.nextInt();
		System.out.println("Por favor digite mais um valor inteiro para realizar a multiplicacao: ");
		multiplica2 = sc.nextInt();
		System.out.println("Por favor digite um valor inteiro para realizar a divisao: ");
		divide1 = sc.nextInt();
		System.out.println("Por favor digite mais um valor inteiro para realizar a divisao: ");
		divide2 = sc.nextInt();
		}
		
		int somar = calc.somar(soma1, soma2);
		int subtrair = calc.subtrair(subtrai1, subtrai2);
		int multiplicar = calc.multiplicar(multiplica1, multiplica2);
		int dividir = calc.dividir(divide1, divide2);
		
		System.out.println(soma1 + " + " + soma2 + " = " + somar);
		System.out.println(subtrai1 + " - " + subtrai2 + " = " + subtrair);
		System.out.println(multiplica1 + " * " + multiplica2 + " = " + multiplicar);
		System.out.println(divide1 + " / " + divide2 + " = " + dividir);
	}
}
