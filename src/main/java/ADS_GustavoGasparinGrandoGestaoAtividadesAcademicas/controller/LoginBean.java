package ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.controller;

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

    private static final Map<String, String> USUARIOS = Map.of(
            "admin", "admin123",
            "professor", "prof123",
            "aluno", "aluno123"
    );

    private String username;
    private String password;
    private String usuarioLogado;

    public String login() {
        String usuario = username == null ? null : username.trim().toLowerCase();
        String senhaValida = USUARIOS.get(usuario);
        if (senhaValida != null && senhaValida.equals(password)) {
            usuarioLogado = usuario;
            FacesContext.getCurrentInstance().getExternalContext().getSessionMap().put("usuarioLogado", usuarioLogado);
            username = null;
            password = null;
            return "/pages/index.xhtml?faces-redirect=true";
        }

        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro", "Usuário ou senha inválidos."));
        return null;
    }

    public String logout() {
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "/login.xhtml?faces-redirect=true";
    }

    public boolean isLogado() {
        if (usuarioLogado != null && !usuarioLogado.isBlank()) {
            return true;
        }

        ExternalContext ec = FacesContext.getCurrentInstance().getExternalContext();
        Object usuarioSessao = ec.getSessionMap().get("usuarioLogado");
        if (usuarioSessao instanceof String) {
            String usuario = (String) usuarioSessao;
            if (!usuario.isBlank()) {
                usuarioLogado = usuario;
                return true;
            }
        }

        return false;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUsuarioLogado() {
        if (usuarioLogado == null) {
            Object usuarioSessao = FacesContext.getCurrentInstance().getExternalContext().getSessionMap().get("usuarioLogado");
            if (usuarioSessao instanceof String) {
                usuarioLogado = (String) usuarioSessao;
            }
        }
        return usuarioLogado;
    }
}