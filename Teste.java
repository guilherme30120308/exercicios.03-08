public class Teste{
public static estudante[] aprovados(estudante[] estudantes){    
    int quant=0;
    int i = 0;
     for (estudante estudante : estudantes) {
            if (estudante.calculaMedia() >= 6) {
                quant++;
            }
    }       
        estudante[] aprovados = new estudante[quant];

        for (estudante estudante : estudantes) {
            if (estudante.calculaMedia() >= 6) {
                quant++;
            }
            if (estudante.calculaMedia() >= 6) {
                aprovados[i] = estudante;
                i++;
            }
        }
    if(quant == 0){
        return null;
    }
    else{

        return aprovados;
    } 
    }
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
        estudante[] estudantes = {aluno1, aluno2, aluno3, aluno4, aluno5};
        estudante[] resultado = aprovados(estudantes);
       if(resultado==null){
        System.out.println("nenhum estudante aprovado");
       }
       else{
        System.out.println("estudantes aprovados: ");
        for (estudante Resultado : resultado) {
            System.out.println(Resultado.getNome());
        }
       } 
}
}