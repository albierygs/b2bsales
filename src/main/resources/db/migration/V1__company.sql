CREATE TABLE companies
(
    id            UUID        NOT NULL,
    trade_name    TEXT        NOT NULL,
    legal_name    TEXT        NOT NULL,
    cnpj          VARCHAR(14) NOT NULL,
    email         TEXT        NOT NULL,
    legal_nature  TEXT        NOT NULL,
    main_activity TEXT        NOT NULL,
    created_at    TIMESTAMP WITHOUT TIME ZONE,
    updated_at    TIMESTAMP WITHOUT TIME ZONE,
    CONSTRAINT pk_companies PRIMARY KEY (id)
);

CREATE TABLE company_profiles
(
    company_id    UUID        NOT NULL,
    logo_url      TEXT,
    phone         VARCHAR(13) NOT NULL,
    description   TEXT        NOT NULL,
    instagram_url TEXT,
    linkedin_url  TEXT,
    created_at    TIMESTAMP WITHOUT TIME ZONE,
    updated_at    TIMESTAMP WITHOUT TIME ZONE,
    CONSTRAINT pk_company_profiles PRIMARY KEY (company_id)
);

CREATE TYPE company_role AS ENUM ('BUYER', 'SELLER');

CREATE TABLE company_roles
(
    company_id UUID         NOT NULL,
    role       company_role NOT NULL,

    PRIMARY KEY (company_id, role)
);

ALTER TABLE companies
    ADD CONSTRAINT uc_companies_cnpj UNIQUE (cnpj);

ALTER TABLE companies
    ADD CONSTRAINT uc_companies_email UNIQUE (email);

ALTER TABLE company_profiles
    ADD CONSTRAINT FK_COMPANY_PROFILES_ON_COMPANY FOREIGN KEY (company_id) REFERENCES companies (id);

ALTER TABLE company_roles
    ADD CONSTRAINT fk_company_roles_on_company_entity FOREIGN KEY (company_id) REFERENCES companies (id);