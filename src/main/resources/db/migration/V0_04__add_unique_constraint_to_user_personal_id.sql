DO
$$
    BEGIN
        ALTER TABLE "ms_user"
            ADD CONSTRAINT user_personal_id_unique UNIQUE (personal_id);
    END
$$