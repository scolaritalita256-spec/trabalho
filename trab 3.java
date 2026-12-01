/*
 * Este algoritmo registra vendas de produtos. A cada repetição lê o nome do
 * produto, a quantidade em estoque e a quantidade vendida. Se o estoque for
 * suficiente e a quantidade vendida for maior que zero, calcula e mostra o
 * resumo da operação com a quantidade restante; caso contrário, avisa que o
 * estoque é insuficiente ou a quantidade é inválida. Depois pergunta se o
 * usuário deseja registrar outra venda, e só encerra quando a resposta for "N".
 */
public class Exercicio3 {
   public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
 
     String nomeProduto, respostaUsuario;
     int quantEstoque, quantVendidos, quantRestante;

     do {
        System.out.print("Informe o nome do produto: ");
        nomeProduto = sc.nextLine();
 
        System.out.print("Informe a quantidade em estoque: ");
        quantEstoque = sc.nextInt();
 
        System.out.print("Informe a quantidade de produtos vendidos: ");
        quantVendidos = sc.nextInt();
        sc.nextLine(); // limpa o Enter do buffer
 
        if (quantEstoque >= quantVendidos && quantVendidos > 0) {
            quantRestante = quantEstoque - quantVendidos;
            System.out.println("\n=========== RESUMO DAS OPERAÇÕES ===========");
            System.out.println("Produto: " + nomeProduto);
            System.out.println("Quantidade restante em estoque: " + quantRestante);
       } else {
           System.out.println("\nEstoque insuficiente ou quantidade inválida!");
       }
 
       System.out.print("Deseja registrar outra venda? (S/N): ");
       respostaUsuario = sc.nextLine();
 
    } while (!respostaUsuario.equalsIgnoreCase("N"));
 
    System.out.println("Programa encerrado com sucesso!");
    sc.close();
  }
}