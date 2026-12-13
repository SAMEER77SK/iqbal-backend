CREATE TABLE poem (
    id   BIGINT AUTO_INCREMENT PRIMARY KEY,
    slug VARCHAR(20)  NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL
) DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_unicode_ci;

CREATE TABLE stanza (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    poem_id     BIGINT      NOT NULL,
    number      INT         NOT NULL,
    urdu        TEXT        NOT NULL,
    roman_urdu  TEXT        NOT NULL,
    translation TEXT,
    status      VARCHAR(20) NOT NULL DEFAULT 'DRAFT',
    CONSTRAINT uq_stanza_poem_number UNIQUE (poem_id, number),
    CONSTRAINT fk_stanza_poem FOREIGN KEY (poem_id) REFERENCES poem (id)
) DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_unicode_ci;

CREATE TABLE explanation (
    id        BIGINT AUTO_INCREMENT PRIMARY KEY,
    stanza_id BIGINT      NOT NULL,
    language  VARCHAR(20) NOT NULL,
    text      TEXT        NOT NULL,
    CONSTRAINT uq_explanation_stanza_lang UNIQUE (stanza_id, language),
    CONSTRAINT fk_explanation_stanza FOREIGN KEY (stanza_id) REFERENCES stanza (id)
) DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_unicode_ci;

CREATE TABLE vocabulary (
    id        BIGINT AUTO_INCREMENT PRIMARY KEY,
    stanza_id BIGINT       NOT NULL,
    word      VARCHAR(100) NOT NULL,
    meaning   VARCHAR(500) NOT NULL,
    CONSTRAINT fk_vocabulary_stanza FOREIGN KEY (stanza_id) REFERENCES stanza (id)
) DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_unicode_ci;

CREATE TABLE stanza_link (
    id               BIGINT AUTO_INCREMENT PRIMARY KEY,
    shikwa_stanza_id BIGINT      NOT NULL,
    jawab_stanza_id  BIGINT      NOT NULL,
    type             VARCHAR(20) NOT NULL,
    CONSTRAINT uq_link UNIQUE (shikwa_stanza_id, jawab_stanza_id),
    CONSTRAINT fk_link_shikwa FOREIGN KEY (shikwa_stanza_id) REFERENCES stanza (id),
    CONSTRAINT fk_link_jawab  FOREIGN KEY (jawab_stanza_id)  REFERENCES stanza (id)
) DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_unicode_ci;

CREATE TABLE question (
    id           BIGINT AUTO_INCREMENT PRIMARY KEY,
    stanza_id    BIGINT       NOT NULL,
    reader_name  VARCHAR(50)  NOT NULL,
    text         VARCHAR(500) NOT NULL,
    status       VARCHAR(20)  NOT NULL DEFAULT 'VISIBLE',
    report_count INT          NOT NULL DEFAULT 0,
    created_at   DATETIME     NOT NULL,
    CONSTRAINT fk_question_stanza FOREIGN KEY (stanza_id) REFERENCES stanza (id)
) DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_unicode_ci;

CREATE TABLE answer (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    question_id BIGINT   NOT NULL UNIQUE,
    text        TEXT     NOT NULL,
    created_at  DATETIME NOT NULL,
    CONSTRAINT fk_answer_question FOREIGN KEY (question_id) REFERENCES question (id)
) DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_unicode_ci;

CREATE TABLE admin_user (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    username      VARCHAR(50)  NOT NULL UNIQUE,
    password_hash VARCHAR(100) NOT NULL
) DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_unicode_ci;