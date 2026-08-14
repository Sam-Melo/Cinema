public class Sessao {
    private Filme filme;
    private Sala sala;
    private String horario;
    private int maxIngressos;

    public Sessao() {
    }

    public Sessao(Filme filme, Sala sala, String horario, int maxIngressos) {
        this.filme = filme;
        this.sala = sala;
        this.horario = horario;
        this.maxIngressos = maxIngressos;
    }

    public Filme getFilme() {
        return filme;
    }

    public void setFilme(Filme filme) {
        this.filme = filme;
    }

    public Sala getSala() {
        return sala;
    }

    public void setSala(Sala sala) {
        this.sala = sala;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public int getMaxIngressos() {
        return maxIngressos;
    }

    public void setMaxIngressos(int maxIngressos) {
        this.maxIngressos = maxIngressos;
    }
}