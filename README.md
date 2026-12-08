# Seminário LPP — Programação Orientada a Aspectos com AspectJ

Projeto executável de demonstração (Bloco 1) para comparar **Java OO puro** (*code tangling* e *code scattering*) com **AspectJ (sintaxe clássica)** utilizando tecelagem em tempo de compilação (*compile-time weaving* via `ajc`).

## Estrutura do Projeto

```text
seminario-aspectj/
├── pom.xml
├── README.md
└── src/
    └── main/
        └── java/
            ├── sem_aspecto/
            │   └── ContaOO.java          # Versão "antes": regra de negócio misturada com segurança, auditoria e performance
            └── com_aspecto/
                ├── Conta.java            # Versão "depois": regra de negócio limpa (obliviousness)
                ├── SegurancaAspect.aj    # Pointcut com args() + before advice (limite de transferência)
                ├── AuditoriaAspect.aj    # Quantificação + after returning / after throwing + thisJoinPoint
                ├── PerformanceAspect.aj  # around advice com proceed() para medir tempo de execução
                └── Main.java             # Cenários executáveis de teste
```

## Pré-requisitos

- **Java JDK 11, 17 ou 21** (AspectJ `1.9.21` suporta até Java 21; o `pom.xml` está configurado para `<java.version>17</java.version>` e compila normalmente em JDK 17 ou 21).
- **Apache Maven 3.8+** (`mvn`).

> **Nota sobre o `pom.xml`:** Se desejar alterar a versão alvo do bytecode, ajuste `<java.version>17</java.version>` para `11` ou `21` no arquivo `pom.xml`.

## Passo a Passo: Compilação e Execução

1. Acesse a pasta raiz do projeto:

```bash
cd seminario-aspectj
```

2. Compile e execute o projeto usando o **Maven Wrapper** incluso no projeto (não exige `mvn` instalado no `PATH`):

No Windows (PowerShell / CMD):

```powershell
.\mvnw.cmd clean compile exec:java
```

No Linux / macOS:

```bash
./mvnw clean compile exec:java
```
ou
```bash
./mvnw exec:java -q -o
```

Se preferir rodar apenas a compilação para inspecionar a tecelagem (*weaving*) exibida por `<showWeaveInfo>true</showWeaveInfo>`:

```powershell
.\mvnw.cmd clean compile
```

*(Se você tiver o Maven instalado e configurado no `PATH`, `mvn clean compile exec:java` funciona da mesma forma.)*

## O que observar na saída

1. **Durante a compilação (`aspectj:compile`):**
   - Mensagens `Join point ... advised by ...` comprovando que o `ajc` inseriu os aspectos nos métodos de `com_aspecto.Conta` em tempo de compilação (*compile-time weaving*), sem que `Conta.java` importe ou referencie qualquer aspecto.
2. **Durante a execução (`exec:java`):**
   - **Cenário 1 (Transferência válida de R$ 300):** execução dos advices de segurança (`before`), auditoria de sucesso (`after returning` em `sacar`, `depositar` e `transferir`) e medição de tempo (`around`).
   - **Cenário 2 (Bloqueio por segurança de R$ 1500):** o `SegurancaAspect` intercepta a chamada antes da regra de negócio e lança `SecurityException`, enquanto o `PerformanceAspect` registra o tempo no bloco `finally`.
   - **Cenário 3 (Saque sem saldo):** a própria classe `Conta` lança `IllegalStateException` e o `AuditoriaAspect` captura a falha via `after() throwing(Exception e)`.
