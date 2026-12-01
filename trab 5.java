/*
 * Este algoritmo controla o estoque de um produto. Lê o nome do produto, a
 * quantidade em estoque e o número de vendas que o usuário deseja registrar.
 * Usando um laço "para", solicita a quantidade de cada venda. Se a quantidade
 * for maior que zero e houver estoque suficiente, subtrai a quantidade vendida
 * do estoque e mostra o estoque restante. Caso contrário, informa que não é
 * possível realizar a venda, a falta de estoque e o estoque disponível.
 * Ao final exibe uma mensagem de conclusão do registro.
 */
public class Exercicio5 {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      
	  String nomeProduto;
      int quantEstoque, quantVendas, quantVendida, varControle;
      
	  System.out.print("Digite o nome do produto: ");
      nomeProduto = sc.nextLine();
 
      System.out.print("Digite a quantidade em estoque: ");
      quantEstoque = sc.nextInt();

      System.out.print("Quantas vendas quer registrar?: ");
      quantVendas = sc.nextInt();
 
      for (varControle = 1; varControle <= quantVendas; varControle++) {
           System.out.println("\n========== VENDA " + varControle + " ==========");

           System.out.print("Digite a quantidade que deseja vender: ");
           quantVendida = sc.nextInt();
 
           if (quantVendida > 0 && quantEstoque >= quantVendida) {
               quantEstoque = quantEstoque - quantVendida;
               System.out.println("Produto vendido: " + nomeProduto);
               System.out.println("Estoque restante: " + quantEstoque);
           } else {
               System.out.println("Não é possível realizar a venda!");
               System.out.println("Falta de estoque!");
               System.out.println("Estoque disponível: " + quantEstoque);
           }
     }
     System.out.println("Registro de vendas finalizado com sucesso!");
     sc.close();
  }
}