public class Exercicio1 {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
 
       double nota1, nota2, nota3, nota4, media;
       int contador, quantAlunos;
       String nomeAluno, disciplina;
 
       System.out.print("Informe a quantidade de alunos: ");
       quantAlunos = sc.nextInt();
       sc.nextLine(); // limpa o Enter do buffer

       contador = 0;
       contador = contador + 1;
 
       while (contador < quantAlunos) {
           System.out.print("Digite o nome do aluno: ");
           nomeAluno = sc.nextLine();
          
		  System.out.print("Informe uma disciplina: ");
          disciplina = sc.nextLine();
 
          System.out.print("Digite as notas do aluno: ");
          nota1 = sc.nextDouble();
          nota2 = sc.nextDouble();
          nota3 = sc.nextDouble();
          nota4 = sc.nextDouble();
          sc.nextLine(); // limpa o Enter do buffer
         
		 media = (nota1 + nota2 + nota3 + nota4) / 4;
         
		 System.out.println("Nome do aluno: " + nomeAluno);
         System.out.println("Disciplina: " + disciplina);
         System.out.println("Média: " + media);

         if (media >= 6) {
             System.out.println("Aluno aprovado");
         } else {
             System.out.println("Aluno reprovado");
         }
        
		contador++; // incremento necessário para o laço terminar
     }
     sc.close();
  }
}