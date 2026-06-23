package org.ats.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import lombok.RequiredArgsConstructor;
import org.ats.entities.Department;
import org.ats.utils.DbContext;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class DepartmentDaoImpl implements DepartmentDao {
    private EntityManager entityManager;

    @Override
    public List<Department> getDepartment() {
        entityManager = DbContext.getEntityManager();
        try (Session session = entityManager.unwrap(Session.class)) {
            TypedQuery<Department> query = session.createQuery("SELECT d FROM Department d", Department.class);
            return query.getResultList();
        }
    }

    @Override
    public Department createDepartment(Department department) {
        entityManager = DbContext.getEntityManager();
        EntityTransaction entityTransaction = null;

        try {
            entityTransaction = entityManager.getTransaction();
            entityTransaction.begin();

            entityManager.persist(department);

            entityTransaction.commit();
        } catch (Exception e) {
            if (entityTransaction != null) {
                entityTransaction.rollback();
            }
            e.printStackTrace();
            throw new RuntimeException("An error occurred!");
        } finally {
            entityManager.close();
        }
        return department;
    }
}
