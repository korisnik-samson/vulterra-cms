package com.citrixgate.vulterracms.product;

public enum ProductStatus {

    DRAFT, IN_REVIEW, PUBLISHED, ARCHIVED;

    public boolean canMoveTo(ProductStatus newStatus) {
        return switch (this) {
            case DRAFT -> newStatus == IN_REVIEW || newStatus == PUBLISHED || newStatus == ARCHIVED;
            case IN_REVIEW -> newStatus == DRAFT || newStatus == PUBLISHED;
            case PUBLISHED -> newStatus == DRAFT || newStatus == ARCHIVED;
            case ARCHIVED -> newStatus == ARCHIVED;
        };
    }
}
