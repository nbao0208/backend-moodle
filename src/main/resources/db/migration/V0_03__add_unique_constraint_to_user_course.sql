DO
$$
    BEGIN
        ALTER TABLE "ms_user_course"
            ADD CONSTRAINT user_course_unique UNIQUE (user_id, course_id);
    END
$$