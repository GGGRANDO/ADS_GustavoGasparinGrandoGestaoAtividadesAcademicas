package ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.controller;

import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.entity.Disciplina;
import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.facade.DisciplinaFacade;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.inject.Named;

@Named
@RequestScoped
public class DisciplinaConverter implements Converter<Disciplina> {

    @EJB
    private DisciplinaFacade facade;

    @Override
    public Disciplina getAsObject(FacesContext context, UIComponent component, String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        return facade.find(Long.parseLong(value));
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Disciplina object) {
        if (object == null || object.getId() == null) {
            return "";
        }
        return object.getId().toString();
    }
}
