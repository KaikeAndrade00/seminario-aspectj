package sem_aspecto;

public class ContaOO {
    private String titular;
    private double saldo;

    public ContaOO(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    // Exemplo de Code Tangling: regra de negocio misturada com 3 interesses transversais
    public void transferir(ContaOO destino, double valor) {
        long inicio = System.nanoTime(); // [Performance]

        try {
            // [Seguranca]
            System.out.println("[SEGURANCA] Verificando limite para transferencia de R$ " + valor);
            if (valor > 1000.0) {
                throw new SecurityException("Transferencia bloqueada: excede o limite de R$ 1000.0");
            }

            // === UNICA REGRA DE NEGOCIO REAL ===
            if (valor > this.saldo) {
                throw new IllegalStateException("Saldo insuficiente.");
            }
            this.saldo -= valor;
            destino.saldo += valor;
            // ===================================

            // [Auditoria - Sucesso]
            System.out.println("[AUDITORIA] Transferencia realizada com sucesso.");
        } catch (Exception e) {
            // [Auditoria - Falha]
            System.out.println("[AUDITORIA] Falha na transferencia: " + e.getMessage());
            throw e;
        } finally {
            // [Performance]
            double tempoMs = (System.nanoTime() - inicio) / 1_000_000.0;
            System.out.printf("[PERFORMANCE] transferir executado em %.3f ms%n", tempoMs);
        }
    }

    public String getTitular() { return titular; }
    public double getSaldo() { return saldo; }
}
