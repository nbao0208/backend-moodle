DO
$$
    BEGIN
        ALTER TABLE "ms_course"
            ADD COLUMN studying_students INTEGER DEFAULT 0;
    END
$$