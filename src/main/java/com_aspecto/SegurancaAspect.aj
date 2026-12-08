package com_aspecto;

public aspect SegurancaAspect {
    private static final double LIMITE_TRANSFERENCIA = 1000.0;

    // Captura a execucao de transferir(Conta, double) extraindo o segundo parametro
    pointcut transferencia(double valor):
        execution(public void com_aspecto.Conta.transferir(Conta, double)) && args(*, valor);

    before(double valor): transferencia(valor) {
        System.out.println("[SEGURANCA] Verificando limite para transferencia de R$ " + valor);
        if (valor > LIMITE_TRANSFERENCIA) {
            throw new SecurityException(
                "Transferencia bloqueada: excede o limite de R$ " + LIMITE_TRANSFERENCIA
            );
        }
    }
}
