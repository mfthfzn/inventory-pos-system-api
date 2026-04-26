package io.github.mfthfzn.repository;

import io.github.mfthfzn.entity.Brand;
import io.github.mfthfzn.util.JpaUtil;
import jakarta.persistence.*;
import lombok.extern.slf4j.Slf4j;

import java.util.Optional;

@Slf4j
public class BrandRepositoryImpl implements BrandRepository {

  private final EntityManagerFactory entityManagerFactory = JpaUtil.getEntityManagerFactory();

  @Override
  public void insert(Brand brand) {
    EntityManager entityManager = entityManagerFactory.createEntityManager();
    EntityTransaction transaction = entityManager.getTransaction();
    try {
      transaction.begin();
      entityManager.persist(brand);
      transaction.commit();
    } catch (Exception exception) {
      if (transaction.isActive()) transaction.rollback();
      log.error(exception.getMessage());
      throw new PersistenceException(exception.getMessage());
    } finally {
      entityManager.close();
    }
  }

  @Override
  public Optional<Brand> findByName(String name) {
    EntityManager entityManager = entityManagerFactory.createEntityManager();
    EntityTransaction transaction = entityManager.getTransaction();

    try {
      transaction.begin();
      TypedQuery<Brand> namedQuery = entityManager.createNamedQuery("SELECT b FROM Brand b WHERE b.name = :name", Brand.class)
              .setParameter("name", name);

      Brand singleResult = namedQuery.getSingleResult();
      transaction.commit();

      return Optional.ofNullable(singleResult);
    } catch (Exception exception) {
      if (transaction.isActive()) transaction.rollback();
      log.error(exception.getMessage());
      throw new PersistenceException(exception.getMessage());
    } finally {
      entityManager.close();
    }
  }

  @Override
  public void removeById(Integer id) {
    EntityManager entityManager = entityManagerFactory.createEntityManager();
    EntityTransaction transaction = entityManager.getTransaction();

    try {
      transaction.begin();
      entityManager.createQuery("DELETE FROM Brand b WHERE b.id = :id")
              .setParameter("id", id)
              .executeUpdate();
      transaction.commit();
    } catch (Exception exception) {
      if (transaction.isActive()) transaction.rollback();
      log.error(exception.getMessage());
      throw new PersistenceException(exception.getMessage());
    } finally {
      entityManager.close();
    }
  }
}
