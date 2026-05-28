package main;

public class Aluno extends Usuario {
    
    private long matricula;
    private double cre;

    public long getMatricula() {
        return matricula;
    }

    public void setMatricula(long matricula) {
        this.matricula = matricula;
    }

    public double getCre() {
        return cre;
    }

    public void setCre(double cre) {
        this.cre = cre;
    }

    @Override
    public String toString() {
        return super.toString() +
               ", Matrícula: " + matricula +
               ", CRE: " + cre;
    }
}