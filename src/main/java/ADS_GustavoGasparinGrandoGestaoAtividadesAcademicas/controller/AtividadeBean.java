package ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.controller;

import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.entity.Atividade;
import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.entity.Disciplina;
import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.entity.TipoAtividade;
import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.facade.AtividadeFacade;
import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.facade.DisciplinaFacade;
import jakarta.ejb.EJB;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

@Named
@ViewScoped
public class AtividadeBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @EJB
    private AtividadeFacade facade;

    @EJB
    private DisciplinaFacade disciplinaFacade;

    private Atividade atividade = new Atividade();
    private List<Atividade> atividades;
    private List<Disciplina> disciplinas;

    public void salvar() {
        try {
            if (atividade.getId() == null) {
                facade.create(atividade);
                addMensagem("Atividade cadastrada com sucesso!");
            } else {
                facade.edit(atividade);
                addMensagem("Atividade atualizada com sucesso!");
            }
            novo();
            atividades = null;
        } catch (Exception e) {
            addErro("Erro ao salvar atividade: " + e.getMessage());
        }
    }

    public void preparar(Atividade a) {
        this.atividade = a;
    }

    public void excluir(Atividade a) {
        try {
            facade.remove(a);
            atividades = null;
            addMensagem("Atividade removida com sucesso!");
        } catch (Exception e) {
            addErro("Erro ao remover atividade: " + e.getMessage());
        }
    }

    public void novo() {
        atividade = new Atividade();
    }

    public List<Atividade> getAtividades() {
        if (atividades == null) {
            atividades = facade.findAll();
        }
        return atividades;
    }

    public List<Disciplina> getDisciplinas() {
        if (disciplinas == null) {
            disciplinas = disciplinaFacade.findAll();
        }
        return disciplinas;
    }

    public List<TipoAtividade> getTipos() {
        return Arrays.asList(TipoAtividade.values());
    }

    public Atividade getAtividade() { return atividade; }
    public void setAtividade(Atividade atividade) { this.atividade = atividade; }

    private void addMensagem(String msg) {
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO, "Sucesso", msg));
    }

    private void addErro(String msg) {
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro", msg));
    }
}
