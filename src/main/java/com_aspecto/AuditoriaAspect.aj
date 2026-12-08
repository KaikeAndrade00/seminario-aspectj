package com_aspecto;

public aspect AuditoriaAspect {

    // Seleciona todas as operacoes criticas da classe Conta (ignorando getters)
    pointcut operacaoCritica():
        execution(public void com_aspecto.Conta.depositar(double)) ||
        execution(public void com_aspecto.Conta.sacar(double)) ||
        execution(public void com_aspecto.Conta.transferir(Conta, double));

    after() returning: operacaoCritica() {
        System.out.println("[AUDITORIA] Sucesso em: "
            + thisJoinPoint.getSignature().toShortString());
    }

    after() throwing(Exception e): operacaoCritica() {
        System.out.println("[AUDITORIA] Falha em: "
            + thisJoinPoint.getSignature().toShortString()
            + " | Motivo: " + e.getMessage());
    }
}
