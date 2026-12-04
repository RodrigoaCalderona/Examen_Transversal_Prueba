package model;

public class Adulto {
    public String fonasa;
    public int operaciones;

    public Adulto() {
    }

    public Adulto(String fonasa, int operaciones) {
        this.fonasa = fonasa;
        this.operaciones = operaciones;
    }

    public String getFonasa() {
        return fonasa;
    }

    public void setFonasa(String fonasa) {
        this.fonasa = fonasa;
    }

    public int getOperaciones() {
        return operaciones;
    }

    public void setOperaciones(int operaciones) {
        this.operaciones = operaciones;
    }

    @Override
    public String toString() {
        return "Adulto{" +
                "fonasa='" + fonasa + '\'' +
                ", operaciones=" + operaciones +
                '}';
    }
}
