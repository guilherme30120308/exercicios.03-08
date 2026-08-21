
public class Teste{
    public static void main(String[] args) {

        // Aqui você pode criar e testar os estudantes
        estudante aluno1 = new estudante("Artur");
        estudante aluno2 = new estudante("Charlie");
        estudante aluno3 = new estudante("Nicolas");
        estudante aluno4 = new estudante("Guilherme");
        estudante aluno5 = new estudante("Arthur de Oliveira Vaz");

        aluno1.insereNotas(8.8);
        aluno1.insereNotas(8.8);
        aluno1.insereNotas(8.8);
        aluno1.insereNotas(8.8);
        aluno1.insereNotas(8.8);
        aluno1.insereNotas(8.8);

        aluno2.insereNotas(8.8);
        aluno2.insereNotas(8.8);
        aluno2.insereNotas(8.8);
        aluno2.insereNotas(8.8);
        aluno2.insereNotas(8.8);

        aluno3.insereNotas(5.0);
        aluno3.insereNotas(5.0);
        aluno3.insereNotas(5.0);
        aluno3.insereNotas(5.0);
        aluno3.insereNotas(5.0);

        aluno4.insereNotas(5.0);
        aluno4.insereNotas(5.0);
        aluno4.insereNotas(5.0);
        aluno4.insereNotas(5.0);
        aluno4.insereNotas(5.0);

        aluno5.insereNotas(5.0);
        aluno5.insereNotas(5.0);
        aluno5.insereNotas(5.0);
        aluno5.insereNotas(5.0);
        aluno5.insereNotas(5.0);

        System.out.println(aluno1.getNotas());
        System.out.println(aluno1.calculaMedia());
        System.out.println(aluno2.getNotas());
        System.out.println(aluno2.calculaMedia());
        System.out.println(aluno3.getNotas());
        System.out.println(aluno3.calculaMedia());
}
}