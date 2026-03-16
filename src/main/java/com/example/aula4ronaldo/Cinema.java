package com.example.aula4ronaldo;

public class Cinema {
    private String nomeCinema;
    private boolean[][] assentos;

    public Cinema() {
        this.nomeCinema = "Cinema Desconhecido"; // [cite: 25]
        this.assentos = new boolean[5][5]; // [cite: 25]
    }

    public Cinema(String nomeCinema, boolean[][] assentos) {
        this.nomeCinema = nomeCinema; // [cite: 26]
        this.assentos = assentos; // [cite: 26]
    }

    public void imprimirAssentos() {
        System.out.println("Cinema: " + nomeCinema); // [cite: 27]
        for (boolean[] fileira : assentos) {
            for (boolean ocupado : fileira) {
                System.out.print((ocupado ? "[X]" : "[O]") + " "); // [cite: 27]
            }
            System.out.println();
        }
    }

    public boolean verificarLotacaoFileira(int numFileira, int limiteOcupacao) {
        int contaOcupados = 0;
        for (boolean assento : assentos[numFileira]) {
            if (assento) contaOcupados++;
        }
        return contaOcupados > limiteOcupacao; //
    }
}

