package ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.facade;

import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.entity.Atividade;
import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.entity.TipoAtividade;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.util.List;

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

    public List<Atividade> findByDisciplina(Long disciplinaId) {
        TypedQuery<Atividade> q = em.createQuery(
                "SELECT a FROM Atividade a WHERE a.disciplina.id = :disciplinaId ORDER BY a.titulo",
                Atividade.class);
        q.setParameter("disciplinaId", disciplinaId);
        return q.getResultList();
    }

    public List<Atividade> findByTipo(TipoAtividade tipo) {
        TypedQuery<Atividade> q = em.createQuery(
                "SELECT a FROM Atividade a WHERE a.tipo = :tipo ORDER BY a.titulo",
                Atividade.class);
        q.setParameter("tipo", tipo);
        return q.getResultList();
    }
}
