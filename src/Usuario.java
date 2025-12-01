public class Usuario implements Comparable<Usuario> {
    private String nome;
    private Integer prioridade;
    private int ordemChegada;

    public Usuario(String nome, Integer prioridade, int ordemChegada) {
        this.nome = nome;
        this.prioridade = prioridade;
        this.ordemChegada = ordemChegada;
    }

    public String getNome() {
        return nome;
    }

    public Integer getPrioridade() {
        return prioridade;
    }

    @Override
    public String toString(){
        if (prioridade != null){
            return nome + " (prio: " + prioridade + ")";
        }
        return nome;
    }

    @Override
    public int compareTo(Usuario outro) {
        if(this.prioridade == null || outro.prioridade == null) return 0;
         int comp = this.prioridade.compareTo(outro.prioridade);
         return comp == 0 ? Integer.compare(this.ordemChegada , outro.ordemChegada) : comp;
    }
}