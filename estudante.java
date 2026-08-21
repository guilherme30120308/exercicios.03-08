import java.util.ArrayList;

public class estudante{
    private ArrayList<Double> notas;
    private String nome;
    private ArrayList<Integer> peso;

    public estudante (String nome){
        this.nome = nome;
        this.notas = new ArrayList<Double>();
        this.peso = new ArrayList<Integer>();
    }
    public String getNome(){
    return nome;
    }
    public void setNome(String nome){
        this.nome=nome;
    }
    public ArrayList<Double> getNotas(){
        return notas;
    }
    public ArrayList<Integer> getPeso(){
        return peso;
    }
    public void insereNotas(Double nota){
        if(notas.size()<5){
            notas.add(nota);
        }
        else{
            System.out.println("o aluno já possui 5 notas");
        }
    }
    public void inserePeso(Integer pesos){
        if(peso.size()<5){
            peso.add(pesos);
        }
        else{
            System.out.println("já possui um peso para cada nota");
        }
    }
    public Double calculaMedia(){
        Double soma = 0.0;
        Double media;
        for (int i = 0; i < notas.size(); i++) {
            soma = soma + notas.get(i);
        }
        media = soma/notas.size();   
        return media;
    }
    public Double calculaMedia(Integer[] peso){
        Double soma = 0.0;
        Double media;
        for (int i = 0; i < notas.size(); i++) {
            soma = soma + notas.get(i)*peso[i];
        }
        media = soma/notas.size();   
        return media;
    }
    public Double menorNota(){
        Double menor = notas.get(0);
        for (int i = 0; i < notas.size(); i++) {
            if (menor > notas.get(i)){
                menor = notas.get(i);
            }
        }
        return menor;
    }
}