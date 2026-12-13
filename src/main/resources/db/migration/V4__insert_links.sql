INSERT INTO stanza_link (shikwa_stanza_id, jawab_stanza_id, type)
SELECT s.id, j.id, 'DIRECT'
FROM (
    SELECT 1 AS sn, 1 AS jn UNION ALL SELECT 1, 2  UNION ALL SELECT 1, 5
    UNION ALL SELECT 2, 3   UNION ALL SELECT 2, 4
    UNION ALL SELECT 13, 11 UNION ALL SELECT 15, 17 UNION ALL SELECT 15, 29
    UNION ALL SELECT 16, 12 UNION ALL SELECT 17, 20 UNION ALL SELECT 21, 16
    UNION ALL SELECT 22, 8  UNION ALL SELECT 24, 24 UNION ALL SELECT 31, 28
) pairs
JOIN stanza s ON s.number = pairs.sn
    AND s.poem_id = (SELECT id FROM poem WHERE slug = 'shikwa')
JOIN stanza j ON j.number = pairs.jn
    AND j.poem_id = (SELECT id FROM poem WHERE slug = 'jawab');