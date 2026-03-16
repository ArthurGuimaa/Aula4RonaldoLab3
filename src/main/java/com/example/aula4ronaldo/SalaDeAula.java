package com.example.aula4ronaldo;

public class SalaDeAula {

        private String nomeTurma;
        private int[][] notasAlunos;

        public SalaDeAula() {
            this.nomeTurma = "Turma Desconhecida"; // [cite: 7]
            this.notasAlunos = new int[5][3]; // 5 alunos e 3 notas [cite: 7]
        }

        public SalaDeAula(String nomeTurma, int[][] notasAlunos) {
            this.nomeTurma = nomeTurma; // [cite: 8]
            this.notasAlunos = notasAlunos; // [cite: 8]
        }

        public void imprimirInformacoes() {
            System.out.println("Turma: " + nomeTurma); // [cite: 9]
            for (int i = 0; i < notasAlunos.length; i++) {
                System.out.print("Aluno " + (i + 1) + ": ");
                for (int j = 0; j < notasAlunos[i].length; j++) {
                    System.out.print(notasAlunos[i][j] + " ");
                }
                System.out.println();
            }
        }

        public boolean verificarNotasAcima(int valorMinimo) {
            for (int[] aluno : notasAlunos) {
                for (int nota : aluno) {
                    if (nota < valorMinimo) return false; //
                }
            }
            return true; //
        }
    }





