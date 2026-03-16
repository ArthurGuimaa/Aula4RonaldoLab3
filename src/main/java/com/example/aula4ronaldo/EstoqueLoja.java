package com.example.aula4ronaldo;

public class EstoqueLoja {

        private String nomeProduto;
        private int[][] quantidadesPorLote;

        public EstoqueLoja() {
            this.nomeProduto = "Produto Desconhecido"; // [cite: 16]
            this.quantidadesPorLote = new int[4][2]; // [cite: 16]
        }

        public EstoqueLoja(String nomeProduto, int[][] quantidadesPorLote) {
            this.nomeProduto = nomeProduto; // [cite: 17]
            this.quantidadesPorLote = quantidadesPorLote; // [cite: 17]
        }

        public void imprimirEstoque() {
            System.out.println("Produto: " + nomeProduto); // [cite: 18]
            for (int i = 0; i < quantidadesPorLote.length; i++) {
                System.out.println("Lote " + (i + 1) + " | Disp: " +
                        quantidadesPorLote[i][0] + " | Vend: " + quantidadesPorLote[i][1]); // [cite: 18]
            }
        }

        public boolean verificarLoteCritico(int limiteVenda) {
            for (int i = 0; i < quantidadesPorLote.length; i++) {
                if (quantidadesPorLote[i][1] > limiteVenda) return true; //
            }
            return false; //
        }
    }
