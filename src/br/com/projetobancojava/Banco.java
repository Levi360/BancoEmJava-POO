package br.com.projetobancojava;

import java.util.ArrayList;
import java.util.Scanner;

public class Banco{
    protected int opcao;

    protected String nome;
    protected int idade;
    protected String cpf;
    protected String senha;
    protected double saldo;

    protected boolean cadastro;
    protected boolean login;

    protected boolean letraMin;
    protected boolean letraMai;
    protected boolean numero;
    protected boolean digitoEsp;

    public Banco() {
        setCadastro(false);
        setLogin(false);
        setSaldo(0);

        setLetraMai(false);
        setLetraMin(false);
        setNumero(false);
        setDigitoEsp(false);
    }

    ArrayList<Character> palavra = new ArrayList<Character>();
    Scanner leitor = new Scanner(System.in);
    Auxiliares aux = new Auxiliares();
    StringBuilder construtor = new StringBuilder();

    public void VerificarDados(){
        if((getNome() != null) &&
                (getIdade() != 0)&&
                (getCpf() != null)&&
                (getSenha() != null)){
            System.out.println();
            System.out.println("PARABÉNS!!");
            System.out.println("Cadastro efetuado com sucesso!");
            setCadastro(true);
        }
    }
    private void mostrarDadosTeste(){
        System.out.println("******************************");
        System.out.println("Nome = " + getNome());
        System.out.println("Idade = " + getIdade());
        System.out.println("CPF = " + getCpf());
        System.out.println("Senha = " + getSenha());
        System.out.println("******************************");
        System.out.println("Cadastro = " + isCadastro());
        System.out.println("Login = " + isLogin());
        System.out.println("******************************");
        InterfaceOpcoes();
    }
    public void InterfaceOpcoes(){
        while (getOpcao() != 7) {
            try {
                System.out.println("1 - Cadastrar");
                System.out.println("2 - Fazer Login");
                System.out.println("3 - Consultar Saldo");
                System.out.println("4 - Sacar");
                System.out.println("5 - Depositar");
                System.out.println("6 - Sair");
                System.out.println("------ Opções do Desenvolvedor -------");
                System.out.println("7 - Mostrar dados");
                System.out.println();

                System.out.print("Digite a sua opcao: ");
                setOpcao(leitor.nextInt());
                leitor.nextLine();

                opcoes();
            }catch(Exception e){
                leitor.nextLine();
                aux.definirEspaco();
                System.out.println("ERROR! Digite um dos números referente as opções!");
                aux.definirEspaco();
                InterfaceOpcoes();
            }
        }
    }
    public void opcoes(){
        switch(getOpcao()){
            case 1 -> Cadastrar(); //Adicionar a opção de multiplousuários
            case 2 -> Login();
            case 3 -> Saldo();
            case 4 -> Sacar();
            case 5 -> Depositar();
            case 6 -> Sair();
            case 7 -> mostrarDadosTeste();
            default -> opcaoInexistente();
        }
    }
    public void Sair(){
        aux.definirEspaco();
        System.out.println("Saindo...");
        aux.definirEspaco();
    }
    public void Cadastrar(){
        if(isCadastro() == false){
            System.out.println("**************************************");
            System.out.println("Digite o seu nome completo: ");
            setNome(leitor.nextLine());
            verificarNome(getNome());

            System.out.println("Digite a sua idade: ");
            try{
                setIdade(leitor.nextInt());
                leitor.nextLine();
                verificarIdade(getIdade());
            }catch(Exception e){
                leitor.nextLine();
                aux.definirEspaco();
                System.out.println("Adicione uma idade válida!");
                aux.definirEspaco();
                tenteNovamenteIdade();
            }

            System.out.println("Digite o seu CPF: ");
            setCpf(leitor.nextLine());
            VerificarCPF();

            System.out.println("Digite sua senha: ");
            setSenha(leitor.nextLine());
            VerificarSenha(getSenha());

            VerificarDados();

            System.out.println("**************************************");
        }else{
            aux.definirEspaco();
            System.out.println("Você ja efetuou um cadastro!");
            aux.definirEspaco();
        }
    }
    public boolean Login(){
        if(isLogin() == false && isCadastro() == true){
            System.out.print("Digite o seu CPF: ");
            String seuCpf = leitor.nextLine();
            System.out.print("Digite a sua senha: ");
            String suaSenha = leitor.nextLine();
            if (seuCpf.equals(getCpf()) || suaSenha.equals(getSenha())){
                aux.definirEspaco();
                System.out.println("Login efetuado com sucesso!");
                aux.definirEspaco();

                return setLogin(true);
            }else{
                System.out.println("Login ou CPF inválidos!");

                return setLogin(false);
            }
        }else if(isLogin() == true && isCadastro() == true){
            aux.definirEspaco();
            System.out.println("Você ja efetuou o login!");
            aux.definirEspaco();

        }else{
            aux.definirEspaco();
            System.out.println("Crie uma conta primeiro!");
            aux.definirEspaco();
        }
        return isLogin();
    }
    public void Saldo(){
        if(isCadastro() == true && isLogin() == true){
            aux.definirEspaco();
            System.out.println("Seu saldo é: " + getSaldo());
            aux.definirEspaco();
        }else if(isCadastro() == true && isLogin() == false){
            aux.definirEspaco();
            System.out.println("Efetue o login primeiro!");
            aux.definirEspaco();
        }else {
            aux.definirEspaco();
            System.out.println("Crie uma conta primeiro!");
            aux.definirEspaco();
        }
    }
    public void Depositar(){
        if(isCadastro() == true && isLogin() == true){
            aux.definirEspaco();
            System.out.println("Digite o quanto deseja depositar: ");
            double valorX = leitor.nextDouble();
            setSaldo(getSaldo() + valorX);
            aux.definirEspaco();
            System.out.println("Parabéns! o valor de " + valorX + "R$ foi depositado com sucesso!");
            aux.definirEspaco();
        }else if(isCadastro() == true && isLogin() == false){
            aux.definirEspaco();
            System.out.println("Efetue o login primeiro!");
            aux.definirEspaco();
        }else {
            aux.definirEspaco();
            System.out.println("Crie uma conta primeiro!");
            aux.definirEspaco();
        }
    }
    public void Sacar(){
        if(isCadastro() == true && isLogin() == true){
            System.out.println("Digite o quanto deseja sacar: ");
            int valorSacar =  leitor.nextInt();
            leitor.nextLine();

            if(valorSacar < getSaldo()){
                aux.definirEspaco();
                setSaldo(getSaldo() - valorSacar);
                System.out.println("Saque realizado com sucesso! Seu saldo atual é de " + getSaldo() + "R$");
                aux.definirEspaco();
            }else{
                aux.definirEspaco();
                System.out.println("Saldo insuficiente!");
                aux.definirEspaco();
            }
        }else if(isCadastro() == true && isLogin() == false){
            aux.definirEspaco();
            System.out.println("Efetue o login primeiro!");
            aux.definirEspaco();
        }else {
            aux.definirEspaco();
            System.out.println("Crie uma conta primeiro!");
            aux.definirEspaco();
        }
    }
    private void VerificarSenha(String senha){
        palavra.clear();
        construtor.setLength(0);

        if(getSenha().length() >= 8) {
            for (int i = 0; i < senha.length(); i++) {
                palavra.add(senha.charAt(i));
            }

            for (int i = 0; i < palavra.size(); i++) {
                if (Character.isLowerCase(palavra.get(i))) {
                    setLetraMin(true);
                } else if (Character.isUpperCase(palavra.get(i))) {
                    setLetraMai(true);
                } else if (Character.isDigit(palavra.get(i))) {
                    setNumero(true);
                } else if (!Character.isLetter(palavra.get(i)) && !Character.isDigit(palavra.get(i)) && !Character.isSpaceChar(palavra.get(i))) {
                    setDigitoEsp(true);
                }
            }

            if (isLetraMin() == true && isLetraMai() == true && isNumero() == true && isDigitoEsp() == true) {
                setSenha(senha);
            }else{
                aux.definirEspaco();
                System.out.println("Senha fraca! recrie sua senha seguindo os seguintes atributos: ");
                System.out.println("- No mínimo 8 dígitos");
                System.out.println("- Ao menos 1 caracter especial");
                System.out.println("- Ao menos 1 letra maiúscula");
                System.out.println("- Ao menos 1 letra minuscula");
                aux.definirEspaco();
                setSenha(null);
                tenteNovamenteSenha();
            }
        }else{
            aux.definirEspaco();
            System.out.println("Senha fraca! recrie sua senha seguindo os seguintes atributos: ");
            System.out.println("- No mínimo 8 dígitos");
            System.out.println("- Ao menos 1 caracter especial");
            System.out.println("- Ao menos 1 letra maiúscula");
            System.out.println("- Ao menos 1 letra minuscula");
            aux.definirEspaco();
            setSenha(null);
            tenteNovamenteSenha();
        }
    }
    private void tenteNovamenteSenha(){
        System.out.println("Tente novamente... ");
        setSenha(leitor.nextLine());
        VerificarSenha(getSenha());
    }
    private void tenteNovamenteCPF(){
        System.out.println("Tente novamente... ");
        setCpf(leitor.nextLine());
        VerificarCPF();
    }
    private void tenteNovamenteNome(){
        System.out.println("Tente novamente... ");
        setNome(leitor.nextLine());
        verificarNome(getNome());
    }
    private void tenteNovamenteIdade(){
        try{
            System.out.println("Tente novamente... ");
            setIdade(leitor.nextInt());
            leitor.nextLine();
            verificarIdade(getIdade());
        }catch(Exception e){
            System.out.println("Adicione uma idade válida!");
            leitor.nextLine();
            tenteNovamenteIdade();
        }
    }
    private void VerificarCPF(){
        if (getCpf().length() != 11) {
            System.out.println("-----------------------------------");
            System.out.println("CPF inválido!");
            System.out.println("-----------------------------------");
            tenteNovamenteCPF();
        }
    }
    private void opcaoInexistente(){
        aux.definirEspaco();
        System.out.println("Número inválido!");
        aux.definirEspaco();
    }
    private void verificarNome(String name){
        setNome(null);
        palavra.clear();
        construtor.setLength(0);

        for (int i = 0; i < name.length(); i++) {
            palavra.add(name.charAt(i));
        }
        for (int i = 0; i < palavra.size(); i++) {
            if (Character.isLetter(palavra.get(i)) || Character.isSpaceChar(palavra.get(i))){
                construtor.append(palavra.get(i));
            }else{
                aux.definirEspaco();
                System.out.println("Digite apenas o seu nome, sem dígitos especiais ou números!");
                aux.definirEspaco();

                tenteNovamenteNome();
            }
        }
        String nomeFinal = construtor.toString();

        if(nomeFinal.equalsIgnoreCase(name)){
            setNome(nomeFinal);
        }
    }
    private void verificarIdade(int numero){
        setIdade(0);
        if(numero < 18){
            aux.definirEspaco();
            System.out.println("Só é possivel cadastrar usuários maiores de idade!");
            aux.definirEspaco();
            setIdade(0);

            tenteNovamenteIdade();
        }else{
            setIdade(numero);
        }
    }
    //------------------------------------------------------------------------------------------------------------------
    public int getOpcao() {
        return opcao;
    }

    public void setOpcao(int opcao) {
        this.opcao = opcao;
    }

    public boolean isCadastro() {
        return cadastro;
    }

    public boolean setCadastro(boolean cadastro) {
        this.cadastro = cadastro;
        return cadastro;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public String setNome(String nome) {
        this.nome = nome;
        return nome;
    }

    public boolean isLogin() {
        return login;
    }

    public boolean setLogin(boolean login) {
        this.login = login;
        return login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public boolean isLetraMin() {
        return letraMin;
    }

    public void setLetraMin(boolean letraMin) {
        this.letraMin = letraMin;
    }

    public boolean isLetraMai() {
        return letraMai;
    }

    public void setLetraMai(boolean letraMai) {
        this.letraMai = letraMai;
    }

    public boolean isNumero() {
        return numero;
    }

    public void setNumero(boolean numero) {
        this.numero = numero;
    }

    public boolean isDigitoEsp() {
        return digitoEsp;
    }

    public void setDigitoEsp(boolean digitoEsp) {
        this.digitoEsp = digitoEsp;
    }
}