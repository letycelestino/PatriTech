<div align="center">

# 🖥️ PatriTech

### Sistema de controle de patrimônio e empréstimo de equipamentos

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Persistência](https://img.shields.io/badge/Dados-Arquivos%20.txt-10B981?style=for-the-badge)

🎓 **Trabalho de fechamento do 1º semestre · Disciplina de Algoritmos**

[📑 Ver slides explicativos](SLIDES%20-%20PatriTech.pdf)

</div>

---

## 📌 Sobre o projeto

O **PatriTech** é um sistema de linha de comando, desenvolvido em **Java**, para controlar os equipamentos de tecnologia (computadores, celulares etc.) de uma empresa.

Com ele é possível cadastrar equipamentos e funcionários, registrar quem retirou e devolveu cada item, controlar manutenções e baixas, e consultar o status atual de todo o inventário. Os dados ficam salvos em arquivos de texto, então nada se perde ao fechar o programa.

### 🎯 Para que serve?

Empresas costumam perder o controle de quem está com qual equipamento. O PatriTech resolve isso com um histórico completo de movimentações e um status sempre atualizado de cada ativo.

---

## ✨ Funcionalidades

| Opção | Funcionalidade | O que faz |
|:-----:|----------------|-----------|
| **1** | Cadastro de equipamento | Registra patrimônio, categoria, marca, modelo e número de série. Impede patrimônio duplicado. |
| **2** | Cadastro de funcionário | Registra nome, CPF, setor, cargo e status (Ativo/Inativo). Impede CPF duplicado. |
| **3** | Consultar equipamentos | Lista todos os equipamentos com o status atual de cada um. |
| **4** | Registrar entrega | Empresta um equipamento a um funcionário **ativo**, com campo de observação. |
| **5** | Registrar devolução | Devolve o equipamento ao estoque, registrando as condições de retorno. |
| **6** | Manutenção | Envia/retira da manutenção (bloqueio temporário) ou dá baixa definitiva (perda, dano ou descarte). |
| **7** | Registro geral | Painel consolidado com equipamentos, funcionários, movimentações e manutenções. |
| **0** | Sair | Encerra o programa. |

### 🔄 Status dos equipamentos

O status é calculado automaticamente a partir da última movimentação do item:

| Status | Significado |
|--------|-------------|
| `DISPONIVEL` | Pronto para ser emprestado |
| `EM_USO` | Emprestado a um funcionário |
| `EM_MANUTENCAO` | Bloqueado para empréstimos durante reparos |
| `BAIXADO` | Inativo permanentemente (não pode mais ser movimentado) |

---

## 🚀 Como executar

**Requisitos:** Java JDK 8 ou superior e Windows.

**1. Baixe o projeto:** clique no botão verde **Code** desta página, depois em **Download ZIP**, e extraia a pasta.

**2. Abra o terminal na pasta:** dentro da pasta extraída, clique na barra de endereço do Explorador de Arquivos, digite `cmd` e aperte **Enter**.

**3. Compile o código:**

```
javac PatriTech.java
```

**4. Execute o programa:**

```
java PatriTech
```

O menu principal aparece na tela e a pasta `dados/` é criada automaticamente para guardar os cadastros.

> 💡 Quem preferir pode abrir o arquivo `PatriTech.java` no IntelliJ, Eclipse ou VS Code e clicar em **Run**.

---
## 📖 Guia de uso

Ao iniciar, o menu principal é exibido:

```
==================================================
||             CONTROLE DE PATRIMÔNIO           ||
==================================================
[1] - Cadastro de equipamento
[2] - Cadastro de funcionário
[3] - Consultar equipamentos
[4] - Registrar entrega de equipamento
[5] - Registrar devolução de equipamento
[6] - Manutenção
[7] - Registro geral
[0] - Sair
==================================================
```

Digite o número da opção desejada e siga as instruções na tela.

### Fluxo recomendado

1. **Cadastre os equipamentos** (opção 1). Digite `FIM` quando terminar.
2. **Cadastre os funcionários** (opção 2). Só funcionários com status **Ativo** podem retirar equipamentos.
3. **Consulte o inventário** (opção 3) para ver os IDs e o status de cada item.
4. **Registre a entrega** (opção 4) informando o ID do equipamento, o ID do funcionário e, se quiser, uma observação.
5. **Registre a devolução** (opção 5) quando o item voltar ao estoque.
6. Use a **manutenção** (opção 6) quando um item precisar de reparo ou for descartado.
7. Acompanhe os totais na opção **7 – Registro geral**.

### Exemplos de cadastro

**Equipamento**

| Campo | Exemplo |
|-------|---------|
| Patrimônio | `PC 001` |
| Categoria | `Computador` |
| Marca | `Acer` |
| Modelo | `Nitro V15` |
| Nº de série | `9845120394` |

**Funcionário**

| Campo | Exemplo |
|-------|---------|
| Nome | `Mariana Silva` |
| CPF | `12345678901` |
| Setor | `Tecnologia da Informação` |
| Cargo | `Analista de Suporte` |
| Status | `Ativo` |

### Regras de negócio

- ✅ Patrimônio e CPF não podem ser cadastrados em duplicidade.
- ✅ Equipamento só é entregue a funcionário com status **Ativo**.
- ✅ Equipamento em uso precisa ser devolvido antes de ir para manutenção ou ser baixado.
- ✅ Equipamento **baixado** não pode mais ser movimentado.
- ✅ Todas as entregas, devoluções e manutenções ficam registradas em histórico.

---

## 📑 Slides explicativos

Os slides com o passo a passo visual de cada opção do menu estão em:

👉 [`SLIDES - PatriTech.pdf`](SLIDES%20-%20PatriTech.pdf)

---

## 🗂️ Estrutura do projeto

```
PatriTech/
├── PatriTech.java            # Código-fonte do sistema
├── README.md                 # Este arquivo
├── SLIDES - PatriTech.pdf    # Slides explicativos
└── dados/                    # Criada automaticamente ao executar
    ├── equipamentos.txt
    ├── funcionarios.txt
    ├── movimentacoes.txt
    └── manutencao.txt
```

## 👥 Integrantes

- Letícia Celestino De Lima Gomes 
- André Ribeiro Oliveira
- Carlos Henrique Tavares Souza

---

<div align="center">

Java · Projeto acadêmico · Algoritmos

</div>
