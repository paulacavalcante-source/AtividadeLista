package main;

import java.util.ArrayList;
import java.util.Scanner;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Usuario> listaDeUsuarios = new ArrayList<>();
        int op = 0;

        while (op != 5) {

            System.out.println("SISTEMA DE CADASTRO");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Editar");
            System.out.println("3 - Listar");
            System.out.println("4 - Remover");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma opção: ");

            op = scanner.nextInt();
            scanner.nextLine();

            switch (op) {

                case 1:
                    System.out.println("CADASTRO");
                    System.out.println("1 - Aluno | 2 - Professor");
                    int tipo = scanner.nextInt();
                    scanner.nextLine();
                    
                    if (tipo != 1 && tipo != 2) {
                        System.out.println("Opção inválida.");
                        break;
                    }

                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();

                    if (nome.isEmpty()) {
                        System.out.println("Campo nome não pode ficar vazio.");
                        break;
                    }

                    System.out.print("CPF: ");
                    long cpf = scanner.nextLong();
                    scanner.nextLine();

                    boolean cpfExiste = false;

                    for (Usuario u : listaDeUsuarios) {
                        if (u.getCpf() == cpf) {
                            cpfExiste = true;
                            break;
                        }
                    }

                    if (cpfExiste) {
                        System.out.println("CPF já cadastrado! Cadastro cancelado.");
                        break;
                    }

                    System.out.print("Data de nascimento (dd/MM/yyyy): ");
                    String dataTexto = scanner.nextLine();

                    Date dataNasc = null;
                    try {
                        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
                        dataNasc = formato.parse(dataTexto);
                    } catch (Exception e) {
                        System.out.println("Data inválida! Cadastro cancelado.");
                        break;
                    }

                    if (tipo == 1) {
                        Aluno aluno = new Aluno(); 
                        
                        long matricula = 0;

                        while (true) {
                            System.out.print("Matrícula: ");
                            matricula = scanner.nextLong();
                            scanner.nextLine();

                            boolean existe = false;

                            for (Usuario u : listaDeUsuarios) {
                                if (u instanceof Aluno) {
                                    Aluno a = (Aluno) u;
                                    if (a.getMatricula() == matricula) {
                                        existe = true;
                                        break;
                                    }
                                }
                            }

                            if (existe) {
                                System.out.println("Matrícula já cadastrada! Tente novamente.");
                            } else {
                                break;
                            }
                        }
                       
                        double cre = 0;

                        while (true) {
                            System.out.print("CRE: ");
                            cre = scanner.nextDouble();
                            scanner.nextLine();

                            if (cre >= 0 && cre <= 100) {
                                break;
                            } else {
                                System.out.println("CRE inválido! Deve estar entre 0 e 100.");
                            }
                        }
                        
                        aluno.setNome(nome);
                        aluno.setCpf(cpf);
                        aluno.setDataNascimento(dataNasc);
                        aluno.setMatricula(matricula);
                        aluno.setCre(cre);

                        listaDeUsuarios.add(aluno);
                        System.out.println("Aluno cadastrado com sucesso!");

                    } else if (tipo == 2) {
                        Professor prof = new Professor();

                        long siap;

                        while (true) {
                            System.out.print("SIAP: ");
                            siap = scanner.nextLong();
                            scanner.nextLine();

                            boolean existe = false;

                            for (Usuario u : listaDeUsuarios) {
                                if (u instanceof Professor) {
                                    Professor p = (Professor) u;
                                    if (p.getSiap() == siap) {
                                        existe = true;
                                        break;
                                    }
                                }
                            }

                            if (existe) {
                                System.out.println("SIAP já cadastrado! Tente novamente.");
                            } else {
                                break;
                            }
                        }

                        System.out.print("Carga horária: ");
                        int carga = scanner.nextInt();
                        scanner.nextLine();

                        prof.setNome(nome);
                        prof.setCpf(cpf);
                        prof.setDataNascimento(dataNasc);
                        prof.setSiap(siap);
                        prof.setCargaHoraria(carga);

                        listaDeUsuarios.add(prof);
                        System.out.println("Professor cadastrado com sucesso!");

                    } else {
                        System.out.println("Tipo inválido.");
                    }
                    break;

                case 2:
                    if (listaDeUsuarios.isEmpty()) {
                        System.out.println("Campo não preenchido.");
                        break;
                    }

                    System.out.println("EDITAR");

                    for (int i = 0; i < listaDeUsuarios.size(); i++) {

                        Usuario u = listaDeUsuarios.get(i);

                        if (u instanceof Aluno) {
                            System.out.println(i + " - Aluno: " + u.getNome());
                        } else {
                            System.out.println(i + " - Professor: " + u.getNome());
                        }
                    }

                    System.out.print("Escolha o número do usuário: ");
                    int indice = scanner.nextInt();
                    scanner.nextLine();

                    if (indice < 0 || indice >= listaDeUsuarios.size()) {
                        System.out.println("Usuário inválido.");
                        break;
                    }

                    Usuario u = listaDeUsuarios.get(indice);

                    System.out.print("Novo nome (enter para manter): ");
                    String novoNome = scanner.nextLine();

                    if (!novoNome.isEmpty()) {
                        u.setNome(novoNome);
                    }

                    if (u instanceof Aluno) {

                        Aluno a = (Aluno) u;

                        System.out.print("Nova matrícula (0 mantém): ");
                        long novaMat = scanner.nextLong();

                        System.out.print("Novo CRE (-1 mantém): ");
                        double novoCre = scanner.nextDouble();
                        scanner.nextLine();

                        if (novaMat != 0) {
                            a.setMatricula(novaMat);
                        }

                        if (novoCre != -1) {
                            a.setCre(novoCre);
                        }

                    } else if (u instanceof Professor) {

                        Professor p = (Professor) u;

                        System.out.print("Novo SIAP (0 mantém): ");
                        long novoSiap = scanner.nextLong();

                        System.out.print("Nova carga horária (-1 mantém): ");
                        int novaCarga = scanner.nextInt();
                        scanner.nextLine();

                        if (novoSiap != 0) {
                            p.setSiap(novoSiap);
                        }

                        if (novaCarga != -1) {
                            p.setCargaHoraria(novaCarga);
                        }
                    }

                    System.out.println("Dados atualizados!");
                    break;
                case 3:

                    if (listaDeUsuarios.isEmpty()) {
                        System.out.println("Nenhum usuário cadastrado.");
                        break;
                    }

                    System.out.println("LISTA");

                    for (int i = 0; i < listaDeUsuarios.size(); i++) {

                        Usuario u1 = listaDeUsuarios.get(i);


                        if (u1 instanceof Aluno) {
                            System.out.println("Aluno " + i);
                        } else {
                           System.out.println("Professor " + i);
                        }

                        System.out.println(u1.toString());

                    }

                    break;
                case 4:
                	if (listaDeUsuarios.isEmpty()) {
                	    System.out.println("Campo não preenchido.");
                	    break;
                	}
                	
                    System.out.println("REMOVER");
                    System.out.print("Digite o CPF: ");
                    long cpfRemover = scanner.nextLong();
                    scanner.nextLine();

                    boolean removido = false;

                    for (int i = 0; i < listaDeUsuarios.size(); i++) {
                        if (listaDeUsuarios.get(i).getCpf() == cpfRemover) {
                            listaDeUsuarios.remove(i);
                            removido = true;
                            System.out.println("Removido com sucesso!");
                            break;
                        }
                    }

                    if (!removido) {
                        System.out.println("CPF não encontrado.");
                    }
                    break;

                case 5:
                    System.out.println("\nEncerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida. Tente novamente!");
            }
        }

        scanner.close();
    }
}