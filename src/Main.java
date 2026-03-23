public class Main {
    public static void main(String[] args) {
        PessoaFisica pf = new PessoaFisica("Deivid Vinicius", "123.456.789-00");
        PessoaJuridica pj = new PessoaJuridica("Dev Solutions LTDA", "12.345.678/0001-99");

        System.out.println("--- Dados de Pessoa Fisica ---");
        System.out.println("Nome: " + pf.getNome());
        System.out.println("CPF: " + pf.getCpf());

        System.out.println();
        System.out.println("--- Dados de Pessoa Juridica ---");
        System.out.println("Nome: " + pj.getNome());
        System.out.println("CNPJ: " + pj.getCnpj());
    }
}
