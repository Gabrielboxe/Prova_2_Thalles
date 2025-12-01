import java.util.PriorityQueue;

public class SetorSecretaria implements ISetor{
    private PriorityQueue<Usuario> heap = new PriorityQueue<>();
    private int contadorTickets = 0;

    @Override
    public void registrar(Usuario u) {
        Usuario usuarioComTicket = new Usuario(u.getNome(), u.getPrioridade(), contadorTickets++);
        System.out.println("[SECRETARIA] Agendado: " + usuarioComTicket);

    }

    @Override
    public Usuario atender() {
        return heap.poll();
    }

    @Override
    public String getNomeSetor() {
        return "Secretaria Academica";
    }

    @Override
    public void imprimirEstado() {
        System.out.println("Secretaria Academica: " + heap);
    }
}
