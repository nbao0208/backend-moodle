DO
$$
    BEGIN
        ALTER TABLE "ms_user_course"
            DROP CONSTRAINT user_course_unique;
    END
$$