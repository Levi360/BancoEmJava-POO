package br.com.projetobancojava;

public class Auxiliares {
    private int num;
    public Auxiliares() {
        this.num = 2;
    }

    public void definirEspaco(){
        for (int i = 1; i <this.num; i++) {
            System.out.println();
        }
    }
}
