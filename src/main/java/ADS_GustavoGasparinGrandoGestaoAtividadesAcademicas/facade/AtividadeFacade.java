package ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.facade;

import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.entity.Atividade;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class AtividadeFacade extends AbstractFacade<Atividade> {

    @PersistenceContext(unitName = "ProjetojfprimefacesPU")
    private EntityManager em;

    public AtividadeFacade() {
        super(Atividade.class);
    }

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }
}
