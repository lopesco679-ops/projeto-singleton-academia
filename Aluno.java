public class Aluno {

    private String nome;

    public Aluno(String nome) {
        this.nome = nome;
    }

    public void exibirAcademia() {
        AcademiaSingleton academia = AcademiaSingleton.getInstancia();
        System.out.println(nome + " está matriculado na "
                + academia.getNomeAcademia());
    }
}
