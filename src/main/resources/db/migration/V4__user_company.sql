CREATE TABLE user_companies
(
    id            UUID         NOT NULL,
    company_id    UUID         NOT NULL,
    name          TEXT         NOT NULL,
    hash_password TEXT         NOT NULL,
    email         TEXT         NOT NULL,
    phone         VARCHAR(13)  NOT NULL,
    cpf           VARCHAR(11)  NOT NULL,
    role          VARCHAR(255) NOT NULL,
    CONSTRAINT pk_user_companies PRIMARY KEY (id)
);

ALTER TABLE user_companies
    ADD CONSTRAINT uc_user_companies_cpf UNIQUE (cpf);

ALTER TABLE user_companies
    ADD CONSTRAINT uc_user_companies_email UNIQUE (email);

ALTER TABLE user_companies
    ADD CONSTRAINT FK_USER_COMPANIES_ON_COMPANY FOREIGN KEY (company_id) REFERENCES companies (id);