# 📱 Coleção de Aplicativos Android - Fundamentos (Android Studio / Java)

Este repositório contém três projetos práticos desenvolvidos em **Java** para **Android Studio**, cobrindo conceitos fundamentais como manipulação de interfaces XML, tratamento de eventos de clique (`OnClickListener`), validação de formulários e lógica matemática aplicada.

---

## 📌 Projetos Incluídos

### 1. 👤 App 01: Boas-Vindas ao Usuário
Aplicação interativa para cadastro simples e recepção do usuário.
* **Funcionalidades:**
  * Entrada de nome (`textPersonName`) e idade (`number`).
  * Validação de campos obrigatórios com alertas nativos (`Toast`).
  * Exibição dinâmica de mensagem de boas-vindas customizada.

### 2. 🌡️ App 02: Conversor de Temperatura
Calculadora de conversão de temperatura de **Celsius para Fahrenheit**.
* **Funcionalidades:**
  * Suporte a números decimais e sinalizados (`numberSigned|numberDecimal`).
  * Aplicação da fórmula $F = C \times 1.8 + 32$.
  * Formatação dinâmica do resultado em `TextView` utilizando localidade do sistema (`Locale`).

### 3. ⚡ App 03: Calculadora da 1ª Lei de Ohm
Calculadora para análise de circuitos elétricos baseada na equação $V = R \times I$.
* **Funcionalidades:**
  * Preenchimento flexível de dois valores para cálculo automático do terceiro:
    * **Tensão ($V$) e Resistência ($R$)** $\rightarrow$ Calcula Corrente ($I = V / R$)
    * **Tensão ($V$) e Corrente ($I$)** $\rightarrow$ Calcula Resistência ($R = V / I$)
    * **Resistência ($R$) e Corrente ($I$)** $\rightarrow$ Calcula Tensão ($V = R \times I$)
  * Verificação estrita de entradas (garante exatamente 2 campos preenchidos).
  * Proteção contra divisão por zero e formatação de unidades elétricas ($V$, $\Omega$, $A$).

---

## 🛠️ Tecnologias Utilizadas

* **Linguagem:** Java
* **Interface (UI):** XML (`LinearLayout`, `EditText`, `TextView`, `Button`)
* **IDE Recomendada:** Android Studio (Ladybug / Jellyfish ou superior)
* **SDK Mínimo:** API 21+ (Android 5.0 Lollipop)

---

## 🚀 Como Executar os Projetos

1. Clone o repositório em sua máquina:
   ```bash
   git clone https://github.com/Victor-dev-Hugo/AppTelaUnica.git
   ```
2. Abra o **Android Studio**.
3. Selecione a opção **Open** e navegue até a pasta do projeto desejado.
4. Aguarde a sincronização do **Gradle**.
5. Execute no emulador ou dispositivo físico conectado via depuração USB.

---

## 📝 Licença

Este projeto foi desenvolvido para fins educacionais e de estudo. Livre para modificações e uso pessoal.
