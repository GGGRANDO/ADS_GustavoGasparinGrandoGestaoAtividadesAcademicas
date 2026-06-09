package ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.controller;

import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.entity.Aluno;
import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.entity.Atividade;
import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.entity.Nota;
import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.facade.AlunoFacade;
import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.facade.AtividadeFacade;
import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.facade.NotaFacade;
import jakarta.ejb.EJB;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class NotaBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @EJB
    private NotaFacade facade;

    @EJB
    private AlunoFacade alunoFacade;

    @EJB
    private AtividadeFacade atividadeFacade;

    private Nota nota = new Nota();
    private List<Nota> notas;
    private List<Aluno> alunos;
    private List<Atividade> atividades;

    public void salvar() {
        try {
            if (nota.getId() == null) {
                if (nota.getAluno() != null && nota.getAtividade() != null
                        && facade.existsByAlunoAndAtividade(
                                nota.getAluno().getId(), nota.getAtividade().getId())) {
                    addErro("Já existe uma nota para este aluno nesta atividade.");
                    return;
                }
                facade.create(nota);
                addMensagem("Nota lançada com sucesso!");
            } else {
                facade.edit(nota);
                addMensagem("Nota atualizada com sucesso!");
            }
            novo();
            notas = null;
        } catch (Exception e) {
            addErro("Erro ao salvar nota: " + e.getMessage());
        }
    }

    public void preparar(Nota n) {
        this.nota = n;
    }

    public void excluir(Nota n) {
        try {
            facade.remove(n);
            notas = null;
            addMensagem("Nota removida com sucesso!");
        } catch (Exception e) {
            addErro("Erro ao remover nota: " + e.getMessage());
        }
    }

    public void novo() {
        nota = new Nota();
    }

    public List<Nota> getNotas() {
        if (notas == null) {
            notas = facade.findAll();
        }
        return notas;
    }

    public List<Aluno> getAlunos() {
        if (alunos == null) {
            alunos = alunoFacade.findAll();
        }
        return alunos;
    }

    public List<Atividade> getAtividades() {
        if (atividades == null) {
            atividades = atividadeFacade.findAll();
        }
        return atividades;
    }

    public Nota getNota() { return nota; }
    public void setNota(Nota nota) { this.nota = nota; }

    private void addMensagem(String msg) {
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO, "Sucesso", msg));
    }

    private void addErro(String msg) {
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro", msg));
    }
}
