import java.util.Scanner;

public abstract class Funcionario{
    protected String nome;
    protected String email;
    protected String senha;
    private boolean adm;

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getSenha() {
        return senha;
    }
    public void setSenha(String senha) {
        this.senha = senha;
    }
    public boolean isSenha(String value){
        if(value.equals(this.senha))
        {return true;}
        else{return false;}
    }
    public boolean isAdm() {
        return adm;
    }
    protected void setAdm(boolean adm) {
        this.adm = adm;
    }


    public void login(){
        Scanner sc = new Scanner(System.in);

        System.out.println("Email: ");
        String loginEmail = sc.nextLine();
        System.out.println("Senha: ");
        String loginSenha = sc.nextLine();
        if (loginEmail.equals(this.email) && loginSenha.equals(this.senha)){
            System.out.println("Login Efetuado");
        } else {
            System.out.println("Email ou Senha invalidos.");
        }
        sc.close();
    }

    public void logoff(){
        System.out.println("Logoff conluido.");
        //usar protected?? sla pesquisa ai como deslogar
    }

    //escolhe dado e pede senha para confirmar
    public void alterarDados(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Dados:\n 1.Nome\n 2.Email\n");
        int escolha = Integer.parseInt(sc.nextLine());
        switch (escolha) {
            case 1:
                System.out.println("Novo nome: ");
                String valor = sc.nextLine();
                System.out.println("Senha:");
                if(isSenha(sc.nextLine())){
                    setNome(valor);
                }else {
                    System.out.println("Senha invalida. Tente novamente.");
                }
                break;

            case 2:
                System.out.println("Novo email:");
                valor = sc.nextLine();
                System.out.println("Senha:");
                if(isSenha(sc.nextLine())){
                    setEmail(valor);
                }else {
                    System.out.println("Senha invalida. Tente novamente.");                    
                }

                break;
            default:
                System.out.println("Valor inserido invalido. Tente novamente.");
                break;
        }
        sc.close();
    }

    public void alterarSenha(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Nova senha: ");
        setSenha(sc.nextLine());
        sc.close();
    }
}