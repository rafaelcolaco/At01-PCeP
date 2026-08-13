import java.util.Objects;

//Representa uma placa no padrao Mercosul.
public class Placa {

    private final String codigo;

    public Placa(String codigo) {
        if (codigo == null || !codigo.matches("[A-Z]{3}\\d[A-Z]\\d{2}")) {
            throw new IllegalArgumentException("Codigo fora do padrao Mercosul: " + codigo);
        }
        this.codigo = codigo;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getCodigoFormatado() {
        return codigo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Placa)) {
            return false;
        }
        return codigo.equals(((Placa) o).codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }

    @Override
    public String toString() {
        return codigo;
    }
}
