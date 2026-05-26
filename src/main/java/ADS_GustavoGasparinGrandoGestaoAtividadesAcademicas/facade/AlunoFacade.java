package ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.facade;

import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.entity.Aluno;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class AlunoFacade extends AbstractFacade<Aluno> {

    @PersistenceContext(unitName = "ProjetojfprimefacesPU")
    private EntityManager em;

    public AlunoFacade() {
        super(Aluno.class);
    }

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }
}
