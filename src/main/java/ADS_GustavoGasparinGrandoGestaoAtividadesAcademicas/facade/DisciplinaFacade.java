package ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.facade;

import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.entity.Disciplina;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class DisciplinaFacade extends AbstractFacade<Disciplina> {

    @PersistenceContext(unitName = "ProjetojfprimefacesPU")
    private EntityManager em;

    public DisciplinaFacade() {
        super(Disciplina.class);
    }

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }
}
