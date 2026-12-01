/*
 * Este algoritmo controla os empréstimos de um livro. Lê o nome do livro, a
 * quantidade de exemplares a registrar e o número de empréstimos que o usuário
 * deseja realizar. Usando um laço "para", solicita a quantidade de exemplares
 * de cada empréstimo. Se a quantidade for maior que zero e houver exemplares
 * suficientes, subtrai do total e mostra os exemplares restantes. Caso
 * contrário, informa que não é possível realizar o empréstimo por falta de
 * exemplares e mostra a quantidade disponível. Ao final exibe o total de
 * exemplares restantes.
 */
public class Exercicio6 {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
 
         String nomeLivro;
         int quantExemplares, quantEmprestimos, quantSolicitada, varCn;
 
         System.out.print("Digite o nome do livro: ");
         nomeLivro = sc.nextLine();
 
         System.out.print("Digite a quantidade de exemplares a registrar: ");
         quantExemplares = sc.nextInt();

         System.out.print("Quantos empréstimos quer registrar?: ");
         quantEmprestimos = sc.nextInt();
 
         for (varCn = 1; varCn <= quantEmprestimos; varCn++) {
             System.out.println("\n========== Empréstimo " + varCn + " ==========");
 
             System.out.print("Quantos exemplares você quer?: ");
             quantSolicitada = sc.nextInt();
 
           if (quantSolicitada > 0 && quantExemplares >= quantSolicitada) {
             quantExemplares = quantExemplares - quantSolicitada;
             System.out.println("Livro emprestado: " + nomeLivro);
             System.out.println("Quantidade de exemplares restantes: " + quantExemplares);
           } else {
             System.out.println("Não é possível realizar o empréstimo!");
             System.out.println("Falta de exemplares!");
             System.out.println("Exemplares disponíveis: " + quantExemplares);
           }
    }
    System.out.println("Registro de empréstimos finalizado com sucesso!");
    System.out.println("Total de exemplares restantes: " + quantExemplares);
    sc.close();
  }
}