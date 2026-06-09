package ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.facade;

import ADS_GustavoGasparinGrandoGestaoAtividadesAcademicas.entity.Aluno;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.util.List;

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

    public Aluno findByMatricula(String matricula) {
        TypedQuery<Aluno> q = em.createQuery(
                "SELECT a FROM Aluno a WHERE a.matricula = :matricula", Aluno.class);
        q.setParameter("matricula", matricula);
        List<Aluno> result = q.getResultList();
        return result.isEmpty() ? null : result.get(0);
    }

    public List<Aluno> findByNome(String nome) {
        TypedQuery<Aluno> q = em.createQuery(
                "SELECT a FROM Aluno a WHERE LOWER(a.nome) LIKE LOWER(:nome) ORDER BY a.nome", Aluno.class);
        q.setParameter("nome", "%" + nome + "%");
        return q.getResultList();
    }
}
