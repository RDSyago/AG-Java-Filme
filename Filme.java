public class Filme {
    private String titulo;
    private String genero;
    private int duracao; // em minutos
    private int anoLancamento;

    public Filme() {
        this.titulo = "Sem Título";
        this.genero = "Indefinido";
        this.duracao = 0;
        this.anoLancamento = 2024;
    }

    public Filme(String titulo, String genero, int duracao, int anoLancamento) {
        setTitulo(titulo); 
        setGenero(genero);
        setDuracao(duracao);
        setAnoLancamento(anoLancamento);
    }
    public void setTitulo(String titulo) {
        if (titulo != null && !titulo.trim().isEmpty()) {
            this.titulo = titulo;
        } else {
            this.titulo = "Título Desconhecido";
        }
    }

    public void setDuracao(int duracao) {
        this.duracao = (duracao > 0) ? duracao : 0;
    }

    public void setAnoLancamento(int ano) {
        this.anoLancamento = (ano >= 1895) ? ano : 2024;
    }

    public String obterClassificacaoPorTempo() {
        if (this.duracao == 0) return "Duração não informada";
        return (this.duracao < 60) ? "Curta-metragem" : "Longa-metragem";
    }

    public boolean verificarSeEAntigo() {
        return this.anoLancamento < 2000;
    }

    @Override
    public String toString() {
        return String.format("FILME: %s [%s] | %d min (%s) | Ano: %d | Clássico: %s",
                titulo, genero, duracao, obterClassificacaoPorTempo(), 
                anoLancamento, verificarSeEAntigo() ? "Sim" : "Não");
    }

    public String getTitulo() { return titulo; }
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    public int getDuracao() { return duracao; }
    public int getAnoLancamento() { return anoLancamento; }
}