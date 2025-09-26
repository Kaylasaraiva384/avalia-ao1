import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {
	    Scanner input = new Scanner(System.in);
		
		//entrada
		System.out.print("Digite a 1ª nota:  ");
		Double n1 = input.nextDouble();
		
		System.out.print("Digite a 2ª nota:  ");
		Double n2 = input.nextDouble();
		
		System.out.print("Digite a 3ª nota:  ");
		Double n3 = input.nextDouble();
		
		System.out.print("Digite a 4ª nota:  ");
		Double n4 = input.nextDouble();
		
		System.out.print("Digite a 5ª nota:  ");
		Double n5 = input.nextDouble();
		
		System.out.print("Digite a 6ª nota:  ");
		Double n6 = input.nextDouble();
		
		System.out.print("Digite a 7ª nota:  ");
		Double n7 = input.nextDouble();
		
		System.out.print("Digite a 8ª nota:  ");
		Double n8 = input.nextDouble();
		
		//processamento 1ª semestre
        Double media1 = n1 + n2;
        Double media2 = n3 + n4;
        Double result = (media1 + media2) / 2 ;
        Double div = result / 2;
        
        //processamento 1ª semestre
        Double media3 = n5 + n6;
        Double media4 = n7 + n8;
        Double result1 = (media1 + media2) / 2 ;
        Double div1 = result / 2;
        
        //media final
        double mfinal = (div + div1) / 2;
        
        //saida 1 semestre
    System.out.println("---------------------------------");
    System.out.printf("A media do 1ª Bimestre é: %.1f \n", media1 / 2 );
    System.out.printf("A media do 2ª Bimestre é: %.1f \n", media1 / 2 );
    System.out.printf("A media do 1ª semestre é: %.1f \n",div);
    
       //saida 2 semestre
    System.out.println("---------------------------------");
    System.out.printf("A media do 3ª Bimestre é: %.1f \n", media1 / 2 );
    System.out.printf("A media do 4ª Bimestre é: %.1f \n", media1 / 2 );
    System.out.printf("A media do 2ª semestre é: %.1f \n",div);
    
    //media final
    System.out.println("---------------------------");
    System.out.printf("media final é: %.1f , mfinal");
	}
}