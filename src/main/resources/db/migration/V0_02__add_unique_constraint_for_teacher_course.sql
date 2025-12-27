DO
$$
    BEGIN
        ALTER TABLE "ms_teacher_course"
            ADD CONSTRAINT teacher_course_unique UNIQUE (teacher_id, course_id);
    END
$$