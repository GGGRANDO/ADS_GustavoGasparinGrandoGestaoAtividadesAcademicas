package ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.controller;

import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.facade.AlunoFacade;
import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.facade.AtividadeFacade;
import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.facade.DisciplinaFacade;
import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.facade.NotaFacade;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import java.io.Serializable;

@Named
@RequestScoped
public class DashboardBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @EJB
    private AlunoFacade alunoFacade;

    @EJB
    private DisciplinaFacade disciplinaFacade;

    @EJB
    private AtividadeFacade atividadeFacade;

    @EJB
    private NotaFacade notaFacade;

    public int getTotalAlunos() {
        return alunoFacade.count();
    }

    public int getTotalDisciplinas() {
        return disciplinaFacade.count();
    }

    public int getTotalAtividades() {
        return atividadeFacade.count();
    }

    public int getTotalNotas() {
        return notaFacade.count();
    }

    public double getMediaGeral() {
        return notaFacade.getMediaGeral();
    }

    public long getTotalAprovados() {
        return notaFacade.countAprovados();
    }

    public long getTotalReprovados() {
        return notaFacade.countReprovados();
    }
}

