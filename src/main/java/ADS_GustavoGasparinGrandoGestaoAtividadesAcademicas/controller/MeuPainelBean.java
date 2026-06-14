package ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.controller;

import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.entity.Aluno;
import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.entity.Nota;
import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.facade.AlunoFacade;
import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.facade.NotaFacade;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class MeuPainelBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @EJB
    private AlunoFacade alunoFacade;

    @EJB
    private NotaFacade notaFacade;

    private Aluno aluno;
    private List<Nota> notas;

    @PostConstruct
    public void init() {
        Object alunoIdObj = FacesContext.getCurrentInstance()
                .getExternalContext().getSessionMap().get("alunoId");
        if (alunoIdObj instanceof Long) {
            aluno = alunoFacade.find((Long) alunoIdObj);
            if (aluno != null) {
                notas = notaFacade.findByAluno(aluno);
            }
        }
    }

    public double getMedia() {
        if (notas == null || notas.isEmpty()) return 0.0;
        return notas.stream()
                .mapToDouble(n -> n.getValor() != null ? n.getValor() : 0.0)
                .average().orElse(0.0);
    }

    public long getAprovadas() {
        if (notas == null) return 0;
        return notas.stream().filter(n -> n.getValor() != null && n.getValor() >= 6).count();
    }

    public long getReprovadas() {
        if (notas == null) return 0;
        return notas.stream().filter(n -> n.getValor() != null && n.getValor() < 6).count();
    }

    public Aluno getAluno() { return aluno; }
    public List<Nota> getNotas() { return notas; }
}
