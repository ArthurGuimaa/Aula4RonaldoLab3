package com.example.aula4ronaldo;

public class MatrizNumerica {

        private String nomeMatriz;
        private int[][] matrizNumeros;

        public MatrizNumerica() {
            this.nomeMatriz = "Matriz Desconhecida"; // [cite: 34]
            this.matrizNumeros = new int[3][3]; // [cite: 34]
        }

        public MatrizNumerica(String nomeMatriz, int[][] matrizNumeros) {
            this.nomeMatriz = nomeMatriz; // [cite: 35]
            this.matrizNumeros = matrizNumeros; // [cite: 35]
        }

        public void imprimirMatriz() {
            System.out.println("Matriz: " + nomeMatriz); // [cite: 36]
            for (int[] linha : matrizNumeros) {
                for (int val : linha) System.out.print(val + " "); // [cite: 36]
                System.out.println();
            }
        }

        public boolean verificarDiagonal(int valorMinimo) {
            for (int i = 0; i < matrizNumeros.length; i++) {
                if (matrizNumeros[i][i] <= valorMinimo) return false; //
            }
            return true; //
        }
    }

