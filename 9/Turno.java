//Identifica a vez de cada thread.
public enum Turno {
    PAR,
    IMPAR;

    public Turno oposto() {
        return this == PAR ? IMPAR : PAR;
    }
}
