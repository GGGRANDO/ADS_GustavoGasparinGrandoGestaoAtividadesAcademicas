package ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.controller;

import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.entity.Aluno;
import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.facade.AlunoFacade;
import jakarta.ejb.EJB;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class AlunoBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @EJB
    private AlunoFacade facade;

    private Aluno aluno = new Aluno();
    private List<Aluno> alunos;

    public void salvar() {
        try {
            if (aluno.getId() == null) {
                facade.create(aluno);
                addMensagem("Aluno cadastrado com sucesso!");
            } else {
                facade.edit(aluno);
                addMensagem("Aluno atualizado com sucesso!");
            }
            novo();
            alunos = null;
        } catch (Exception e) {
            addErro("Erro ao salvar aluno: " + e.getMessage());
        }
    }

    public void preparar(Aluno a) {
        this.aluno = a;
    }

    public void excluir(Aluno a) {
        try {
            facade.remove(a);
            alunos = null;
            addMensagem("Aluno removido com sucesso!");
        } catch (Exception e) {
            addErro("Erro ao remover aluno: " + e.getMessage());
        }
    }

    public void novo() {
        aluno = new Aluno();
    }

    public List<Aluno> getAlunos() {
        if (alunos == null) {
            alunos = facade.findAll();
        }
        return alunos;
    }

    public Aluno getAluno() { return aluno; }
    public void setAluno(Aluno aluno) { this.aluno = aluno; }

    private void addMensagem(String msg) {
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO, "Sucesso", msg));
    }

    private void addErro(String msg) {
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro", msg));
    }
}
