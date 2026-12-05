package pe.grupo10.trafico;

public class Semaforo {
    public enum Fase {
        NORTE_SUR,
        ESTE_OESTE
    }

    private Fase faseActual;

    public Semaforo() {
        faseActual = Fase.NORTE_SUR;
    }

    public Fase getFaseActual() {
        return faseActual;
    }

    public boolean permitePaso(String direccion) {
        if (faseActual == Fase.NORTE_SUR) {
            return direccion.equalsIgnoreCase("Norte")
                    || direccion.equalsIgnoreCase("Sur");
        } else {
            return direccion.equalsIgnoreCase("Este")
                    || direccion.equalsIgnoreCase("Oeste");
        }
    }

    public void cambiarFase() {
        if (faseActual == Fase.NORTE_SUR) {
            faseActual = Fase.ESTE_OESTE;
        } else {
            faseActual = Fase.NORTE_SUR;
        }
    }

    public String descripcion() {
        if (faseActual == Fase.NORTE_SUR) {
            return "VERDE: Norte-Sur | ROJO: Este-Oeste";
        } else {
            return "VERDE: Este-Oeste | ROJO: Norte-Sur";
        }
    }
}
