DO
$$
    BEGIN
        INSERT INTO "ms_role" ("id", "role", "created_at", "modified_at", "created_by", "modified_by", "is_deleted")
        VALUES (gen_random_uuid(), 'USER', NOW(), NOW(), '11111111-1111-1111-1111-111111111111',
                '11111111-1111-1111-1111-111111111111', false),
               (gen_random_uuid(), 'TEACHER', NOW(), NOW(), '11111111-1111-1111-1111-111111111111',
                '11111111-1111-1111-1111-111111111111', false),
               (gen_random_uuid(), 'ADMIN', NOW(), NOW(), '11111111-1111-1111-1111-111111111111',
                '11111111-1111-1111-1111-111111111111', false);
    END
$$