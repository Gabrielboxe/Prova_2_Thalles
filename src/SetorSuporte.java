import java.util.LinkedList;
import java.util.Queue;

public class SetorSuporte implements ISetor{
    private Queue<Usuario> fila = new LinkedList<>();

    @Override
    public void registrar(Usuario u) {
        fila.offer(u);
        System.out.println("[SUPORTE] Entrou: " + u);
    }

    @Override
    public Usuario atender() {
        return fila.poll();
    }

    @Override
    public String getNomeSetor() {
        return "Central de Suporte";
    }

    @Override
    public void imprimirEstado() {
        System.out.println("Fila de Suporte: " + fila);
    }
}
