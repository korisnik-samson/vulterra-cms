package com.citrixgate.vulterracms.client;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface ClientRepository extends JpaRepository<Client, UUID> {
    boolean existsBySlug(String slug);

    List<Client> findALlByOrderByNameAsc();

    List<Client> findALlByOrderByNameDesc();

    @Query("select count(product) from Product product where product.client.id = :clientId")
    boolean hasProducts(@Param("clientId") UUID clientId);
}
