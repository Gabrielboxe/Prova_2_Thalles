import java.util.List;
import java.util.Map;

public class SistemaAtendimento {
    private Map<String, ISetor> setores;
    private List<String> logHistorico;

    public SistemaAtendimento(Map<String, ISetor> setores, List<String> logHistorico) {
        this.setores = setores;
        this.logHistorico = logHistorico;
    }

    private void inicializarSetores(){
        setores.put("Suporte", new SetorSuporte());
        setores.put("Laboratorio", new SetorProjetos());
        setores.put("Secretaria", new SetorSecretaria());
    }

    public void processarEntrada(String chaveSetor, String nome, Integer prioridade){
        ISetor setor = setores.get(chaveSetor.toLowerCase());
        if (setor == null) {
            System.out.println("Erro: setor '" + chaveSetor + "' não existe.");
            return;
        }
        if (setor instanceof SetorSecretaria && prioridade == null) {
            System.out.println("Erro: secretaria exige prioridade.");
            return;
        }
        setor.registrar(new Usuario(nome, prioridade, 0));
    }

    public void realizarAtendimento(String chaveSetor) {
        ISetor setor = setores.get(chaveSetor.toLowerCase());


        // foi o maximo que consegui fazer com o tempo, agradeço se deixar a mao leve na correção



    }
}
