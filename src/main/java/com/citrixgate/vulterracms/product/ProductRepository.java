package com.citrixgate.vulterracms.product;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {

    boolean existsBySlug(String slug);

    @EntityGraph(attributePaths = "client")
    Optional<Product> findBySlugAndStatus(String slug, ProductStatus status);

    @EntityGraph(attributePaths = "client")
    List<Product> findByStatusOrderByPublishedAtDesc(ProductStatus status);

    @EntityGraph(attributePaths = "client")
    List<Product> findAllByOrderByUpdatedAtDesc();

}