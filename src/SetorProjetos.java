import java.util.Stack;

public class SetorProjetos implements ISetor{
    private Stack<Usuario> pilha = new Stack<>();

    @Override
    public void registrar(Usuario u) {
        pilha.push(u);
        System.out.println("[LAB DE PROJ] Entrou: " + u);
    }

    @Override
    public Usuario atender() {
        return pilha.isEmpty() ? null : pilha.pop();
    }

    @Override
    public String getNomeSetor() {
        return "Laboratorio de Projetos";
    }

    @Override
    public void imprimirEstado() {
        System.out.println("Pilha do lab(topo a direita): " + pilha);
    }
}
