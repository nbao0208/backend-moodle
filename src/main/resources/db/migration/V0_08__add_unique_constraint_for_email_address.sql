DO
$$
    BEGIN
        ALTER TABLE "ms_user"
            ADD CONSTRAINT user_email_address_unique UNIQUE (email_address);
    END
$$