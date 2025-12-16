package com.thanglong.project.infrastructure.repository;

import com.thanglong.project.infrastructure.Entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookJpaRepository extends JpaRepository<Book, Integer>, JpaSpecificationExecutor<Book> {

    Optional<Book> findByTitle(String title);
    List<Book> findAllByIdIn(List<Integer> ids);
    List<Book> findAllByBrandId(Integer brandId);

}