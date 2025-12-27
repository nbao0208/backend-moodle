DO
$$
    BEGIN
        CREATE TYPE role AS ENUM ('USER', 'TEACHER', 'ADMIN');
        CREATE TYPE course_status AS ENUM ('IN_PROGRESS', 'FINISHED');
        CREATE TYPE exam_status AS ENUM ('IN_PROGRESS', 'SUBMITTED', 'GRADED');
        CREATE TYPE question_type AS ENUM ('ESSAY', 'SINGLE_CHOICE', 'MULTIPLE_CHOICE', 'FILES');

        CREATE TABLE "ms_user"
        (
            "id"            uuid PRIMARY KEY NOT NULL,
            "personal_id"   text             NOT NULL,
            "full_name"     text             NOT NULL,
            "email_address" text             NOT NULL,
            "country"       varchar(50)      NOT NULL,
            "city"          varchar(100)     NOT NULL,
            "created_at"    timestamp        NOT NULL,
            "modified_at"   timestamp        NOT NULL,
            "created_by"    uuid             NOT NULL,
            "modified_by"   uuid             NOT NULL,
            "is_deleted"    bool             NOT NULL
        );

        CREATE TABLE "ms_user_account"
        (
            "id"            uuid PRIMARY KEY NOT NULL,
            "user_id"       uuid UNIQUE      NOT NULL,
            "username"      text UNIQUE      NOT NULL,
            "hash_password" text             NOT NULL,
            "created_at"    timestamp        NOT NULL,
            "modified_at"   timestamp        NOT NULL,
            "created_by"    uuid             NOT NULL,
            "modified_by"   uuid             NOT NULL,
            "is_deleted"    bool             NOT NULL
        );

        CREATE TABLE "ms_role"
        (
            "id"          uuid PRIMARY KEY NOT NULL,
            "role"        role             NOT NULL,
            "created_at"  timestamp        NOT NULL,
            "modified_at" timestamp        NOT NULL,
            "created_by"  uuid             NOT NULL,
            "modified_by" uuid             NOT NULL,
            "is_deleted"  bool             NOT NULL
        );

        CREATE TABLE "ms_user_role"
        (
            "id"          uuid PRIMARY KEY NOT NULL,
            "user_id"     uuid             NOT NULL,
            "role_id"     uuid             NOT NULL,
            "created_at"  timestamp        NOT NULL,
            "modified_at" timestamp        NOT NULL,
            "created_by"  uuid             NOT NULL,
            "modified_by" uuid             NOT NULL,
            "is_deleted"  bool             NOT NULL
        );

        CREATE TABLE "ms_course"
        (
            "id"           uuid PRIMARY KEY NOT NULL,
            "name"         text             NOT NULL,
            "max_students" int              NOT NULL,
            "created_at"   timestamp        NOT NULL,
            "modified_at"  timestamp        NOT NULL,
            "created_by"   uuid             NOT NULL,
            "modified_by"  uuid             NOT NULL,
            "is_deleted"   bool             NOT NULL
        );

        CREATE TABLE "ms_user_course"
        (
            "id"          uuid PRIMARY KEY NOT NULL,
            "user_id"     uuid             NOT NULL,
            "course_id"   uuid             NOT NULL,
            "final_grade" float,
            "status"      course_status    NOT NULL,
            "created_at"  timestamp        NOT NULL,
            "modified_at" timestamp        NOT NULL,
            "created_by"  uuid             NOT NULL,
            "modified_by" uuid             NOT NULL,
            "is_deleted"  bool             NOT NULL
        );

        CREATE TABLE "ms_teacher_course"
        (
            "id"          uuid PRIMARY KEY NOT NULL,
            "teacher_id"  uuid             NOT NULL,
            "course_id"   uuid             NOT NULL,
            "created_at"  timestamp        NOT NULL,
            "modified_at" timestamp        NOT NULL,
            "created_by"  uuid             NOT NULL,
            "modified_by" uuid             NOT NULL,
            "is_deleted"  bool             NOT NULL
        );

        CREATE TABLE "ms_part"
        (
            "id"          uuid PRIMARY KEY NOT NULL,
            "course_id"   uuid             NOT NULL,
            "name"        text             NOT NULL,
            "description" text,
            "created_at"  timestamp        NOT NULL,
            "modified_at" timestamp        NOT NULL,
            "created_by"  uuid             NOT NULL,
            "modified_by" uuid             NOT NULL,
            "is_deleted"  bool             NOT NULL
        );

        CREATE TABLE "ms_document"
        (
            "id"          uuid PRIMARY KEY NOT NULL,
            "part_id"     uuid             NOT NULL,
            "description" text,
            "name"        text             NOT NULL,
            "created_at"  timestamp        NOT NULL,
            "modified_at" timestamp        NOT NULL,
            "created_by"  uuid             NOT NULL,
            "modified_by" uuid             NOT NULL,
            "is_deleted"  bool             NOT NULL
        );

        CREATE TABLE "ms_exam"
        (
            "id"           uuid PRIMARY KEY NOT NULL,
            "part_id"      uuid             NOT NULL,
            "teacher_id"   uuid             NOT NULL,
            "title"        text             NOT NULL,
            "description"  text,
            "begin_date"   timestamp,
            "end_date"     timestamp,
            "time_limit"   int              NOT NULL,
            "is_published" bool             NOT NULL,
            "is_homework"  bool             NOT NULL,
            "total_score"  float            NOT NULL,
            "created_at"   timestamp        NOT NULL,
            "modified_at"  timestamp        NOT NULL,
            "created_by"   uuid             NOT NULL,
            "modified_by"  uuid             NOT NULL,
            "is_deleted"   bool             NOT NULL
        );

        CREATE TABLE "ms_exam_attempts"
        (
            "id"              uuid PRIMARY KEY NOT NULL,
            "student_id"      uuid             NOT NULL,
            "exam_id"         uuid             NOT NULL,
            "final_score"     float            NOT NULL,
            "start_at"        timestamp        NOT NULL,
            "submitted_at"    timestamp        NOT NULL,
            "status"          exam_status      NOT NULL,
            "teacher_comment" text,
            "created_at"      timestamp        NOT NULL,
            "modified_at"     timestamp        NOT NULL,
            "created_by"      uuid             NOT NULL,
            "modified_by"     uuid             NOT NULL,
            "is_deleted"      bool             NOT NULL
        );

        CREATE TABLE "ms_question"
        (
            "id"            uuid PRIMARY KEY NOT NULL,
            "exam_id"       uuid             NOT NULL,
            "title"         text             NOT NULL,
            "description"   text             NOT NULL,
            "question_type" question_type    NOT NULL,
            "score"         float            NOT NULL,
            "created_at"    timestamp        NOT NULL,
            "modified_at"   timestamp        NOT NULL,
            "created_by"    uuid             NOT NULL,
            "modified_by"   uuid             NOT NULL,
            "is_deleted"    bool             NOT NULL
        );

        CREATE TABLE "ms_answer"
        (
            "id"          uuid PRIMARY KEY NOT NULL,
            "question_id" uuid             NOT NULL,
            "content"     text             NOT NULL,
            "is_correct"  bool             NOT NULL,
            "created_at"  timestamp        NOT NULL,
            "modified_at" timestamp        NOT NULL,
            "created_by"  uuid             NOT NULL,
            "modified_by" uuid             NOT NULL,
            "is_deleted"  bool             NOT NULL
        );

        CREATE TABLE "ms_user_question_answer"
        (
            "id"               uuid PRIMARY KEY NOT NULL,
            "question_id"      uuid             NOT NULL,
            "attempt_id"       uuid             NOT NULL,
            "answer_content"   text,
            "score"            float,
            "teacher_feedback" text,
            "created_at"       timestamp        NOT NULL,
            "modified_at"      timestamp        NOT NULL,
            "created_by"       uuid             NOT NULL,
            "modified_by"      uuid             NOT NULL,
            "is_deleted"       bool             NOT NULL
        );

        CREATE TABLE "ms_selected_answer"
        (
            "id"                      uuid PRIMARY KEY NOT NULL,
            "user_question_answer_id" uuid             NOT NULL,
            "answer_id"               uuid             NOT NULL,
            "created_at"              timestamp        NOT NULL,
            "modified_at"             timestamp        NOT NULL,
            "created_by"              uuid             NOT NULL,
            "modified_by"             uuid             NOT NULL,
            "is_deleted"              bool             NOT NULL
        );

        CREATE TABLE "ms_answer_files"
        (
            "id"                      uuid PRIMARY KEY NOT NULL,
            "user_question_answer_id" uuid             NOT NULL,
            "file_name"               text             NOT NULL,
            "created_at"              timestamp        NOT NULL,
            "modified_at"             timestamp        NOT NULL,
            "created_by"              uuid             NOT NULL,
            "modified_by"             uuid             NOT NULL,
            "is_deleted"              bool             NOT NULL
        );

        CREATE TABLE "ms_note"
        (
            "id"             uuid PRIMARY KEY NOT NULL,
            "user_course_id" uuid             NOT NULL,
            "part_id"        uuid             NOT NULL,
            "content"        text             NOT NULL,
            "created_at"     timestamp        NOT NULL,
            "modified_at"    timestamp        NOT NULL,
            "created_by"     uuid             NOT NULL,
            "modified_by"    uuid             NOT NULL,
            "is_deleted"     bool             NOT NULL
        );

        COMMENT
        ON TABLE "ms_user" IS 'table of user';

                COMMENT
        ON COLUMN "ms_user"."id" IS 'unique id for each user';

                COMMENT
        ON COLUMN "ms_user"."personal_id" IS 'id for identify user in country';

                COMMENT
        ON COLUMN "ms_user"."full_name" IS 'full name of user';

                COMMENT
        ON COLUMN "ms_user"."email_address" IS 'email of the user';

                COMMENT
        ON COLUMN "ms_user"."country" IS 'country of the user';

                COMMENT
        ON COLUMN "ms_user"."city" IS 'city user live';

                COMMENT
        ON COLUMN "ms_user"."created_at" IS 'date created';

                COMMENT
        ON COLUMN "ms_user"."modified_at" IS 'date modified';

                COMMENT
        ON COLUMN "ms_user"."created_by" IS 'user created';

                COMMENT
        ON COLUMN "ms_user"."modified_by" IS 'user modified';

                COMMENT
        ON COLUMN "ms_user"."is_deleted" IS 'is deleted or not';

                COMMENT
        ON TABLE "ms_user_account" IS 'table of user account to login';

                COMMENT
        ON COLUMN "ms_user_account"."id" IS 'unique id for each user account';

                COMMENT
        ON COLUMN "ms_user_account"."user_id" IS 'each user has one account';

                COMMENT
        ON COLUMN "ms_user_account"."username" IS 'user account for log in';

                COMMENT
        ON COLUMN "ms_user_account"."hash_password" IS 'hashed password';

                COMMENT
        ON COLUMN "ms_user_account"."created_at" IS 'date created';

                COMMENT
        ON COLUMN "ms_user_account"."modified_at" IS 'date modified';

                COMMENT
        ON COLUMN "ms_user_account"."created_by" IS 'user created';

                COMMENT
        ON COLUMN "ms_user_account"."modified_by" IS 'user modified';

                COMMENT
        ON COLUMN "ms_user_account"."is_deleted" IS 'is deleted or not';

                COMMENT
        ON TABLE "ms_role" IS 'table of role in system';

                COMMENT
        ON COLUMN "ms_role"."id" IS 'unique id for each role';

                COMMENT
        ON COLUMN "ms_role"."role" IS 'ADMIN/TEACHER/USER';

                COMMENT
        ON COLUMN "ms_role"."created_at" IS 'date created';

                COMMENT
        ON COLUMN "ms_role"."modified_at" IS 'date modified';

                COMMENT
        ON COLUMN "ms_role"."created_by" IS 'user created';

                COMMENT
        ON COLUMN "ms_role"."modified_by" IS 'user modified';

                COMMENT
        ON COLUMN "ms_role"."is_deleted" IS 'is deleted or not';

                COMMENT
        ON TABLE "ms_user_role" IS 'table of role assign to user';

                COMMENT
        ON COLUMN "ms_user_role"."id" IS 'unique id for each element';

                COMMENT
        ON COLUMN "ms_user_role"."user_id" IS 'each user has many roles';

                COMMENT
        ON COLUMN "ms_user_role"."role_id" IS 'each role was assigned to many users';

                COMMENT
        ON COLUMN "ms_user_role"."created_at" IS 'date created';

                COMMENT
        ON COLUMN "ms_user_role"."modified_at" IS 'date modified';

                COMMENT
        ON COLUMN "ms_user_role"."created_by" IS 'user created';

                COMMENT
        ON COLUMN "ms_user_role"."modified_by" IS 'user modified';

                COMMENT
        ON COLUMN "ms_user_role"."is_deleted" IS 'is deleted or not';

                COMMENT
        ON TABLE "ms_course" IS 'table of course';

                COMMENT
        ON COLUMN "ms_course"."id" IS 'unique id for each course';

                COMMENT
        ON COLUMN "ms_course"."name" IS 'name of the course';

                COMMENT
        ON COLUMN "ms_course"."max_students" IS 'maximum student of the course';

                COMMENT
        ON COLUMN "ms_course"."created_at" IS 'date created';

                COMMENT
        ON COLUMN "ms_course"."modified_at" IS 'date modified';

                COMMENT
        ON COLUMN "ms_course"."created_by" IS 'user created';

                COMMENT
        ON COLUMN "ms_course"."modified_by" IS 'user modified';

                COMMENT
        ON COLUMN "ms_course"."is_deleted" IS 'is deleted or not';

                COMMENT
        ON TABLE "ms_user_course" IS 'users learn courses';

                COMMENT
        ON COLUMN "ms_user_course"."id" IS 'unique id for each element';

                COMMENT
        ON COLUMN "ms_user_course"."user_id" IS 'each student has many courses to learn';

                COMMENT
        ON COLUMN "ms_user_course"."course_id" IS 'each course has many students learn this course';

                COMMENT
        ON COLUMN "ms_user_course"."final_grade" IS 'final grade of course';

                COMMENT
        ON COLUMN "ms_user_course"."status" IS 'user status while learning this course';

                COMMENT
        ON COLUMN "ms_user_course"."created_at" IS 'date created';

                COMMENT
        ON COLUMN "ms_user_course"."modified_at" IS 'date modified';

                COMMENT
        ON COLUMN "ms_user_course"."created_by" IS 'user created';

                COMMENT
        ON COLUMN "ms_user_course"."modified_by" IS 'user modified';

                COMMENT
        ON COLUMN "ms_user_course"."is_deleted" IS 'is deleted or not';

                COMMENT
        ON TABLE "ms_teacher_course" IS 'teachers teach courses';

                COMMENT
        ON COLUMN "ms_teacher_course"."id" IS 'unique id for each element';

                COMMENT
        ON COLUMN "ms_teacher_course"."teacher_id" IS 'each course has many teachers teach';

                COMMENT
        ON COLUMN "ms_teacher_course"."course_id" IS 'each teacher can teach many courses';

                COMMENT
        ON COLUMN "ms_teacher_course"."created_at" IS 'date created';

                COMMENT
        ON COLUMN "ms_teacher_course"."modified_at" IS 'date modified';

                COMMENT
        ON COLUMN "ms_teacher_course"."created_by" IS 'user created';

                COMMENT
        ON COLUMN "ms_teacher_course"."modified_by" IS 'user modified';

                COMMENT
        ON COLUMN "ms_teacher_course"."is_deleted" IS 'is deleted or not';

                COMMENT
        ON TABLE "ms_part" IS 'table of part';

                COMMENT
        ON COLUMN "ms_part"."id" IS 'unique id for each part';

                COMMENT
        ON COLUMN "ms_part"."course_id" IS 'each course has many parts';

                COMMENT
        ON COLUMN "ms_part"."name" IS 'name of the part';

                COMMENT
        ON COLUMN "ms_part"."description" IS 'description of the part';

                COMMENT
        ON COLUMN "ms_part"."created_at" IS 'date created';

                COMMENT
        ON COLUMN "ms_part"."modified_at" IS 'date modified';

                COMMENT
        ON COLUMN "ms_part"."created_by" IS 'user created';

                COMMENT
        ON COLUMN "ms_part"."modified_by" IS 'user modified';

                COMMENT
        ON COLUMN "ms_part"."is_deleted" IS 'is deleted or not';

                COMMENT
        ON TABLE "ms_document" IS 'table of document post in part';

                COMMENT
        ON COLUMN "ms_document"."id" IS 'unique id for each document has posted by teacher';

                COMMENT
        ON COLUMN "ms_document"."part_id" IS 'each part has many documents';

                COMMENT
        ON COLUMN "ms_document"."description" IS 'discription of the document';

                COMMENT
        ON COLUMN "ms_document"."name" IS 'name of the document';

                COMMENT
        ON COLUMN "ms_document"."created_at" IS 'date created';

                COMMENT
        ON COLUMN "ms_document"."modified_at" IS 'date modified';

                COMMENT
        ON COLUMN "ms_document"."created_by" IS 'user created';

                COMMENT
        ON COLUMN "ms_document"."modified_by" IS 'user modified';

                COMMENT
        ON COLUMN "ms_document"."is_deleted" IS 'is deleted or not';

                COMMENT
        ON TABLE "ms_exam" IS 'table of exam post in part';

                COMMENT
        ON COLUMN "ms_exam"."id" IS 'uniue id for each exam';

                COMMENT
        ON COLUMN "ms_exam"."part_id" IS 'each part has many exams';

                COMMENT
        ON COLUMN "ms_exam"."teacher_id" IS 'each teacher has many exams';

                COMMENT
        ON COLUMN "ms_exam"."title" IS 'title of the exam';

                COMMENT
        ON COLUMN "ms_exam"."description" IS 'discription of the exam';

                COMMENT
        ON COLUMN "ms_exam"."begin_date" IS 'date begin the exam';

                COMMENT
        ON COLUMN "ms_exam"."end_date" IS 'date end the exam';

                COMMENT
        ON COLUMN "ms_exam"."time_limit" IS 'time limit of the exam';

                COMMENT
        ON COLUMN "ms_exam"."is_published" IS 'exam published or not';

                COMMENT
        ON COLUMN "ms_exam"."is_homework" IS 'exam is homework or not';

                COMMENT
        ON COLUMN "ms_exam"."total_score" IS 'total score of the exam';

                COMMENT
        ON COLUMN "ms_exam"."created_at" IS 'date created';

                COMMENT
        ON COLUMN "ms_exam"."modified_at" IS 'date modified';

                COMMENT
        ON COLUMN "ms_exam"."created_by" IS 'user created';

                COMMENT
        ON COLUMN "ms_exam"."modified_by" IS 'user modified';

                COMMENT
        ON COLUMN "ms_exam"."is_deleted" IS 'is deleted or not';

                COMMENT
        ON TABLE "ms_exam_attempts" IS 'table of student attemp the exam';

                COMMENT
        ON COLUMN "ms_exam_attempts"."id" IS 'unqiue id foer each attemption of the exam';

                COMMENT
        ON COLUMN "ms_exam_attempts"."student_id" IS 'each student attemp many exams';

                COMMENT
        ON COLUMN "ms_exam_attempts"."exam_id" IS 'each exam was attemped by many users';

                COMMENT
        ON COLUMN "ms_exam_attempts"."final_score" IS 'final score of the exam that user did';

                COMMENT
        ON COLUMN "ms_exam_attempts"."start_at" IS 'time start the exam';

                COMMENT
        ON COLUMN "ms_exam_attempts"."submitted_at" IS 'time submit the exam';

                COMMENT
        ON COLUMN "ms_exam_attempts"."status" IS 'status of the student while doing exam';

                COMMENT
        ON COLUMN "ms_exam_attempts"."teacher_comment" IS 'comment of teacher on student exam';

                COMMENT
        ON COLUMN "ms_exam_attempts"."created_at" IS 'date created';

                COMMENT
        ON COLUMN "ms_exam_attempts"."modified_at" IS 'date modified';

                COMMENT
        ON COLUMN "ms_exam_attempts"."created_by" IS 'user created';

                COMMENT
        ON COLUMN "ms_exam_attempts"."modified_by" IS 'user modified';

                COMMENT
        ON COLUMN "ms_exam_attempts"."is_deleted" IS 'is deleted or not';

                COMMENT
        ON TABLE "ms_question" IS 'table of questions in the exam';

                COMMENT
        ON COLUMN "ms_question"."id" IS 'unqiue id for each questions';

                COMMENT
        ON COLUMN "ms_question"."exam_id" IS 'each exam has many questions';

                COMMENT
        ON COLUMN "ms_question"."title" IS 'title of the question';

                COMMENT
        ON COLUMN "ms_question"."description" IS 'description of the question';

                COMMENT
        ON COLUMN "ms_question"."question_type" IS 'multiple choice/essay/file';

                COMMENT
        ON COLUMN "ms_question"."score" IS 'score of each question';

                COMMENT
        ON COLUMN "ms_question"."created_at" IS 'date created';

                COMMENT
        ON COLUMN "ms_question"."modified_at" IS 'date modified';

                COMMENT
        ON COLUMN "ms_question"."created_by" IS 'user created';

                COMMENT
        ON COLUMN "ms_question"."modified_by" IS 'user modified';

                COMMENT
        ON COLUMN "ms_question"."is_deleted" IS 'is deleted or not';

                COMMENT
        ON TABLE "ms_answer" IS 'table of options can choose in the multiple choice question';

                COMMENT
        ON COLUMN "ms_answer"."id" IS 'unique id for each option';

                COMMENT
        ON COLUMN "ms_answer"."question_id" IS 'each question has many options';

                COMMENT
        ON COLUMN "ms_answer"."content" IS 'content of option';

                COMMENT
        ON COLUMN "ms_answer"."is_correct" IS 'the option is the answer or not';

                COMMENT
        ON COLUMN "ms_answer"."created_at" IS 'date created';

                COMMENT
        ON COLUMN "ms_answer"."modified_at" IS 'date modified';

                COMMENT
        ON COLUMN "ms_answer"."created_by" IS 'user created';

                COMMENT
        ON COLUMN "ms_answer"."modified_by" IS 'user modified';

                COMMENT
        ON COLUMN "ms_answer"."is_deleted" IS 'is deleted or not';

                COMMENT
        ON TABLE "ms_user_question_answer" IS 'user attemp the exam and answer question';

                COMMENT
        ON COLUMN "ms_user_question_answer"."id" IS 'unique id for each element';

                COMMENT
        ON COLUMN "ms_user_question_answer"."question_id" IS 'each question has many student did';

                COMMENT
        ON COLUMN "ms_user_question_answer"."attempt_id" IS 'each attemption has to do many questions';

                COMMENT
        ON COLUMN "ms_user_question_answer"."answer_content" IS 'answer of essay quesion';

                COMMENT
        ON COLUMN "ms_user_question_answer"."score" IS 'score of this question has been graded';

                COMMENT
        ON COLUMN "ms_user_question_answer"."teacher_feedback" IS 'feedback of teacher on this question';

                COMMENT
        ON COLUMN "ms_user_question_answer"."created_at" IS 'date created';

                COMMENT
        ON COLUMN "ms_user_question_answer"."modified_at" IS 'date modified';

                COMMENT
        ON COLUMN "ms_user_question_answer"."created_by" IS 'user created';

                COMMENT
        ON COLUMN "ms_user_question_answer"."modified_by" IS 'user modified';

                COMMENT
        ON COLUMN "ms_user_question_answer"."is_deleted" IS 'is deleted or not';

                COMMENT
        ON TABLE "ms_selected_answer" IS 'table of user answer for multiple choice and single choice question';

                COMMENT
        ON COLUMN "ms_selected_answer"."id" IS 'unique id for each element';

                COMMENT
        ON COLUMN "ms_selected_answer"."user_question_answer_id" IS 'each question was answered by student has many option to choose';

                COMMENT
        ON COLUMN "ms_selected_answer"."answer_id" IS 'each answer was answerd by many student answers';

                COMMENT
        ON COLUMN "ms_selected_answer"."created_at" IS 'date created';

                COMMENT
        ON COLUMN "ms_selected_answer"."modified_at" IS 'date modified';

                COMMENT
        ON COLUMN "ms_selected_answer"."created_by" IS 'user created';

                COMMENT
        ON COLUMN "ms_selected_answer"."modified_by" IS 'user modified';

                COMMENT
        ON COLUMN "ms_selected_answer"."is_deleted" IS 'is deleted or not';

                COMMENT
        ON TABLE "ms_answer_files" IS 'table of files user submit for specific question';

                COMMENT
        ON COLUMN "ms_answer_files"."id" IS 'unqiue id for each element';

                COMMENT
        ON COLUMN "ms_answer_files"."user_question_answer_id" IS 'each user answer on question has many files can submit';

                COMMENT
        ON COLUMN "ms_answer_files"."file_name" IS 'name of the file user submit on that question';

                COMMENT
        ON COLUMN "ms_answer_files"."created_at" IS 'date created';

                COMMENT
        ON COLUMN "ms_answer_files"."modified_at" IS 'date modified';

                COMMENT
        ON COLUMN "ms_answer_files"."created_by" IS 'user created';

                COMMENT
        ON COLUMN "ms_answer_files"."modified_by" IS 'user modified';

                COMMENT
        ON COLUMN "ms_answer_files"."is_deleted" IS 'is deleted or not';

                COMMENT
        ON TABLE "ms_note" IS 'table of note';

                COMMENT
        ON COLUMN "ms_note"."id" IS 'unique id for each note';

                COMMENT
        ON COLUMN "ms_note"."user_course_id" IS 'each user learn course has many notes';

                COMMENT
        ON COLUMN "ms_note"."part_id" IS 'each user learn course has many notes in part';

                COMMENT
        ON COLUMN "ms_note"."content" IS 'note of user';

                COMMENT
        ON COLUMN "ms_note"."created_at" IS 'date created';

                COMMENT
        ON COLUMN "ms_note"."modified_at" IS 'date modified';

                COMMENT
        ON COLUMN "ms_note"."created_by" IS 'user created';

                COMMENT
        ON COLUMN "ms_note"."modified_by" IS 'user modified';

                COMMENT
        ON COLUMN "ms_note"."is_deleted" IS 'is deleted or not';

        ALTER TABLE "ms_user_account"
            ADD CONSTRAINT "FK_user_id_ms_user_account" FOREIGN KEY ("user_id") REFERENCES "ms_user" ("id");

        ALTER TABLE "ms_user_role"
            ADD CONSTRAINT "FK_user_id_ms_user_role" FOREIGN KEY ("user_id") REFERENCES "ms_user" ("id");

        ALTER TABLE "ms_user_role"
            ADD CONSTRAINT "FK_role_id_ms_user_role" FOREIGN KEY ("role_id") REFERENCES "ms_role" ("id");

        ALTER TABLE "ms_user_course"
            ADD CONSTRAINT "FK_user_id_ms_user_course" FOREIGN KEY ("user_id") REFERENCES "ms_user" ("id");

        ALTER TABLE "ms_user_course"
            ADD CONSTRAINT "FK_course_id_ms_user_course" FOREIGN KEY ("course_id") REFERENCES "ms_course" ("id");

        ALTER TABLE "ms_teacher_course"
            ADD CONSTRAINT "FK_teacher_id_ms_teacher_course" FOREIGN KEY ("teacher_id") REFERENCES "ms_user" ("id");

        ALTER TABLE "ms_teacher_course"
            ADD CONSTRAINT "FK_course_id_ms_teacher_course" FOREIGN KEY ("course_id") REFERENCES "ms_course" ("id");

        ALTER TABLE "ms_part"
            ADD CONSTRAINT "FK_course_id_ms_part" FOREIGN KEY ("course_id") REFERENCES "ms_course" ("id");

        ALTER TABLE "ms_document"
            ADD CONSTRAINT "FK_part_id_ms_document" FOREIGN KEY ("part_id") REFERENCES "ms_part" ("id");

        ALTER TABLE "ms_exam"
            ADD CONSTRAINT "FK_part_id_ms_exam" FOREIGN KEY ("part_id") REFERENCES "ms_part" ("id");

        ALTER TABLE "ms_exam"
            ADD CONSTRAINT "FK_teacher_id_ms_exam" FOREIGN KEY ("teacher_id") REFERENCES "ms_user" ("id");

        ALTER TABLE "ms_exam_attempts"
            ADD CONSTRAINT "FK_student_id_ms_exam_attempts" FOREIGN KEY ("student_id") REFERENCES "ms_user" ("id");

        ALTER TABLE "ms_exam_attempts"
            ADD CONSTRAINT "FK_exam_id_ms_exam_attempts" FOREIGN KEY ("exam_id") REFERENCES "ms_exam" ("id");

        ALTER TABLE "ms_question"
            ADD CONSTRAINT "FK_exam_id_ms_question" FOREIGN KEY ("exam_id") REFERENCES "ms_exam" ("id");

        ALTER TABLE "ms_answer"
            ADD CONSTRAINT "FK_question_id_ms_answer" FOREIGN KEY ("question_id") REFERENCES "ms_question" ("id");

        ALTER TABLE "ms_user_question_answer"
            ADD CONSTRAINT "FK_question_id_ms_user_question_answer" FOREIGN KEY ("question_id") REFERENCES "ms_question" ("id");

        ALTER TABLE "ms_user_question_answer"
            ADD CONSTRAINT "FK_attempt_id_ms_user_question_answer" FOREIGN KEY ("attempt_id") REFERENCES "ms_exam_attempts" ("id");

        ALTER TABLE "ms_selected_answer"
            ADD CONSTRAINT "FK_user_question_answer_id_ms_selected_answer" FOREIGN KEY ("user_question_answer_id") REFERENCES "ms_user_question_answer" ("id");

        ALTER TABLE "ms_selected_answer"
            ADD CONSTRAINT "FK_answer_id_ms_selected_answer" FOREIGN KEY ("answer_id") REFERENCES "ms_answer" ("id");

        ALTER TABLE "ms_answer_files"
            ADD CONSTRAINT "FK_user_question_answer_id_ms_answer_files" FOREIGN KEY ("user_question_answer_id") REFERENCES "ms_user_question_answer" ("id");

        ALTER TABLE "ms_note"
            ADD CONSTRAINT "FK_user_course_id_ms_note" FOREIGN KEY ("user_course_id") REFERENCES "ms_user_course" ("id");

        ALTER TABLE "ms_note"
            ADD CONSTRAINT "FK_part_id_ms_note" FOREIGN KEY ("part_id") REFERENCES "ms_part" ("id");
    END
$$