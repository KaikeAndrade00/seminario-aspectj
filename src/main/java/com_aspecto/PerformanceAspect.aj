package com_aspecto;

public aspect PerformanceAspect {

    pointcut execucaoTransferencia():
        execution(public void com_aspecto.Conta.transferir(Conta, double));

    Object around(): execucaoTransferencia() {
        long inicio = System.nanoTime();
        try {
            return proceed(); // Executa o metodo original
        } finally {
            long fim = System.nanoTime();
            double tempoMs = (fim - inicio) / 1_000_000.0;
            System.out.printf("[PERFORMANCE] %s executado em %.3f ms%n",
                thisJoinPoint.getSignature().toShortString(), tempoMs);
        }
    }
}
