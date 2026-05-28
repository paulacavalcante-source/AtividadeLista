package main;

public class Professor extends Usuario {
    
    private long siap;
    private int cargaHoraria;

    public long getSiap() {
        return siap;
    }

    public void setSiap(long siap) {
        this.siap = siap;
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    @Override
    public String toString() {
        return super.toString() +
               ", SIAP: " + siap +
               ", Carga Horária: " + cargaHoraria;
    }
}