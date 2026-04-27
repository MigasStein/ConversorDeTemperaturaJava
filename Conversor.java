import java.util.Scanner;

public class Conversor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  Scanner teclado = new Scanner(System.in);
		  
	        System.out.println("=== Conversor de Temperatura ===");
	        System.out.println("1. Celsius -> Fahrenheit");
	        System.out.println("2. Celsius -> Kelvin");
	        System.out.println("3. Fahrenheit -> Celsius");
	        System.out.println("4. Fahrenheit -> Kelvin");
	        System.out.println("5. Kelvin -> Celsius");
	        System.out.println("6. Kelvin -> Fahrenheit");
	        System.out.print("Escolha uma opção: ");
	        int opcao = teclado.nextInt();
	 
	        System.out.print("Digite a temperatura: ");
	        double temperatura = teclado.nextDouble();
	 
	        switch (opcao) {
	            case 1: System.out.println("Resultado: " + ((temperatura * 9 / 5) + 32) + " °F"); 
	            break;
	            case 2: System.out.println("Resultado: " + (temperatura + 273.15) + " K");
	            break;
	            case 3: System.out.println("Resultado: " + ((temperatura - 32) * 5 / 9) + " °C"); 
	            break;
	            case 4: System.out.println("Resultado: " + ((temperatura - 32) * 5 / 9 + 273.15) + " K"); 
	            break;
	            case 5: System.out.println("Resultado: " + (temperatura - 273.15) + " °C"); 
	            break;
	            case 6: System.out.println("Resultado: " + ((temperatura - 273.15) * 9 / 5 + 32) + " °F"); 
	            break;
	            default: System.out.println("Opção inválida!");
	        }
	 
	        teclado.close();
		
	}

}
