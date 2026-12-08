package com_aspecto;

import sem_aspecto.ContaOO;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== VERSAO OO PURA (Sem Aspectos) ===");
        ContaOO aliceOO = new ContaOO("Alice", 2000.0);
        ContaOO bobOO = new ContaOO("Bob", 500.0);
        aliceOO.transferir(bobOO, 300.0);
        System.out.println();

        Conta alice = new Conta("Alice", 2000.0);
        Conta bob = new Conta("Bob", 500.0);

        System.out.println("=== CENARIO 1: Transferencia Valida (R$ 300) ===");
        alice.transferir(bob, 300.0);
        System.out.printf("Saldos finais -> Alice: R$ %.2f | Bob: R$ %.2f%n%n",
            alice.getSaldo(), bob.getSaldo());

        System.out.println("=== CENARIO 2: Bloqueio pelo Aspecto de Seguranca (R$ 1500) ===");
        try {
            alice.transferir(bob, 1500.0);
        } catch (SecurityException e) {
            System.out.println("[MAIN] Excecao capturada na aplicacao: " + e.getMessage() + "\n");
        }

        System.out.println("=== CENARIO 3: Erro de Regra de Negocio (Saque sem saldo) ===");
        try {
            bob.sacar(5000.0);
        } catch (IllegalStateException e) {
            System.out.println("[MAIN] Excecao capturada na aplicacao: " + e.getMessage());
        }
    }
}
