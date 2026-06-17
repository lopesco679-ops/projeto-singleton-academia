public class Main {

    public static void main(String[] args) {

        Aluno aluno1 = new Aluno("Alisson");
        Aluno aluno2 = new Aluno("Carlos");

        aluno1.exibirAcademia();
        aluno2.exibirAcademia();

        AcademiaSingleton a1 = AcademiaSingleton.getInstancia();
        AcademiaSingleton a2 = AcademiaSingleton.getInstancia();

        System.out.println("\nMesma instância? " + (a1 == a2));
    }
}
