package com.citrixgate.vulterracms.client;

import com.citrixgate.vulterracms.common.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.Setter;
import lombok.AccessLevel;

@Getter @Setter
@Entity @Table(name = "client")
public class Client extends BaseEntity {

    @Column(nullable = false, length = 160)
    private String name;

    @Column(nullable = false, unique = true, length = 160)
    private String slug;

    @Column(length = 120)
    private String industry;

    private String website;

    private String logoUrl;

    @Column(nullable = false)
    private boolean publicVisible = false;

    @Version
    @Setter(AccessLevel.NONE)
    private int version;
}
