package ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.facade;

import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.entity.Aluno;
import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.entity.Nota;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.util.List;

@Stateless
public class NotaFacade extends AbstractFacade<Nota> {

    @PersistenceContext(unitName = "ProjetojfprimefacesPU")
    private EntityManager em;

    public NotaFacade() {
        super(Nota.class);
    }

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public List<Nota> findByAluno(Aluno aluno) {
        TypedQuery<Nota> q = em.createQuery(
                "SELECT n FROM Nota n WHERE n.aluno = :aluno ORDER BY n.atividade.titulo",
                Nota.class);
        q.setParameter("aluno", aluno);
        return q.getResultList();
    }

    public boolean existsByAlunoAndAtividade(Long alunoId, Long atividadeId) {
        TypedQuery<Long> q = em.createQuery(
                "SELECT COUNT(n) FROM Nota n WHERE n.aluno.id = :alunoId AND n.atividade.id = :atividadeId",
                Long.class);
        q.setParameter("alunoId", alunoId);
        q.setParameter("atividadeId", atividadeId);
        return q.getSingleResult() > 0;
    }

    public double getMediaGeral() {
        TypedQuery<Double> q = em.createQuery(
                "SELECT AVG(n.valor) FROM Nota n", Double.class);
        Double result = q.getSingleResult();
        return result != null ? result : 0.0;
    }

    public long countAprovados() {
        TypedQuery<Long> q = em.createQuery(
                "SELECT COUNT(n) FROM Nota n WHERE n.valor >= 6", Long.class);
        return q.getSingleResult();
    }

    public long countReprovados() {
        TypedQuery<Long> q = em.createQuery(
                "SELECT COUNT(n) FROM Nota n WHERE n.valor < 6", Long.class);
        return q.getSingleResult();
    }
}
