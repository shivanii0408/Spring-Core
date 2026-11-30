
package com.rays.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.springframework.stereotype.Repository;

import com.rays.dto.RoleDTO;

@Repository
public class RoleDAO {

    @PersistenceContext
    private EntityManager entityManager;

    public long add(RoleDTO dto) {
        entityManager.persist(dto);
        return dto.getId();
    }

    public void update(RoleDTO dto) {
        entityManager.merge(dto);
    }

    public void delete(long id) {
        RoleDTO dto = findByPk(id);

        if (dto != null) {
            entityManager.remove(dto);
        }
    }

    public RoleDTO findByPk(long id) {
        return entityManager.find(RoleDTO.class, id);
    }

    public RoleDTO findByUniqueKey(String attribute, Object value) {

        CriteriaBuilder builder = entityManager.getCriteriaBuilder();

        CriteriaQuery<RoleDTO> criteriaQuery =
                builder.createQuery(RoleDTO.class);

        Root<RoleDTO> root = criteriaQuery.from(RoleDTO.class);

        Predicate condition = builder.equal(root.get(attribute), value);

        criteriaQuery.where(condition);

        TypedQuery<RoleDTO> query =
                entityManager.createQuery(criteriaQuery);

        List<RoleDTO> list = query.getResultList();

        if (list.size() == 1) {
            return list.get(0);
        }

        return null;
    }

    public List<RoleDTO> list() {

        CriteriaBuilder builder = entityManager.getCriteriaBuilder();

        CriteriaQuery<RoleDTO> criteriaQuery =
                builder.createQuery(RoleDTO.class);

        Root<RoleDTO> root = criteriaQuery.from(RoleDTO.class);

        criteriaQuery.select(root);

        criteriaQuery.orderBy(builder.asc(root.get("id")));

        TypedQuery<RoleDTO> query =
                entityManager.createQuery(criteriaQuery);

        return query.getResultList();
    }
}
