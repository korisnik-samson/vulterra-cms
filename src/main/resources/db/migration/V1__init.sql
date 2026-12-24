create table client
(
    id             uuid primary key      default gen_random_uuid(),
    name           varchar(160) not null,
    slug           varchar(160) not null unique,
    industry       varchar(120),
    website        varchar(255),
    logo_url       varchar(255),
    public_visible boolean      not null default false,
    created_at     timestamptz  not null default now(),
    updated_at     timestamptz  not null default now()
);

create table product
(
    id              uuid primary key      default gen_random_uuid(),
    slug            varchar(160) not null unique,
    name            varchar(160) not null,
    tagline         varchar(255),
    summary         text,
    body            text,
    type            varchar(20)  not null check (type in ('VULTERRA', 'CLIENT')),
    status          varchar(20)  not null default 'DRAFT'
        check (status in ('DRAFT', 'IN_REVIEW', 'PUBLISHED', 'ARCHIVED')),
    client_id       uuid references client (id),
    features        jsonb        not null default '[]',
    pricing_tiers   jsonb        not null default '[]',
    seo_title       varchar(160),
    seo_description varchar(320),
    published_at    timestamptz,
    version         int          not null default 0,
    created_at      timestamptz  not null default now(),
    updated_at      timestamptz  not null default now(),
    constraint client_matches_type check ((type = 'CLIENT') = (client_id is not null))
);

create index idx_product_status_type on product (status, type);