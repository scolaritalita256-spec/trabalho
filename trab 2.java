/*
 * Este algoritmo lê a quantidade de setores e, para cada setor, solicita o nome,
 * a quantidade de pessoas e o consumo de água em litros. Calcula o consumo
 * médio por pessoa (consumo / quantidade de pessoas), exibe os dados do setor
 * e informa se o consumo é adequado (média < 50 litros) ou se há consumo
 * elevado (média >= 50 litros).
 */
public class Exercicio2 {
  public static void main(String[] args) {
   Scanner sc = new Scanner(System.in);
 
   double quantPessoas, consumo, media;
   int contador, quantSetores;
   String nomeSetor;
    
   System.out.print("Informe o número de setores: ");
   quantSetores = sc.nextInt();
   sc.nextLine(); // limpa o Enter do buffer
 
   contador = 0;
 
   while (contador < quantSetores) {
     System.out.print("Digite o nome do setor: ");
     nomeSetor = sc.nextLine();
     
	 System.out.print("Informe a quantidade de pessoas: ");
     quantPessoas = sc.nextDouble();
 
     System.out.print("Informe o consumo de água em litros: ");
     consumo = sc.nextDouble();
     sc.nextLine(); // limpa o Enter do buffer
 
     media = consumo / quantPessoas;
 
     System.out.println("Nome do setor: " + nomeSetor);
     System.out.println("Quantidade de pessoas: " + quantPessoas);
     System.out.println("Consumo: " + consumo + " Litros");
     System.out.println("Consumo médio por pessoa: " + media + " Litros");
 
     if (media >= 50) {
         System.out.println("Consumo adequado");
     } else {
         System.out.println("Atenção: consumo elevado");
     }
     contador++; // incremento necessário para o laço terminar
  }
  sc.close();
 }
}