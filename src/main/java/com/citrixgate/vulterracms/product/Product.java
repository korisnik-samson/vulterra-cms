package com.citrixgate.vulterracms.product;

import com.citrixgate.vulterracms.client.Client;
import com.citrixgate.vulterracms.common.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "product")
public class Product extends BaseEntity {

    @Column(nullable = false, unique = true, length = 160)
    private String slug;

    @Column(nullable = false, length = 160)
    private String name;

    private String tagline;

    @Column(columnDefinition = "text")
    private String summary;

    @Column(columnDefinition = "text")
    private String body;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ProductType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ProductStatus status = ProductStatus.DRAFT;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id")
    private Client client;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(nullable = false)
    private List<String> features = new ArrayList<>();

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(nullable = false)
    private List<PricingTier> pricingTiers = new ArrayList<>();

    @Column(length = 160)
    private String seoTitle;

    @Column(length = 320)
    private String seoDescription;

    private Instant publishedAt;

    @Version
    @Setter(AccessLevel.NONE)
    private int version;
}