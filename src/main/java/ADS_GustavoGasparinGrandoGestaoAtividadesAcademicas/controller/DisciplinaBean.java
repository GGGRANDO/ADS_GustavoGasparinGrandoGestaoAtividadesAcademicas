package ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.controller;

import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.entity.Disciplina;
import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.facade.DisciplinaFacade;
import jakarta.ejb.EJB;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class DisciplinaBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @EJB
    private DisciplinaFacade facade;

    private Disciplina disciplina = new Disciplina();
    private List<Disciplina> disciplinas;

    public void salvar() {
        try {
            if (disciplina.getId() == null) {
                facade.create(disciplina);
                addMensagem("Disciplina cadastrada com sucesso!");
            } else {
                facade.edit(disciplina);
                addMensagem("Disciplina atualizada com sucesso!");
            }
            novo();
            disciplinas = null;
        } catch (Exception e) {
            addErro("Erro ao salvar disciplina: " + e.getMessage());
        }
    }

    public void preparar(Disciplina d) {
        this.disciplina = d;
    }

    public void excluir(Disciplina d) {
        try {
            facade.remove(d);
            disciplinas = null;
            addMensagem("Disciplina removida com sucesso!");
        } catch (Exception e) {
            addErro("Erro ao remover disciplina: " + e.getMessage());
        }
    }

    public void novo() {
        disciplina = new Disciplina();
    }

    public List<Disciplina> getDisciplinas() {
        if (disciplinas == null) {
            disciplinas = facade.findAll();
        }
        return disciplinas;
    }

    public Disciplina getDisciplina() { return disciplina; }
    public void setDisciplina(Disciplina disciplina) { this.disciplina = disciplina; }

    private void addMensagem(String msg) {
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO, "Sucesso", msg));
    }

    private void addErro(String msg) {
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro", msg));
    }
}
