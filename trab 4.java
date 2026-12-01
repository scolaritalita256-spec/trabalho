/*
 * Este algoritmo cadastra alunos de forma repetida. Para cada aluno lê o nome,
 * a disciplina e as quatro notas, calcula a média aritmética e exibe um resumo
 * com nome, disciplina e média. Se a média for maior que 6 o aluno é aprovado;
 * caso contrário, é reprovado. Ao final de cada cadastro pergunta se o usuário
 * deseja cadastrar outro aluno e só encerra quando a resposta for "N".
 */
public class Exercicio4 {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
 
      String nomeAluno, respostaUsuario, disciplina;
      double nota1, nota2, nota3, nota4, media;
      
	  do {
         System.out.print("Informe o nome do aluno: ");
         nomeAluno = sc.nextLine();
 
         System.out.print("Informe a disciplina: ");
         disciplina = sc.nextLine();
  
         System.out.print("Informe as 4 notas do aluno: ");
         nota1 = sc.nextDouble();
         nota2 = sc.nextDouble();
         nota3 = sc.nextDouble();
         nota4 = sc.nextDouble();
         sc.nextLine(); // limpa o Enter do buffer
         
		 media = (nota1 + nota2 + nota3 + nota4) / 4;
         
		 System.out.println("\n=========== RESUMO DAS OPERAÇÕES ===========");
         System.out.println("Aluno: " + nomeAluno);
         System.out.println("Disciplina: " + disciplina);
         System.out.println("Média: " + media);
         
		 if (media > 6) {
             System.out.println("Aluno aprovado");
         } else {
             System.out.println("\nAluno reprovado!");
         }
         System.out.print("Deseja cadastrar outro aluno? (S/N): ");
         respostaUsuario = sc.nextLine();
      
	  } while (!respostaUsuario.equalsIgnoreCase("N"));
     
	  System.out.println("Programa encerrado com sucesso!");
      sc.close();
   }
}