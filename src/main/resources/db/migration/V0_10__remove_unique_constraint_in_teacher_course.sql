DO
$$
    BEGIN
        ALTER TABLE "ms_teacher_course"
            DROP CONSTRAINT teacher_course_unique;
    END
$$