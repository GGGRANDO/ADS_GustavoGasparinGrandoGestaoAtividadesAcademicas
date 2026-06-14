package ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.controller;

import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.entity.Aluno;
import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.facade.AlunoFacade;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.ExternalContext;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.Map;

@Named
@SessionScoped
public class LoginBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private static final Map<String, String> STAFF = Map.of(
            "admin",      "admin123",
            "professor",  "prof123"
    );

    @EJB
    private AlunoFacade alunoFacade;

    private String username;
    private String password;
    private String usuarioLogado;
    private String role;
    private Long   alunoId;

    public String login() {
        String usuario = username == null ? null : username.trim();

        // Verifica staff (admin / professor)
        String senhaValida = STAFF.get(usuario == null ? null : usuario.toLowerCase());
        if (senhaValida != null && senhaValida.equals(password)) {
            usuarioLogado = usuario.toLowerCase();
            role = "admin".equals(usuarioLogado) ? "ADMIN" : "PROFESSOR";
            saveSession();
            clearCredentials();
            return "/pages/index.xhtml?faces-redirect=true";
        }

        // Verifica aluno: usuário = matrícula, senha = matrícula
        if (usuario != null && !usuario.isBlank()) {
            Aluno aluno = alunoFacade.findByMatricula(usuario);
            if (aluno != null && usuario.equals(password)) {
                usuarioLogado = aluno.getNome();
                role    = "ALUNO";
                alunoId = aluno.getId();
                saveSession();
                clearCredentials();
                return "/pages/meu-painel.xhtml?faces-redirect=true";
            }
        }

        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro", "Usuário ou senha inválidos."));
        return null;
    }

    private void saveSession() {
        Map<String, Object> session = FacesContext.getCurrentInstance()
                .getExternalContext().getSessionMap();
        session.put("usuarioLogado", usuarioLogado);
        session.put("role", role);
        if (alunoId != null) {
            session.put("alunoId", alunoId);
        }
    }

    private void clearCredentials() {
        username = null;
        password = null;
    }

    public String logout() {
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        usuarioLogado = null;
        role    = null;
        alunoId = null;
        return "/login.xhtml?faces-redirect=true";
    }

    public boolean isLogado() {
        if (usuarioLogado != null && !usuarioLogado.isBlank()) {
            return true;
        }
        ExternalContext ec = FacesContext.getCurrentInstance().getExternalContext();
        Object u = ec.getSessionMap().get("usuarioLogado");
        if (u instanceof String && !((String) u).isBlank()) {
            usuarioLogado = (String) u;
            Object r = ec.getSessionMap().get("role");
            if (r instanceof String) role = (String) r;
            Object a = ec.getSessionMap().get("alunoId");
            if (a instanceof Long) alunoId = (Long) a;
            return true;
        }
        return false;
    }

    public boolean isAluno() {
        return "ALUNO".equals(getRole());
    }

    public String getRole() {
        if (role == null) {
            Object r = FacesContext.getCurrentInstance().getExternalContext()
                    .getSessionMap().get("role");
            if (r instanceof String) role = (String) r;
        }
        return role;
    }

    public Long getAlunoId() {
        if (alunoId == null) {
            Object a = FacesContext.getCurrentInstance().getExternalContext()
                    .getSessionMap().get("alunoId");
            if (a instanceof Long) alunoId = (Long) a;
        }
        return alunoId;
    }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getUsuarioLogado() {
        if (usuarioLogado == null) {
            Object u = FacesContext.getCurrentInstance().getExternalContext()
                    .getSessionMap().get("usuarioLogado");
            if (u instanceof String) usuarioLogado = (String) u;
        }
        return usuarioLogado;
    }
}
