public class AcademiaSingleton {

    private static AcademiaSingleton instancia;
    private String nomeAcademia;

    private AcademiaSingleton() {
        nomeAcademia = "Academia Fitness";
    }

    public static AcademiaSingleton getInstancia() {
        if (instancia == null) {
            instancia = new AcademiaSingleton();
        }
        return instancia;
    }

    public String getNomeAcademia() {
        return nomeAcademia;
    }
}