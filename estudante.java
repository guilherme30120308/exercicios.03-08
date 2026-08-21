import java.util.ArrayList;

public class estudante{
    private ArrayList<double> notas;
    private string nome;

    public estudante (string nome){
        this.nome = nome;
        this.notas = new ArrayList<double>();
    }
    public string getNome(){
    return nome;
    }
    public void setNome(string nome){
        this.nome=nome;
    }
    public ArrayList<double> getNotas(){
        return notas;
    }
    public void inserenotas(double nota){
        if(notas.size()<=5){
            notas.add(nota);
        }
        else{
            system.out.println("o aluno já possui 5 notas");
        }
    }
    public double calculaMedia(){
        double soma = 0.0;
        double media = 0.0;
        for (int i = 0; i < notas.size(); i++) {
            soma = soma + notas.get(i);
        }
        media = soma/notas.size();   
        return media;
    }
    public double menorNota(){
        double menor = notas.get(0);
        for (int i = 0; i < notas.size(); i++) {
            if (menor > notas.get(i)){
                menor = notas.get(i);
            }
        }
        return menor;
    }
}