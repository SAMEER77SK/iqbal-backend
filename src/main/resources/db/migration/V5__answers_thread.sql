-- Purani answer table (ek sawal = ek jawab) ki jagah nayi table
CREATE TABLE answer_v2 (
    id               BIGINT AUTO_INCREMENT PRIMARY KEY,
    question_id      BIGINT      NOT NULL,
    parent_answer_id BIGINT      NULL,
    reader_name      VARCHAR(50) NOT NULL,
    text             TEXT        NOT NULL,
    is_admin         BOOLEAN     NOT NULL DEFAULT FALSE,
    report_count     INT         NOT NULL DEFAULT 0,
    created_at       DATETIME    NOT NULL,
    INDEX idx_answer_question (question_id),
    CONSTRAINT fk_answer_v2_question FOREIGN KEY (question_id)
        REFERENCES question (id) ON DELETE CASCADE
) DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_unicode_ci;

-- Purane test jawab admin ke answer ban jayenge
INSERT INTO answer_v2 (question_id, parent_answer_id, reader_name, text, is_admin, report_count, created_at)
SELECT question_id, NULL, 'Admin', text, TRUE, 0, created_at FROM answer;

DROP TABLE answer;
RENAME TABLE answer_v2 TO answer;