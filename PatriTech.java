import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Formatter;
import java.util.Scanner;

public class PatriTech {
    public static void main(String[] args) {

        Scanner ent = new Scanner (System.in);
        int opcao;

        File pasta = new File("dados");
        if (!pasta.exists()) {
            pasta.mkdirs();
        }

        File arqEquip = new File ("dados/equipamentos.txt");
        File arqFunc = new File ("dados/funcionarios.txt");
        File arqMov = new File ("dados/movimentacoes.txt");
        File arqManut = new File ("dados/manutencao.txt");

        try {
            arqEquip.createNewFile();
            arqFunc.createNewFile();
            arqMov.createNewFile();
            arqManut.createNewFile();
        } catch (IOException e) {
            System.out.print("Erro ao criar os arquivos");
        }
        do {
            System.out.println("==================================================");
            System.out.println("||             CONTROLE DE PATRIMÔNIO           ||");
            System.out.println("==================================================");
            System.out.println("[1] - Cadastro de equipamento ");
            System.out.println("[2] - Cadastro de funcionário ");
            System.out.println("[3] - Consultar equipamentos ");
            System.out.println("[4] - Registrar entrega de equipamento ");
            System.out.println("[5] - Registrar devolução de equipamento ");
            System.out.println("[6] - Manutenção ");
            System.out.println("[7] - Registro geral");
            System.out.println("[0] - Sair ");
            System.out.println("==================================================");
            System.out.print("\nDigite uma opção : ");
            opcao = ent.nextInt();
            ent.nextLine();
            while (opcao > 7 || opcao < 0) {
                System.out.print("\n[ERRO] Digite uma opção existente no menu: ");
                opcao = ent.nextInt();
                ent.nextLine();
            }
            try {
                // Opção 1: chama o "cls" do Windows (precisa de throws Exception ou try/catch)
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } catch (Exception e) {
                System.out.println("Erro ao limpar a tela");
            }
            switch (opcao) {
                case 1: {

                    int ultimoId = 0;
                    try {
                        Scanner arq = new Scanner (arqEquip);
                        while (arq.hasNextLine()) {
                            Scanner separador = new Scanner (arq.nextLine());
                            separador.useDelimiter(" ; ");
                            if (separador.hasNextInt()) {
                                ultimoId = separador.nextInt();
                            }
                            separador.close();
                        }
                        arq.close();
                    } catch (IOException e) {
                        System.out.println("Erro ao ler o arquivo");
                    }

                    while (true) {
                        System.out.print("\nPatrimônio (FIM para parar): ");
                        String patrimonio = ent.nextLine();
                        if (patrimonio.equalsIgnoreCase("FIM")) {
                            break;
                        }

                        boolean patrimonioCadastrado = false;
                        try {
                            Scanner arqPatrimonio = new Scanner(arqEquip);
                            while (arqPatrimonio.hasNextLine()) {
                                Scanner separador = new Scanner(arqPatrimonio.nextLine());
                                separador.useDelimiter(" ; ");
                                if (separador.hasNextInt()) {
                                    separador.nextInt();
                                    if (separador.hasNext() && separador.next().trim().equals(patrimonio.trim())) {
                                        patrimonioCadastrado = true;
                                    }
                                }
                                separador.close();
                            }
                            arqPatrimonio.close();
                        } catch (IOException e) {
                            System.out.println("Erro ao verificar o patrimônio");
                        }

                        if (patrimonioCadastrado) {
                            System.out.println("Patrimônio já cadastrado!");
                            continue;
                        }

                        ultimoId++;
                        System.out.print("CATEGORIA: ");
                        String categoria = ent.nextLine();
                        System.out.print("MARCA: ");
                        String marca = ent.nextLine();
                        System.out.print("MODELO: ");
                        String modelo = ent.nextLine();
                        System.out.print("NÚMERO DE SÉRIE: ");
                        String numSerie = ent.nextLine();

                        try {
                            Formatter saida = new Formatter (new FileWriter (arqEquip, true));
                            saida.format("%d ; %s ; %s ; %s ; %s ; %s%n", ultimoId, patrimonio, categoria, marca, modelo, numSerie);
                            saida.close();
                        } catch (IOException e) {
                            System.out.println("Erro ao gravar");
                        }
                    }
                    break;
                }

                case 2: {
                    int ultimoId = 0;
                    try {
                        Scanner arq = new Scanner (arqFunc);
                        while (arq.hasNextLine()) {
                            Scanner separador = new Scanner (arq.nextLine());
                            separador.useDelimiter(" ; ");
                            if (separador.hasNextInt()) {
                                ultimoId = separador.nextInt();
                            }
                            separador.close();
                        }
                        arq.close();
                    } catch (IOException e) {
                        System.out.println("Erro ao ler o arquivo");
                    }
                    while (true) {
                        System.out.print("\nNome (FIM para sair): ");
                        String nome = ent.nextLine();
                        if (nome.equalsIgnoreCase("FIM")) {
                            break;
                        }
                        ultimoId++;
                        System.out.print("CPF: ");
                        String cpf = ent.nextLine();
                        boolean cpfCadastrado = false;
                        try {
                            Scanner arqCpf = new Scanner(arqFunc);
                            while (arqCpf.hasNextLine()) {
                                Scanner separador = new Scanner(arqCpf.nextLine());
                                separador.useDelimiter(" ; ");
                                if (separador.hasNextInt()) {
                                    separador.nextInt();
                                    if (separador.hasNext() && separador.next().trim().equals(cpf.trim())) {
                                        cpfCadastrado = true;
                                    }
                                }
                                separador.close();
                            }
                            arqCpf.close();
                        } catch (IOException e) {
                            System.out.println("Erro ao verificar o CPF");
                        }
                        if (cpfCadastrado) {
                            System.out.println("CPF já cadastrado!");
                            continue;
                        }
                        System.out.print("SETOR: ");
                        String setor = ent.nextLine();
                        System.out.print("CARGO: ");
                        String cargo = ent.nextLine();

                        String status = "";
                        while (status.equals("")) {
                            System.out.println("\n********* STATUS *********");
                            System.out.println("<1> - ATIVO ");
                            System.out.println("<2> - INATIVO ");
                            System.out.println("**************************");
                            System.out.println("\nDigite o status do funcionário: ");
                            int opcaoStatus = ent.nextInt();
                            ent.nextLine();

                            if (opcaoStatus == 1) {
                                status = "ATIVO";
                            } else if (opcaoStatus == 2) {
                                status = "INATIVO";
                            } else {
                                System.out.println("Opção inválida!");
                            }
                        }
                        try {
                            Formatter saida = new Formatter(new FileWriter(arqFunc, true));
                            saida.format("%d ; %s ; %s ; %s ; %s ; %s%n", ultimoId, nome, cpf, setor, cargo, status);
                            saida.close();
                        } catch (IOException e) {
                            System.out.println("\nErro ao gravar\n");
                        }
                    }
                    break;
                }

                case 3: {
                    int total = 0;
                    try {
                        Scanner arqE = new Scanner (arqEquip);
                        System.out.printf("\n%-5s %-15s %-15s %-13s %-17s %-15s %-14s%n","ID", "Patrimônio", "Categoria", "Marca", "Modelo", "Série", "Status");
                        while (arqE.hasNextLine()) {
                            Scanner separador = new Scanner (arqE.nextLine());
                            separador.useDelimiter(" ; ");

                            if (separador.hasNextInt()) {
                                int id = separador.nextInt();
                                String patrimonio = separador.next();
                                String categoria = separador.next();
                                String marca = separador.next();
                                String modelo = separador.next();
                                String numSerie = separador.next();

                                String statusAtual = "DISPONIVEL";
                                String ultimoTipo = "";
                                Scanner arqM = new Scanner (arqMov);
                                while (arqM.hasNextLine()) {
                                    Scanner sepMov = new Scanner (arqM.nextLine());
                                    sepMov.useDelimiter(" ; ");
                                    if (sepMov.hasNextInt()) {
                                        sepMov.nextInt();
                                        int idEq = sepMov.nextInt();
                                        sepMov.nextInt();
                                        String tipo = sepMov.next();

                                        if (idEq == id) {
                                            ultimoTipo = tipo;
                                        }
                                    }
                                    sepMov.close();
                                }
                                arqM.close();

                                if (ultimoTipo.equals("ENTREGA")) {
                                    statusAtual = "EM_USO";
                                } else if (ultimoTipo.equals("DEVOLUCAO")) {
                                    statusAtual = "DISPONIVEL";
                                } else if (ultimoTipo.equals("MANUTENCAO")) {
                                    statusAtual = "EM_MANUTENCAO";
                                } else if (ultimoTipo.equals("FIM_MANUTENCAO")) {
                                    statusAtual = "DISPONIVEL";
                                } else if (ultimoTipo.equals("BAIXA")) {
                                    statusAtual = "BAIXADO";
                                }

                                System.out.printf("%-5d %-15s %-15s %-13s %-17s %-15s %-14s%n", id, patrimonio, categoria, marca, modelo, numSerie, statusAtual);
                                total++;
                            }
                            separador.close();
                        }
                        arqE.close();
                    } catch (IOException e) {
                        System.out.println("Erro ao ler o arquivo");
                    }

                    if (total == 0) {
                        System.out.println("Nenhum equipamento cadastrado");
                    }
                    break;
                }
                case 4: {

                    System.out.print("ID do equipamento: ");
                    int idEquip = ent.nextInt();
                    ent.nextLine();
                    System.out.print("ID do funcionário: ");
                    int idFunc = ent.nextInt();
                    ent.nextLine();
                    System.out.print("Observação: ");
                    String obs = ent.nextLine();
                    if (obs.equals("")) {
                        obs = "-";
                    }

                    String statusEquip = "";
                    String statusFunc = "";
                    int ultimoIdMov = 0;

                    try {
                        Scanner arqE = new Scanner (arqEquip);
                        while (arqE.hasNextLine()) {
                            Scanner separador = new Scanner (arqE.nextLine());
                            separador.useDelimiter(" ; ");
                            if (separador.hasNextInt()) {
                                int id = separador.nextInt();
                                if (id == idEquip) {
                                    separador.next();
                                    separador.next();
                                    separador.next();
                                    separador.next();
                                    separador.next();
                                    statusEquip = "DISPONIVEL";
                                }
                            }
                            separador.close();
                        }
                        arqE.close();

                        Scanner arqF = new Scanner (arqFunc);
                        while (arqF.hasNextLine()) {
                            Scanner separador = new Scanner (arqF.nextLine());
                            separador.useDelimiter(" ; ");
                            if (separador.hasNextInt()) {
                                int id = separador.nextInt();
                                if (id == idFunc) {
                                    separador.next();
                                    separador.next();
                                    separador.next();
                                    separador.next();
                                    statusFunc = separador.next().trim();
                                }
                            }
                            separador.close();
                        }
                        arqF.close();

                        String ultimoTipo = "";
                        Scanner arqM = new Scanner (arqMov);
                        while (arqM.hasNextLine()) {
                            Scanner separador = new Scanner (arqM.nextLine());
                            separador.useDelimiter(" ; ");
                            if (separador.hasNextInt()) {
                                separador.nextInt();
                                int idEq = separador.nextInt();
                                separador.nextInt();
                                String tipo = separador.next().trim();

                                if (idEq == idEquip) {
                                    ultimoTipo = tipo;
                                }
                            }
                            separador.close();
                        }
                        arqM.close();

                        String statusAtual = statusEquip;
                        if (ultimoTipo.equals("ENTREGA")) {
                            statusAtual = "EM_USO";
                        } else if (ultimoTipo.equals("DEVOLUCAO")) {
                            statusAtual = "DISPONIVEL";
                        } else if (ultimoTipo.equals("MANUTENCAO")) {
                            statusAtual = "EM_MANUTENCAO";
                        } else if (ultimoTipo.equals("FIM_MANUTENCAO")) {
                            statusAtual = "DISPONIVEL";
                        } else if (ultimoTipo.equals("BAIXA")) {
                            statusAtual = "BAIXADO";
                        }

                        if (statusEquip.equals("")) {
                            System.out.println("Equipamento não encontrado!");
                        } else if (statusFunc.equals("")) {
                            System.out.println("Funcionário não encontrado!");
                        } else if (statusAtual.equals("BAIXADO")) {
                            System.out.println("Equipamento BAIXADO não pode ser movimentado!");
                        } else if (statusAtual.equals("EM_MANUTENCAO")) {
                            System.out.println("Equipamento em MANUTENÇÃO não pode ser entregue!");
                        } else if (statusAtual.equals("EM_USO")) {
                            System.out.println("Equipamento já está em uso!");
                        } else if (statusFunc.equals("INATIVO")) {
                            System.out.println("Funcionário INATIVO!");
                        } else {
                            Scanner arq = new Scanner(arqMov);
                            while (arq.hasNextLine()) {
                                Scanner separador = new Scanner(arq.nextLine());
                                separador.useDelimiter(" ; ");
                                if (separador.hasNextInt()) {
                                    ultimoIdMov = separador.nextInt();
                                }
                                separador.close();
                            }
                            arq.close();

                            Formatter saida = new Formatter(new FileWriter(arqMov, true));
                            saida.format("%d ; %d ; %d ; %s ; %s%n", ultimoIdMov + 1, idEquip, idFunc, "ENTREGA", obs);
                            saida.close();
                            System.out.println("Entrega registrada!");
                        }
                    } catch (IOException e) {
                        System.out.print("\nErro! Entrega não registrada.\n");
                    }
                    break;

                }
                case 5: {

                    System.out.print("ID do equipamento: ");
                    int idEquip = ent.nextInt();
                    ent.nextLine();
                    System.out.print("ID do funcionário: ");
                    int idFunc = ent.nextInt();
                    ent.nextLine();
                    System.out.print("Observação: ");
                    String obs = ent.nextLine();
                    if (obs.equals("")) {
                        obs = "-";
                    }

                    String statusEquip = "";
                    String statusFunc = "";
                    int ultimoIdMov = 0;

                    try {
                        Scanner arqE = new Scanner (arqEquip);
                        while (arqE.hasNextLine()) {
                            Scanner separador = new Scanner (arqE.nextLine());
                            separador.useDelimiter(" ; ");
                            if (separador.hasNextInt()) {
                                int id = separador.nextInt();
                                if (id == idEquip) {
                                    separador.next();
                                    separador.next();
                                    separador.next();
                                    separador.next();
                                    separador.next();
                                    statusEquip = "DISPONIVEL";
                                }
                            }
                            separador.close();
                        }
                        arqE.close();

                        Scanner arqF = new Scanner (arqFunc);
                        while (arqF.hasNextLine()) {
                            Scanner separador = new Scanner (arqF.nextLine());
                            separador.useDelimiter(" ; ");
                            if (separador.hasNextInt()) {
                                int id = separador.nextInt();
                                if (id == idFunc) {
                                    separador.next();
                                    separador.next();
                                    separador.next();
                                    separador.next();
                                    statusFunc = separador.next().trim();
                                }
                            }
                            separador.close();
                        }
                        arqF.close();

                        String ultimoTipo = "";
                        Scanner arqM = new Scanner (arqMov);
                        while (arqM.hasNextLine()) {
                            Scanner separador = new Scanner (arqM.nextLine());
                            separador.useDelimiter(" ; ");
                            if (separador.hasNextInt()) {
                                separador.nextInt();
                                int idEq = separador.nextInt();
                                separador.nextInt();
                                String tipo = separador.next().trim();

                                if (idEq == idEquip) {
                                    ultimoTipo = tipo;
                                }
                            }
                            separador.close();
                        }
                        arqM.close();

                        String statusAtual = statusEquip;
                        if (ultimoTipo.equals("ENTREGA")) {
                            statusAtual = "EM_USO";
                        } else if (ultimoTipo.equals("DEVOLUCAO")) {
                            statusAtual = "DISPONIVEL";
                        } else if (ultimoTipo.equals("MANUTENCAO")) {
                            statusAtual = "EM_MANUTENCAO";
                        } else if (ultimoTipo.equals("FIM_MANUTENCAO")) {
                            statusAtual = "DISPONIVEL";
                        } else if (ultimoTipo.equals("BAIXA")) {
                            statusAtual = "BAIXADO";
                        }

                        if (statusEquip.equals("")) {
                            System.out.println("Equipamento não encontrado!");
                        } else if (statusFunc.equals("")) {
                            System.out.println("Funcionário não encontrado!");
                        } else if (statusAtual.equals("BAIXADO")) {
                            System.out.println("Equipamento BAIXADO não pode ser movimentado!");
                        } else if (!statusAtual.equals("EM_USO")) {
                            System.out.println("A devolução só pode ser feita com o equipamento em uso!");
                        } else {
                            Scanner arq = new Scanner(arqMov);
                            while (arq.hasNextLine()) {
                                Scanner separador = new Scanner(arq.nextLine());
                                separador.useDelimiter(" ; ");
                                if (separador.hasNextInt()) {
                                    ultimoIdMov = separador.nextInt();
                                }
                                separador.close();
                            }
                            arq.close();

                            Formatter saida = new Formatter(new FileWriter(arqMov, true));
                            saida.format("%d ; %d ; %d ; %s ; %s%n", ultimoIdMov + 1, idEquip, idFunc, "DEVOLUCAO", obs);
                            saida.close();
                            System.out.println("Devolução registrada!");
                        }
                    } catch (IOException e) {
                        System.out.print("\nErro! Devolução não registrada.\n");
                    }
                    break;
                }
                case 6: {

                    System.out.print("\nDigite o ID do equipamento: ");
                    int idEquip = ent.nextInt();
                    ent.nextLine();

                    System.out.println("*********** MANUTENÇÃO **********");
                    System.out.println("[1] - Enviar para a manutenção");
                    System.out.println("[2] - Retirar da manutenção");
                    System.out.println("[3] - Baixar equipamento");
                    System.out.println("*********************************");
                    System.out.print("\nEscolha uma opção: ");
                    int opcaoManut = ent.nextInt();
                    ent.nextLine();

                    String tipoMov = "";
                    String obs = "";
                    if (opcaoManut == 1 ) {
                        tipoMov = "MANUTENCAO";
                        while (obs.equals("")) {
                            System.out.print("Motivo da manutenção: ");
                            obs = ent.nextLine();
                        }
                    } else if (opcaoManut == 2) {
                        tipoMov = "FIM_MANUTENCAO";
                        System.out.print("Observação: ");
                        obs = ent.nextLine();
                        if (obs.equals("")) {
                            obs = "-";
                        }
                    } else if (opcaoManut == 3) {
                        tipoMov = "BAIXA";
                        while (obs.equals("")) {
                            System.out.print("Motivo da baixa: ");
                            obs = ent.nextLine();
                        }
                    } else {
                        System.out.println("Opção inválida!");
                    }
                    if (!tipoMov.equals("")) {
                        String statusEquip = "";
                        int ultimoIdMov = 0;

                        try {
                            Scanner arqE = new Scanner (arqEquip);
                            while (arqE.hasNextLine()) {
                                Scanner separador = new Scanner (arqE.nextLine());
                                separador.useDelimiter(" ; ");
                                if (separador.hasNextInt()) {
                                    int id = separador.nextInt();
                                    if (id == idEquip) {
                                        separador.next();
                                        separador.next();
                                        separador.next();
                                        separador.next();
                                        separador.next();
                                        statusEquip = "DISPONIVEL";
                                    }
                                }
                                separador.close();
                            }
                            arqE.close();

                            String ultimoTipo = "";
                            Scanner arqM = new Scanner (arqMov);
                            while (arqM.hasNextLine()) {
                                Scanner separador = new Scanner (arqM.nextLine());
                                separador.useDelimiter(" ; ");
                                if (separador.hasNextInt()) {
                                    ultimoIdMov = separador.nextInt();
                                    int idEq = separador.nextInt();
                                    separador.nextInt();
                                    String tipo = separador.next();

                                    if (idEq == idEquip) {
                                        ultimoTipo = tipo;
                                    }
                                }
                                separador.close();
                            }
                            arqM.close();

                            String statusAtual = statusEquip;
                            if (ultimoTipo.equals("ENTREGA")) {
                                statusAtual = "EM_USO";
                            } else if (ultimoTipo.equals("DEVOLUCAO")) {
                                statusAtual = "DISPONIVEL";
                            } else if (ultimoTipo.equals("MANUTENCAO")) {
                                statusAtual = "EM_MANUTENCAO";
                            } else if (ultimoTipo.equals("FIM_MANUTENCAO")) {
                                statusAtual = "DISPONIVEL";
                            } else if (ultimoTipo.equals("BAIXA")) {
                                statusAtual = "BAIXADO";
                            }

                            if (statusEquip.equals("")) {
                                System.out.println("Equipamento não encontrado!");
                            } else if (statusAtual.equals("BAIXADO")) {
                                System.out.println("Equipamento BAIXADO não pode ser movimentado!");
                            } else if (opcaoManut == 1 && statusAtual.equals("EM_MANUTENCAO")) {
                                System.out.println("Equipamento já está em manutenção!");
                            } else if (opcaoManut == 1 && statusAtual.equals("EM_USO")) {
                                System.out.println("Equipamento em uso! Faça a devolução antes de enviar para a manutenção.");
                            } else if (opcaoManut == 2 && !statusAtual.equals("EM_MANUTENCAO")) {
                                System.out.println("Esse equipamento não está em manutenção!");
                            } else if (opcaoManut == 3 && statusAtual.equals("EM_USO")) {
                                System.out.println("Equipamento em uso! Faça a devolução antes de baixar o equipamento.");
                            } else {

                                Formatter saida = new Formatter(new FileWriter(arqMov, true));
                                saida.format("%d ; %d ; %d ; %s ; %s%n", ultimoIdMov + 1, idEquip, 0, tipoMov, obs);
                                saida.close();

                                int ultimoIdManut = 0;
                                Scanner arqMt = new Scanner(arqManut);
                                while (arqMt.hasNextLine()) {
                                    Scanner separador = new Scanner(arqMt.nextLine());
                                    separador.useDelimiter(" ; ");
                                    if (separador.hasNextInt()) {
                                        ultimoIdManut = separador.nextInt();
                                    }
                                    separador.close();
                                }
                                arqMt.close();

                                Formatter saida2 = new Formatter(new FileWriter(arqManut, true));
                                saida2.format("%d ; %d ; %s ; %s%n", ultimoIdManut + 1, idEquip, tipoMov, obs);
                                saida2.close();

                                if (opcaoManut == 1) {
                                    System.out.println("Equipamento enviado para a manutenção!");
                                } else if (opcaoManut == 2) {
                                    System.out.println("Equipamento retirado da manutenção!");
                                } else {
                                    System.out.println("Equipamento baixado!");
                                }
                            }
                        } catch (IOException e) {
                            System.out.print("Erro ao gravar");
                        }
                    }
                    break;
                }

                case 7: {

                    try {

                        int totalEquip = 0;
                        System.out.println("\n\n================================= EQUIPAMENTOS ====================================");
                        System.out.printf("%-5s %-12s %-12s %-10s %-12s %-12s %-14s%n", "ID", "Patrimônio", "Categoria", "Marca", "Modelo", "Série", "Status");
                        System.out.println("-----------------------------------------------------------------------------------");
                        Scanner arqE = new Scanner (arqEquip);
                        while (arqE.hasNextLine()) {
                            Scanner separador = new Scanner (arqE.nextLine());
                            separador.useDelimiter(" ; ");

                            if (separador.hasNextInt()) {
                                int id = separador.nextInt();
                                String patrimonio = separador.next();
                                String categoria = separador.next();
                                String marca = separador.next();
                                String modelo = separador.next();
                                String numSerie = separador.next();

                                String statusAtual = "DISPONIVEL";
                                String ultimoTipo = "";
                                Scanner arqM = new Scanner (arqMov);
                                while (arqM.hasNextLine()) {
                                    Scanner sepMov = new Scanner (arqM.nextLine());
                                    sepMov.useDelimiter(" ; ");
                                    if (sepMov.hasNextInt()) {
                                        sepMov.nextInt();
                                        int idEq = sepMov.nextInt();
                                        sepMov.nextInt();
                                        String tipo = sepMov.next();

                                        if (idEq == id) {
                                            ultimoTipo = tipo;
                                        }
                                    }
                                    sepMov.close();
                                }
                                arqM.close();

                                if (ultimoTipo.equals("ENTREGA")) {
                                    statusAtual = "EM_USO";
                                } else if (ultimoTipo.equals("DEVOLUCAO")) {
                                    statusAtual = "DISPONIVEL";
                                } else if (ultimoTipo.equals("MANUTENCAO")) {
                                    statusAtual = "EM_MANUTENCAO";
                                } else if (ultimoTipo.equals("FIM_MANUTENCAO")) {
                                    statusAtual = "DISPONIVEL";
                                } else if (ultimoTipo.equals("BAIXA")) {
                                    statusAtual = "BAIXADO";
                                }

                                System.out.printf("%-5d %-12s %-12s %-10s %-12s %-12s %-14s%n", id, patrimonio, categoria, marca, modelo, numSerie, statusAtual);
                                System.out.println("===================================================================================");
                                totalEquip++;
                            }
                            separador.close();
                        }
                        arqE.close();
                        if (totalEquip == 0) {
                            System.out.println("Nenhum equipamento cadastrado");
                        }

                        int totalFunc = 0;
                        System.out.println("\n\n=============================== FUNCIONÁRIOS ======================================");
                        System.out.printf("%-5s %-20s %-20s %-12s %-14s %-14s%n", "ID", "Nome", "CPF", "Setor", "Cargo", "Status");
                        System.out.println("-----------------------------------------------------------------------------------");
                        Scanner arqF = new Scanner (arqFunc);
                        while (arqF.hasNextLine()) {
                            Scanner separador = new Scanner (arqF.nextLine());
                            separador.useDelimiter(" ; ");

                            if (separador.hasNextInt()) {
                                int id = separador.nextInt();
                                String nome = separador.next();
                                String cpf = separador.next();
                                String setor = separador.next();
                                String cargo = separador.next();
                                String status = separador.next();

                                System.out.printf("%-5d %-20s %-20s %-12s %-14s %-14s%n", id, nome, cpf, setor, cargo, status);
                                System.out.println("===================================================================================");
                                totalFunc++;
                            }
                            separador.close();
                        }
                        arqF.close();
                        if (totalFunc == 0) {
                            System.out.println("Nenhum funcionário cadastrado");
                        }

                        int totalMov = 0;
                        System.out.println("\n\n====================== MOVIMENTAÇÕES ============================");
                        System.out.printf("%-5s %-12s %-16s %-12s %s%n", "ID", "Equipamento", "Funcionário", "Tipo", "Observação");
                        System.out.println("-----------------------------------------------------------------");
                        Scanner arqM = new Scanner (arqMov);
                        while (arqM.hasNextLine()) {
                            Scanner separador = new Scanner (arqM.nextLine());
                            separador.useDelimiter(" ; ");

                            if (separador.hasNextInt()) {
                                int id = separador.nextInt();
                                int idEq = separador.nextInt();
                                int idFu = separador.nextInt();
                                String tipo = separador.next();
                                String obs = separador.next();

                                System.out.printf("%-5d %-12d %-16d %-12s %s%n", id, idEq, idFu, tipo, obs);
                                System.out.println("=================================================================");
                                totalMov++;
                            }
                            separador.close();
                        }
                        arqM.close();
                        if (totalMov == 0) {
                            System.out.println("Nenhuma movimentação registrada");
                        }

                        int totalManut = 0;
                        System.out.println("\n\n====================== MANUTENÇÕES ========================");
                        System.out.printf("%-5s %-12s %-16s %s%n", "ID", "Equipamento", "Tipo", "Observação");
                        System.out.println("-----------------------------------------------------------");
                        Scanner arqMt = new Scanner (arqManut);
                        while (arqMt.hasNextLine()) {
                            Scanner separador = new Scanner (arqMt.nextLine());
                            separador.useDelimiter(" ; ");

                            if (separador.hasNextInt()) {
                                int id = separador.nextInt();
                                int idEq = separador.nextInt();
                                String tipo = separador.next();
                                String obs = separador.next();

                                System.out.printf("%-5d %-12d %-16s %s%n", id, idEq, tipo, obs);
                                System.out.println("============================================================");
                                totalManut++;
                            }
                            separador.close();
                        }
                        arqMt.close();
                        if (totalManut == 0) {
                            System.out.println("Nenhuma manutenção registrada");
                        }

                        System.out.println("\n\n          RESUMO");
                        System.out.println("----------------------------");
                        System.out.println("Equipamentos: " + totalEquip);
                        System.out.println("Funcionários: " + totalFunc);
                        System.out.println("Movimentações: "+ totalMov);
                        System.out.println("Manutenções: " + totalManut);
                        System.out.println("----------------------------");
                    } catch (IOException e) {
                        System.out.println("Erro ao ler o arquivo");
                    }
                    break;
                }

                case 0: {
                    System.out.println("\nENCERRANDO...");
                    break;
                }
            }
        } while (opcao != 0 );
    }
}