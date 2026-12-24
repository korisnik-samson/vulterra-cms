package com.citrixgate.vulterracms.product;


import com.citrixgate.vulterracms.client.ClientRepository;
import com.citrixgate.vulterracms.common.ConflictException;
import com.citrixgate.vulterracms.common.NotFoundException;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProductService {

    private final ProductRepository productRepository;
    private final ClientRepository clientRepository;

    public List<ProductResponse> listProducts() {
        // TODO: Remove search for published products only once we have a way to manage draft products in the admin panel.

        return productRepository.findAllByOrderByUpdatedAtDesc()
                .stream()
                .map(ProductResponse::from)
                .toList();
    }

    public ProductResponse getProductById(UUID id) {
        return ProductResponse.from(find(id));
    }

    @Transactional
    public ProductResponse createProduct(@NonNull ProductRequest req) {
        requireFreeSlug(req.slug());

        Product product = new Product();
        apply(req, product);

        return ProductResponse.from(productRepository.saveAndFlush(product));
    }

    @Transactional
    public ProductResponse updateProduct(UUID id, @NonNull ProductRequest req) {
        Product product = find(id);

        requireVersion(product, req.version());

        if (!product.getSlug().equals(req.slug())) requireFreeSlug(req.slug());

        apply(req, product);

        return ProductResponse.from(productRepository.saveAndFlush(product));
    }

    @Transactional
    public void deleteProduct(@NotNull @Positive UUID id) {
        Product product = find(id);

        if (product.getStatus() == ProductStatus.PUBLISHED)
            throw new ConflictException("Archive the product before deleting it");
    }

    public Product find(UUID id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product not found"));
    }

    public List<PublicProductSummary> listPublished() {
        return productRepository.findByStatusOrderByPublishedAtDesc(ProductStatus.PUBLISHED)
                .stream().map(PublicProductSummary::from).toList();
    }

    public PublicProduct getPublished(String slug) {
        return productRepository.findBySlugAndStatus(slug, ProductStatus.PUBLISHED)
                .map(PublicProduct::from)
                .orElseThrow(() -> new NotFoundException("Product not found"));
    }

    @Transactional
    public ProductResponse changeStatus(UUID id, @NonNull StatusRequest req) {
        Product p = find(id);
        requireVersion(p, req.version());

        if (!p.getStatus().canMoveTo(req.status())) throw new ConflictException("Cannot move from " + p.getStatus() + " to " + req.status());

        p.setStatus(req.status());

        if (req.status() == ProductStatus.PUBLISHED && p.getPublishedAt() == null) p.setPublishedAt(Instant.now());

        return ProductResponse.from(productRepository.saveAndFlush(p));
    }

    private void requireVersion(@NonNull Product product, Integer version) {
        if (!Objects.equals(version, product.getVersion()))
            throw new ConflictException("This product was changed since you opened it. Reload and try again.");
    }

    private void requireFreeSlug(String slug) {
        if (productRepository.existsBySlug(slug)) throw new ConflictException("Slug is already in use");
    }

    private void apply(@NonNull ProductRequest req, @NonNull Product p) {
        p.setSlug(req.slug());
        p.setName(req.name());
        p.setTagline(req.tagline());
        p.setSummary(req.summary());
        p.setBody(req.body());
        p.setType(req.type());
        p.setClient(req.clientId() == null ? null : clientRepository.findById(req.clientId())
                .orElseThrow(() -> new NotFoundException("Client not found")));
        p.setFeatures(req.features() == null ? new ArrayList<>() : new ArrayList<>(req.features()));
        p.setPricingTiers(req.pricingTiers() == null ? new ArrayList<>() : new ArrayList<>(req.pricingTiers()));
        p.setSeoTitle(req.seoTitle());
        p.setSeoDescription(req.seoDescription());
    }

}
