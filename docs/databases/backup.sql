--
-- PostgreSQL database dump
--

-- Dumped from database version 16.9 (Debian 16.9-1.pgdg120+1)
-- Dumped by pg_dump version 16.9 (Debian 16.9-1.pgdg120+1)

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

--
-- Name: course_status; Type: TYPE; Schema: public; Owner: user
--

CREATE TYPE public.course_status AS ENUM (
    'IN_PROGRESS',
    'FINISHED'
);


ALTER TYPE public.course_status OWNER TO "user";

--
-- Name: exam_status; Type: TYPE; Schema: public; Owner: user
--

CREATE TYPE public.exam_status AS ENUM (
    'IN_PROGRESS',
    'SUBMITTED',
    'GRADED'
);


ALTER TYPE public.exam_status OWNER TO "user";

--
-- Name: question_type; Type: TYPE; Schema: public; Owner: user
--

CREATE TYPE public.question_type AS ENUM (
    'ESSAY',
    'SINGLE_CHOICE',
    'MULTIPLE_CHOICE',
    'FILES'
);


ALTER TYPE public.question_type OWNER TO "user";

--
-- Name: role; Type: TYPE; Schema: public; Owner: user
--

CREATE TYPE public.role AS ENUM (
    'USER',
    'TEACHER',
    'ADMIN'
);


ALTER TYPE public.role OWNER TO "user";

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- Name: flyway_schema_history; Type: TABLE; Schema: public; Owner: user
--

CREATE TABLE public.flyway_schema_history (
    installed_rank integer NOT NULL,
    version character varying(50),
    description character varying(200) NOT NULL,
    type character varying(20) NOT NULL,
    script character varying(1000) NOT NULL,
    checksum integer,
    installed_by character varying(100) NOT NULL,
    installed_on timestamp without time zone DEFAULT now() NOT NULL,
    execution_time integer NOT NULL,
    success boolean NOT NULL
);


ALTER TABLE public.flyway_schema_history OWNER TO "user";

--
-- Name: ms_answer; Type: TABLE; Schema: public; Owner: user
--

CREATE TABLE public.ms_answer (
    id uuid NOT NULL,
    question_id uuid NOT NULL,
    content text NOT NULL,
    is_correct boolean NOT NULL,
    created_at timestamp without time zone NOT NULL,
    modified_at timestamp without time zone NOT NULL,
    created_by uuid NOT NULL,
    modified_by uuid NOT NULL,
    is_deleted boolean NOT NULL
);


ALTER TABLE public.ms_answer OWNER TO "user";

--
-- Name: TABLE ms_answer; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON TABLE public.ms_answer IS 'table of options can choose in the multiple choice question';


--
-- Name: COLUMN ms_answer.id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_answer.id IS 'unique id for each option';


--
-- Name: COLUMN ms_answer.question_id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_answer.question_id IS 'each question has many options';


--
-- Name: COLUMN ms_answer.content; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_answer.content IS 'content of option';


--
-- Name: COLUMN ms_answer.is_correct; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_answer.is_correct IS 'the option is the answer or not';


--
-- Name: COLUMN ms_answer.created_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_answer.created_at IS 'date created';


--
-- Name: COLUMN ms_answer.modified_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_answer.modified_at IS 'date modified';


--
-- Name: COLUMN ms_answer.created_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_answer.created_by IS 'user created';


--
-- Name: COLUMN ms_answer.modified_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_answer.modified_by IS 'user modified';


--
-- Name: COLUMN ms_answer.is_deleted; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_answer.is_deleted IS 'is deleted or not';


--
-- Name: ms_answer_files; Type: TABLE; Schema: public; Owner: user
--

CREATE TABLE public.ms_answer_files (
    id uuid NOT NULL,
    user_question_answer_id uuid NOT NULL,
    file_name text NOT NULL,
    created_at timestamp without time zone NOT NULL,
    modified_at timestamp without time zone NOT NULL,
    created_by uuid NOT NULL,
    modified_by uuid NOT NULL,
    is_deleted boolean NOT NULL
);


ALTER TABLE public.ms_answer_files OWNER TO "user";

--
-- Name: TABLE ms_answer_files; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON TABLE public.ms_answer_files IS 'table of files user submit for specific question';


--
-- Name: COLUMN ms_answer_files.id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_answer_files.id IS 'unqiue id for each element';


--
-- Name: COLUMN ms_answer_files.user_question_answer_id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_answer_files.user_question_answer_id IS 'each user answer on question has many files can submit';


--
-- Name: COLUMN ms_answer_files.file_name; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_answer_files.file_name IS 'name of the file user submit on that question';


--
-- Name: COLUMN ms_answer_files.created_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_answer_files.created_at IS 'date created';


--
-- Name: COLUMN ms_answer_files.modified_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_answer_files.modified_at IS 'date modified';


--
-- Name: COLUMN ms_answer_files.created_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_answer_files.created_by IS 'user created';


--
-- Name: COLUMN ms_answer_files.modified_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_answer_files.modified_by IS 'user modified';


--
-- Name: COLUMN ms_answer_files.is_deleted; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_answer_files.is_deleted IS 'is deleted or not';


--
-- Name: ms_course; Type: TABLE; Schema: public; Owner: user
--

CREATE TABLE public.ms_course (
    id uuid NOT NULL,
    name text NOT NULL,
    max_students integer NOT NULL,
    created_at timestamp without time zone NOT NULL,
    modified_at timestamp without time zone NOT NULL,
    created_by uuid NOT NULL,
    modified_by uuid NOT NULL,
    is_deleted boolean NOT NULL
);


ALTER TABLE public.ms_course OWNER TO "user";

--
-- Name: TABLE ms_course; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON TABLE public.ms_course IS 'table of course';


--
-- Name: COLUMN ms_course.id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_course.id IS 'unique id for each course';


--
-- Name: COLUMN ms_course.name; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_course.name IS 'name of the course';


--
-- Name: COLUMN ms_course.max_students; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_course.max_students IS 'maximum student of the course';


--
-- Name: COLUMN ms_course.created_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_course.created_at IS 'date created';


--
-- Name: COLUMN ms_course.modified_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_course.modified_at IS 'date modified';


--
-- Name: COLUMN ms_course.created_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_course.created_by IS 'user created';


--
-- Name: COLUMN ms_course.modified_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_course.modified_by IS 'user modified';


--
-- Name: COLUMN ms_course.is_deleted; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_course.is_deleted IS 'is deleted or not';


--
-- Name: ms_document; Type: TABLE; Schema: public; Owner: user
--

CREATE TABLE public.ms_document (
    id uuid NOT NULL,
    part_id uuid NOT NULL,
    description text,
    name text NOT NULL,
    created_at timestamp without time zone NOT NULL,
    modified_at timestamp without time zone NOT NULL,
    created_by uuid NOT NULL,
    modified_by uuid NOT NULL,
    is_deleted boolean NOT NULL
);


ALTER TABLE public.ms_document OWNER TO "user";

--
-- Name: TABLE ms_document; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON TABLE public.ms_document IS 'table of document post in part';


--
-- Name: COLUMN ms_document.id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_document.id IS 'unique id for each document has posted by teacher';


--
-- Name: COLUMN ms_document.part_id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_document.part_id IS 'each part has many documents';


--
-- Name: COLUMN ms_document.description; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_document.description IS 'discription of the document';


--
-- Name: COLUMN ms_document.name; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_document.name IS 'name of the document';


--
-- Name: COLUMN ms_document.created_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_document.created_at IS 'date created';


--
-- Name: COLUMN ms_document.modified_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_document.modified_at IS 'date modified';


--
-- Name: COLUMN ms_document.created_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_document.created_by IS 'user created';


--
-- Name: COLUMN ms_document.modified_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_document.modified_by IS 'user modified';


--
-- Name: COLUMN ms_document.is_deleted; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_document.is_deleted IS 'is deleted or not';


--
-- Name: ms_exam; Type: TABLE; Schema: public; Owner: user
--

CREATE TABLE public.ms_exam (
    id uuid NOT NULL,
    part_id uuid NOT NULL,
    teacher_id uuid NOT NULL,
    title text NOT NULL,
    description text,
    begin_date timestamp without time zone,
    end_date timestamp without time zone,
    time_limit integer NOT NULL,
    is_published boolean NOT NULL,
    total_score double precision NOT NULL,
    created_at timestamp without time zone NOT NULL,
    modified_at timestamp without time zone NOT NULL,
    created_by uuid NOT NULL,
    modified_by uuid NOT NULL,
    is_deleted boolean NOT NULL
);


ALTER TABLE public.ms_exam OWNER TO "user";

--
-- Name: TABLE ms_exam; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON TABLE public.ms_exam IS 'table of exam post in part';


--
-- Name: COLUMN ms_exam.id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_exam.id IS 'uniue id for each exam';


--
-- Name: COLUMN ms_exam.part_id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_exam.part_id IS 'each part has many exams';


--
-- Name: COLUMN ms_exam.teacher_id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_exam.teacher_id IS 'each teacher has many exams';


--
-- Name: COLUMN ms_exam.title; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_exam.title IS 'title of the exam';


--
-- Name: COLUMN ms_exam.description; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_exam.description IS 'discription of the exam';


--
-- Name: COLUMN ms_exam.begin_date; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_exam.begin_date IS 'date begin the exam';


--
-- Name: COLUMN ms_exam.end_date; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_exam.end_date IS 'date end the exam';


--
-- Name: COLUMN ms_exam.time_limit; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_exam.time_limit IS 'time limit of the exam';


--
-- Name: COLUMN ms_exam.is_published; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_exam.is_published IS 'exam published or not';


--
-- Name: COLUMN ms_exam.total_score; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_exam.total_score IS 'total score of the exam';


--
-- Name: COLUMN ms_exam.created_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_exam.created_at IS 'date created';


--
-- Name: COLUMN ms_exam.modified_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_exam.modified_at IS 'date modified';


--
-- Name: COLUMN ms_exam.created_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_exam.created_by IS 'user created';


--
-- Name: COLUMN ms_exam.modified_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_exam.modified_by IS 'user modified';


--
-- Name: COLUMN ms_exam.is_deleted; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_exam.is_deleted IS 'is deleted or not';


--
-- Name: ms_exam_attempts; Type: TABLE; Schema: public; Owner: user
--

CREATE TABLE public.ms_exam_attempts (
    id uuid NOT NULL,
    student_id uuid NOT NULL,
    exam_id uuid NOT NULL,
    final_score double precision NOT NULL,
    start_at timestamp without time zone NOT NULL,
    submitted_at timestamp without time zone NOT NULL,
    status public.exam_status NOT NULL,
    teacher_comment text,
    created_at timestamp without time zone NOT NULL,
    modified_at timestamp without time zone NOT NULL,
    created_by uuid NOT NULL,
    modified_by uuid NOT NULL,
    is_deleted boolean NOT NULL
);


ALTER TABLE public.ms_exam_attempts OWNER TO "user";

--
-- Name: TABLE ms_exam_attempts; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON TABLE public.ms_exam_attempts IS 'table of student attemp the exam';


--
-- Name: COLUMN ms_exam_attempts.id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_exam_attempts.id IS 'unqiue id foer each attemption of the exam';


--
-- Name: COLUMN ms_exam_attempts.student_id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_exam_attempts.student_id IS 'each student attemp many exams';


--
-- Name: COLUMN ms_exam_attempts.exam_id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_exam_attempts.exam_id IS 'each exam was attemped by many users';


--
-- Name: COLUMN ms_exam_attempts.final_score; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_exam_attempts.final_score IS 'final score of the exam that user did';


--
-- Name: COLUMN ms_exam_attempts.start_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_exam_attempts.start_at IS 'time start the exam';


--
-- Name: COLUMN ms_exam_attempts.submitted_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_exam_attempts.submitted_at IS 'time submit the exam';


--
-- Name: COLUMN ms_exam_attempts.status; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_exam_attempts.status IS 'status of the student while doing exam';


--
-- Name: COLUMN ms_exam_attempts.teacher_comment; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_exam_attempts.teacher_comment IS 'comment of teacher on student exam';


--
-- Name: COLUMN ms_exam_attempts.created_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_exam_attempts.created_at IS 'date created';


--
-- Name: COLUMN ms_exam_attempts.modified_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_exam_attempts.modified_at IS 'date modified';


--
-- Name: COLUMN ms_exam_attempts.created_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_exam_attempts.created_by IS 'user created';


--
-- Name: COLUMN ms_exam_attempts.modified_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_exam_attempts.modified_by IS 'user modified';


--
-- Name: COLUMN ms_exam_attempts.is_deleted; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_exam_attempts.is_deleted IS 'is deleted or not';


--
-- Name: ms_note; Type: TABLE; Schema: public; Owner: user
--

CREATE TABLE public.ms_note (
    id uuid NOT NULL,
    user_course_id uuid NOT NULL,
    part_id uuid NOT NULL,
    content text NOT NULL,
    created_at timestamp without time zone NOT NULL,
    modified_at timestamp without time zone NOT NULL,
    created_by uuid NOT NULL,
    modified_by uuid NOT NULL,
    is_deleted boolean NOT NULL
);


ALTER TABLE public.ms_note OWNER TO "user";

--
-- Name: TABLE ms_note; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON TABLE public.ms_note IS 'table of note';


--
-- Name: COLUMN ms_note.id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_note.id IS 'unique id for each note';


--
-- Name: COLUMN ms_note.user_course_id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_note.user_course_id IS 'each user learn course has many notes';


--
-- Name: COLUMN ms_note.part_id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_note.part_id IS 'each user learn course has many notes in part';


--
-- Name: COLUMN ms_note.content; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_note.content IS 'note of user';


--
-- Name: COLUMN ms_note.created_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_note.created_at IS 'date created';


--
-- Name: COLUMN ms_note.modified_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_note.modified_at IS 'date modified';


--
-- Name: COLUMN ms_note.created_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_note.created_by IS 'user created';


--
-- Name: COLUMN ms_note.modified_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_note.modified_by IS 'user modified';


--
-- Name: COLUMN ms_note.is_deleted; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_note.is_deleted IS 'is deleted or not';


--
-- Name: ms_part; Type: TABLE; Schema: public; Owner: user
--

CREATE TABLE public.ms_part (
    id uuid NOT NULL,
    course_id uuid NOT NULL,
    name text NOT NULL,
    description text,
    created_at timestamp without time zone NOT NULL,
    modified_at timestamp without time zone NOT NULL,
    created_by uuid NOT NULL,
    modified_by uuid NOT NULL,
    is_deleted boolean NOT NULL
);


ALTER TABLE public.ms_part OWNER TO "user";

--
-- Name: TABLE ms_part; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON TABLE public.ms_part IS 'table of part';


--
-- Name: COLUMN ms_part.id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_part.id IS 'unique id for each part';


--
-- Name: COLUMN ms_part.course_id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_part.course_id IS 'each course has many parts';


--
-- Name: COLUMN ms_part.name; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_part.name IS 'name of the part';


--
-- Name: COLUMN ms_part.description; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_part.description IS 'description of the part';


--
-- Name: COLUMN ms_part.created_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_part.created_at IS 'date created';


--
-- Name: COLUMN ms_part.modified_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_part.modified_at IS 'date modified';


--
-- Name: COLUMN ms_part.created_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_part.created_by IS 'user created';


--
-- Name: COLUMN ms_part.modified_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_part.modified_by IS 'user modified';


--
-- Name: COLUMN ms_part.is_deleted; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_part.is_deleted IS 'is deleted or not';


--
-- Name: ms_question; Type: TABLE; Schema: public; Owner: user
--

CREATE TABLE public.ms_question (
    id uuid NOT NULL,
    exam_id uuid NOT NULL,
    title text NOT NULL,
    description text NOT NULL,
    question_type public.question_type NOT NULL,
    score double precision NOT NULL,
    created_at timestamp without time zone NOT NULL,
    modified_at timestamp without time zone NOT NULL,
    created_by uuid NOT NULL,
    modified_by uuid NOT NULL,
    is_deleted boolean NOT NULL
);


ALTER TABLE public.ms_question OWNER TO "user";

--
-- Name: TABLE ms_question; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON TABLE public.ms_question IS 'table of questions in the exam';


--
-- Name: COLUMN ms_question.id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_question.id IS 'unqiue id for each questions';


--
-- Name: COLUMN ms_question.exam_id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_question.exam_id IS 'each exam has many questions';


--
-- Name: COLUMN ms_question.title; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_question.title IS 'title of the question';


--
-- Name: COLUMN ms_question.description; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_question.description IS 'description of the question';


--
-- Name: COLUMN ms_question.question_type; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_question.question_type IS 'multiple choice/essay/file';


--
-- Name: COLUMN ms_question.score; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_question.score IS 'score of each question';


--
-- Name: COLUMN ms_question.created_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_question.created_at IS 'date created';


--
-- Name: COLUMN ms_question.modified_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_question.modified_at IS 'date modified';


--
-- Name: COLUMN ms_question.created_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_question.created_by IS 'user created';


--
-- Name: COLUMN ms_question.modified_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_question.modified_by IS 'user modified';


--
-- Name: COLUMN ms_question.is_deleted; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_question.is_deleted IS 'is deleted or not';


--
-- Name: ms_role; Type: TABLE; Schema: public; Owner: user
--

CREATE TABLE public.ms_role (
    id uuid NOT NULL,
    role public.role NOT NULL,
    created_at timestamp without time zone NOT NULL,
    modified_at timestamp without time zone NOT NULL,
    created_by uuid NOT NULL,
    modified_by uuid NOT NULL,
    is_deleted boolean NOT NULL
);


ALTER TABLE public.ms_role OWNER TO "user";

--
-- Name: TABLE ms_role; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON TABLE public.ms_role IS 'table of role in system';


--
-- Name: COLUMN ms_role.id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_role.id IS 'unique id for each role';


--
-- Name: COLUMN ms_role.role; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_role.role IS 'ADMIN/TEACHER/USER';


--
-- Name: COLUMN ms_role.created_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_role.created_at IS 'date created';


--
-- Name: COLUMN ms_role.modified_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_role.modified_at IS 'date modified';


--
-- Name: COLUMN ms_role.created_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_role.created_by IS 'user created';


--
-- Name: COLUMN ms_role.modified_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_role.modified_by IS 'user modified';


--
-- Name: COLUMN ms_role.is_deleted; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_role.is_deleted IS 'is deleted or not';


--
-- Name: ms_selected_answer; Type: TABLE; Schema: public; Owner: user
--

CREATE TABLE public.ms_selected_answer (
    id uuid NOT NULL,
    user_question_answer_id uuid NOT NULL,
    answer_id uuid NOT NULL,
    created_at timestamp without time zone NOT NULL,
    modified_at timestamp without time zone NOT NULL,
    created_by uuid NOT NULL,
    modified_by uuid NOT NULL,
    is_deleted boolean NOT NULL
);


ALTER TABLE public.ms_selected_answer OWNER TO "user";

--
-- Name: TABLE ms_selected_answer; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON TABLE public.ms_selected_answer IS 'table of user answer for multiple choice and single choice question';


--
-- Name: COLUMN ms_selected_answer.id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_selected_answer.id IS 'unique id for each element';


--
-- Name: COLUMN ms_selected_answer.user_question_answer_id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_selected_answer.user_question_answer_id IS 'each question was answered by student has many option to choose';


--
-- Name: COLUMN ms_selected_answer.answer_id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_selected_answer.answer_id IS 'each answer was answerd by many student answers';


--
-- Name: COLUMN ms_selected_answer.created_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_selected_answer.created_at IS 'date created';


--
-- Name: COLUMN ms_selected_answer.modified_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_selected_answer.modified_at IS 'date modified';


--
-- Name: COLUMN ms_selected_answer.created_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_selected_answer.created_by IS 'user created';


--
-- Name: COLUMN ms_selected_answer.modified_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_selected_answer.modified_by IS 'user modified';


--
-- Name: COLUMN ms_selected_answer.is_deleted; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_selected_answer.is_deleted IS 'is deleted or not';


--
-- Name: ms_teacher_course; Type: TABLE; Schema: public; Owner: user
--

CREATE TABLE public.ms_teacher_course (
    id uuid NOT NULL,
    teacher_id uuid NOT NULL,
    course_id uuid NOT NULL,
    created_at timestamp without time zone NOT NULL,
    modified_at timestamp without time zone NOT NULL,
    created_by uuid NOT NULL,
    modified_by uuid NOT NULL,
    is_deleted boolean NOT NULL
);


ALTER TABLE public.ms_teacher_course OWNER TO "user";

--
-- Name: TABLE ms_teacher_course; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON TABLE public.ms_teacher_course IS 'teachers teach courses';


--
-- Name: COLUMN ms_teacher_course.id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_teacher_course.id IS 'unique id for each element';


--
-- Name: COLUMN ms_teacher_course.teacher_id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_teacher_course.teacher_id IS 'each course has many teachers teach';


--
-- Name: COLUMN ms_teacher_course.course_id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_teacher_course.course_id IS 'each teacher can teach many courses';


--
-- Name: COLUMN ms_teacher_course.created_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_teacher_course.created_at IS 'date created';


--
-- Name: COLUMN ms_teacher_course.modified_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_teacher_course.modified_at IS 'date modified';


--
-- Name: COLUMN ms_teacher_course.created_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_teacher_course.created_by IS 'user created';


--
-- Name: COLUMN ms_teacher_course.modified_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_teacher_course.modified_by IS 'user modified';


--
-- Name: COLUMN ms_teacher_course.is_deleted; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_teacher_course.is_deleted IS 'is deleted or not';


--
-- Name: ms_user; Type: TABLE; Schema: public; Owner: user
--

CREATE TABLE public.ms_user (
    id uuid NOT NULL,
    personal_id uuid NOT NULL,
    full_name text NOT NULL,
    email_address text NOT NULL,
    country character varying(50) NOT NULL,
    city character varying(100) NOT NULL,
    created_at timestamp without time zone NOT NULL,
    modified_at timestamp without time zone NOT NULL,
    created_by uuid NOT NULL,
    modified_by uuid NOT NULL,
    is_deleted boolean NOT NULL
);


ALTER TABLE public.ms_user OWNER TO "user";

--
-- Name: TABLE ms_user; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON TABLE public.ms_user IS 'table of user';


--
-- Name: COLUMN ms_user.id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user.id IS 'unique id for each user';


--
-- Name: COLUMN ms_user.personal_id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user.personal_id IS 'id for identify user in country';


--
-- Name: COLUMN ms_user.full_name; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user.full_name IS 'full name of user';


--
-- Name: COLUMN ms_user.email_address; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user.email_address IS 'email of the user';


--
-- Name: COLUMN ms_user.country; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user.country IS 'country of the user';


--
-- Name: COLUMN ms_user.city; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user.city IS 'city user live';


--
-- Name: COLUMN ms_user.created_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user.created_at IS 'date created';


--
-- Name: COLUMN ms_user.modified_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user.modified_at IS 'date modified';


--
-- Name: COLUMN ms_user.created_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user.created_by IS 'user created';


--
-- Name: COLUMN ms_user.modified_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user.modified_by IS 'user modified';


--
-- Name: COLUMN ms_user.is_deleted; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user.is_deleted IS 'is deleted or not';


--
-- Name: ms_user_account; Type: TABLE; Schema: public; Owner: user
--

CREATE TABLE public.ms_user_account (
    id uuid NOT NULL,
    user_id uuid NOT NULL,
    username text NOT NULL,
    hash_password text NOT NULL,
    created_at timestamp without time zone NOT NULL,
    modified_at timestamp without time zone NOT NULL,
    created_by uuid NOT NULL,
    modified_by uuid NOT NULL,
    is_deleted boolean NOT NULL
);


ALTER TABLE public.ms_user_account OWNER TO "user";

--
-- Name: TABLE ms_user_account; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON TABLE public.ms_user_account IS 'table of user account to login';


--
-- Name: COLUMN ms_user_account.id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_account.id IS 'unique id for each user account';


--
-- Name: COLUMN ms_user_account.user_id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_account.user_id IS 'each user has one account';


--
-- Name: COLUMN ms_user_account.username; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_account.username IS 'user account for log in';


--
-- Name: COLUMN ms_user_account.hash_password; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_account.hash_password IS 'hashed password';


--
-- Name: COLUMN ms_user_account.created_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_account.created_at IS 'date created';


--
-- Name: COLUMN ms_user_account.modified_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_account.modified_at IS 'date modified';


--
-- Name: COLUMN ms_user_account.created_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_account.created_by IS 'user created';


--
-- Name: COLUMN ms_user_account.modified_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_account.modified_by IS 'user modified';


--
-- Name: COLUMN ms_user_account.is_deleted; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_account.is_deleted IS 'is deleted or not';


--
-- Name: ms_user_course; Type: TABLE; Schema: public; Owner: user
--

CREATE TABLE public.ms_user_course (
    id uuid NOT NULL,
    user_id uuid NOT NULL,
    course_id uuid NOT NULL,
    final_grade double precision,
    status public.course_status NOT NULL,
    created_at timestamp without time zone NOT NULL,
    modified_at timestamp without time zone NOT NULL,
    created_by uuid NOT NULL,
    modified_by uuid NOT NULL,
    is_deleted boolean NOT NULL
);


ALTER TABLE public.ms_user_course OWNER TO "user";

--
-- Name: TABLE ms_user_course; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON TABLE public.ms_user_course IS 'users learn courses';


--
-- Name: COLUMN ms_user_course.id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_course.id IS 'unique id for each element';


--
-- Name: COLUMN ms_user_course.user_id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_course.user_id IS 'each student has many courses to learn';


--
-- Name: COLUMN ms_user_course.course_id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_course.course_id IS 'each course has many students learn this course';


--
-- Name: COLUMN ms_user_course.final_grade; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_course.final_grade IS 'final grade of course';


--
-- Name: COLUMN ms_user_course.status; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_course.status IS 'user status while learning this course';


--
-- Name: COLUMN ms_user_course.created_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_course.created_at IS 'date created';


--
-- Name: COLUMN ms_user_course.modified_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_course.modified_at IS 'date modified';


--
-- Name: COLUMN ms_user_course.created_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_course.created_by IS 'user created';


--
-- Name: COLUMN ms_user_course.modified_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_course.modified_by IS 'user modified';


--
-- Name: COLUMN ms_user_course.is_deleted; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_course.is_deleted IS 'is deleted or not';


--
-- Name: ms_user_question_answer; Type: TABLE; Schema: public; Owner: user
--

CREATE TABLE public.ms_user_question_answer (
    id uuid NOT NULL,
    question_id uuid NOT NULL,
    attempt_id uuid NOT NULL,
    answer_content text,
    score double precision,
    teacher_feedback text,
    created_at timestamp without time zone NOT NULL,
    modified_at timestamp without time zone NOT NULL,
    created_by uuid NOT NULL,
    modified_by uuid NOT NULL,
    is_deleted boolean NOT NULL
);


ALTER TABLE public.ms_user_question_answer OWNER TO "user";

--
-- Name: TABLE ms_user_question_answer; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON TABLE public.ms_user_question_answer IS 'user attemp the exam and answer question';


--
-- Name: COLUMN ms_user_question_answer.id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_question_answer.id IS 'unique id for each element';


--
-- Name: COLUMN ms_user_question_answer.question_id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_question_answer.question_id IS 'each question has many student did';


--
-- Name: COLUMN ms_user_question_answer.attempt_id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_question_answer.attempt_id IS 'each attemption has to do many questions';


--
-- Name: COLUMN ms_user_question_answer.answer_content; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_question_answer.answer_content IS 'answer of essay quesion';


--
-- Name: COLUMN ms_user_question_answer.score; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_question_answer.score IS 'score of this question has been graded';


--
-- Name: COLUMN ms_user_question_answer.teacher_feedback; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_question_answer.teacher_feedback IS 'feedback of teacher on this question';


--
-- Name: COLUMN ms_user_question_answer.created_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_question_answer.created_at IS 'date created';


--
-- Name: COLUMN ms_user_question_answer.modified_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_question_answer.modified_at IS 'date modified';


--
-- Name: COLUMN ms_user_question_answer.created_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_question_answer.created_by IS 'user created';


--
-- Name: COLUMN ms_user_question_answer.modified_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_question_answer.modified_by IS 'user modified';


--
-- Name: COLUMN ms_user_question_answer.is_deleted; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_question_answer.is_deleted IS 'is deleted or not';


--
-- Name: ms_user_role; Type: TABLE; Schema: public; Owner: user
--

CREATE TABLE public.ms_user_role (
    id uuid NOT NULL,
    user_id uuid NOT NULL,
    role_id uuid NOT NULL,
    created_at timestamp without time zone NOT NULL,
    modified_at timestamp without time zone NOT NULL,
    created_by uuid NOT NULL,
    modified_by uuid NOT NULL,
    is_deleted boolean NOT NULL
);


ALTER TABLE public.ms_user_role OWNER TO "user";

--
-- Name: TABLE ms_user_role; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON TABLE public.ms_user_role IS 'table of role assign to user';


--
-- Name: COLUMN ms_user_role.id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_role.id IS 'unique id for each element';


--
-- Name: COLUMN ms_user_role.user_id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_role.user_id IS 'each user has many roles';


--
-- Name: COLUMN ms_user_role.role_id; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_role.role_id IS 'each role was assigned to many users';


--
-- Name: COLUMN ms_user_role.created_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_role.created_at IS 'date created';


--
-- Name: COLUMN ms_user_role.modified_at; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_role.modified_at IS 'date modified';


--
-- Name: COLUMN ms_user_role.created_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_role.created_by IS 'user created';


--
-- Name: COLUMN ms_user_role.modified_by; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_role.modified_by IS 'user modified';


--
-- Name: COLUMN ms_user_role.is_deleted; Type: COMMENT; Schema: public; Owner: user
--

COMMENT ON COLUMN public.ms_user_role.is_deleted IS 'is deleted or not';


--
-- Data for Name: flyway_schema_history; Type: TABLE DATA; Schema: public; Owner: user
--

COPY public.flyway_schema_history (installed_rank, version, description, type, script, checksum, installed_by, installed_on, execution_time, success) FROM stdin;
1	0.00	init database	SQL	V0_00__init_database.sql	673023634	user	2025-05-25 14:58:40.888564	88	t
\.


--
-- Data for Name: ms_answer; Type: TABLE DATA; Schema: public; Owner: user
--

COPY public.ms_answer (id, question_id, content, is_correct, created_at, modified_at, created_by, modified_by, is_deleted) FROM stdin;
\.


--
-- Data for Name: ms_answer_files; Type: TABLE DATA; Schema: public; Owner: user
--

COPY public.ms_answer_files (id, user_question_answer_id, file_name, created_at, modified_at, created_by, modified_by, is_deleted) FROM stdin;
\.


--
-- Data for Name: ms_course; Type: TABLE DATA; Schema: public; Owner: user
--

COPY public.ms_course (id, name, max_students, created_at, modified_at, created_by, modified_by, is_deleted) FROM stdin;
\.


--
-- Data for Name: ms_document; Type: TABLE DATA; Schema: public; Owner: user
--

COPY public.ms_document (id, part_id, description, name, created_at, modified_at, created_by, modified_by, is_deleted) FROM stdin;
\.


--
-- Data for Name: ms_exam; Type: TABLE DATA; Schema: public; Owner: user
--

COPY public.ms_exam (id, part_id, teacher_id, title, description, begin_date, end_date, time_limit, is_published, total_score, created_at, modified_at, created_by, modified_by, is_deleted) FROM stdin;
\.


--
-- Data for Name: ms_exam_attempts; Type: TABLE DATA; Schema: public; Owner: user
--

COPY public.ms_exam_attempts (id, student_id, exam_id, final_score, start_at, submitted_at, status, teacher_comment, created_at, modified_at, created_by, modified_by, is_deleted) FROM stdin;
\.


--
-- Data for Name: ms_note; Type: TABLE DATA; Schema: public; Owner: user
--

COPY public.ms_note (id, user_course_id, part_id, content, created_at, modified_at, created_by, modified_by, is_deleted) FROM stdin;
\.


--
-- Data for Name: ms_part; Type: TABLE DATA; Schema: public; Owner: user
--

COPY public.ms_part (id, course_id, name, description, created_at, modified_at, created_by, modified_by, is_deleted) FROM stdin;
\.


--
-- Data for Name: ms_question; Type: TABLE DATA; Schema: public; Owner: user
--

COPY public.ms_question (id, exam_id, title, description, question_type, score, created_at, modified_at, created_by, modified_by, is_deleted) FROM stdin;
\.


--
-- Data for Name: ms_role; Type: TABLE DATA; Schema: public; Owner: user
--

COPY public.ms_role (id, role, created_at, modified_at, created_by, modified_by, is_deleted) FROM stdin;
\.


--
-- Data for Name: ms_selected_answer; Type: TABLE DATA; Schema: public; Owner: user
--

COPY public.ms_selected_answer (id, user_question_answer_id, answer_id, created_at, modified_at, created_by, modified_by, is_deleted) FROM stdin;
\.


--
-- Data for Name: ms_teacher_course; Type: TABLE DATA; Schema: public; Owner: user
--

COPY public.ms_teacher_course (id, teacher_id, course_id, created_at, modified_at, created_by, modified_by, is_deleted) FROM stdin;
\.


--
-- Data for Name: ms_user; Type: TABLE DATA; Schema: public; Owner: user
--

COPY public.ms_user (id, personal_id, full_name, email_address, country, city, created_at, modified_at, created_by, modified_by, is_deleted) FROM stdin;
\.


--
-- Data for Name: ms_user_account; Type: TABLE DATA; Schema: public; Owner: user
--

COPY public.ms_user_account (id, user_id, username, hash_password, created_at, modified_at, created_by, modified_by, is_deleted) FROM stdin;
\.


--
-- Data for Name: ms_user_course; Type: TABLE DATA; Schema: public; Owner: user
--

COPY public.ms_user_course (id, user_id, course_id, final_grade, status, created_at, modified_at, created_by, modified_by, is_deleted) FROM stdin;
\.


--
-- Data for Name: ms_user_question_answer; Type: TABLE DATA; Schema: public; Owner: user
--

COPY public.ms_user_question_answer (id, question_id, attempt_id, answer_content, score, teacher_feedback, created_at, modified_at, created_by, modified_by, is_deleted) FROM stdin;
\.


--
-- Data for Name: ms_user_role; Type: TABLE DATA; Schema: public; Owner: user
--

COPY public.ms_user_role (id, user_id, role_id, created_at, modified_at, created_by, modified_by, is_deleted) FROM stdin;
\.


--
-- Name: flyway_schema_history flyway_schema_history_pk; Type: CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.flyway_schema_history
    ADD CONSTRAINT flyway_schema_history_pk PRIMARY KEY (installed_rank);


--
-- Name: ms_answer_files ms_answer_files_pkey; Type: CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_answer_files
    ADD CONSTRAINT ms_answer_files_pkey PRIMARY KEY (id);


--
-- Name: ms_answer ms_answer_pkey; Type: CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_answer
    ADD CONSTRAINT ms_answer_pkey PRIMARY KEY (id);


--
-- Name: ms_course ms_course_pkey; Type: CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_course
    ADD CONSTRAINT ms_course_pkey PRIMARY KEY (id);


--
-- Name: ms_document ms_document_pkey; Type: CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_document
    ADD CONSTRAINT ms_document_pkey PRIMARY KEY (id);


--
-- Name: ms_exam_attempts ms_exam_attempts_pkey; Type: CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_exam_attempts
    ADD CONSTRAINT ms_exam_attempts_pkey PRIMARY KEY (id);


--
-- Name: ms_exam ms_exam_pkey; Type: CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_exam
    ADD CONSTRAINT ms_exam_pkey PRIMARY KEY (id);


--
-- Name: ms_note ms_note_pkey; Type: CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_note
    ADD CONSTRAINT ms_note_pkey PRIMARY KEY (id);


--
-- Name: ms_part ms_part_pkey; Type: CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_part
    ADD CONSTRAINT ms_part_pkey PRIMARY KEY (id);


--
-- Name: ms_question ms_question_pkey; Type: CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_question
    ADD CONSTRAINT ms_question_pkey PRIMARY KEY (id);


--
-- Name: ms_role ms_role_pkey; Type: CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_role
    ADD CONSTRAINT ms_role_pkey PRIMARY KEY (id);


--
-- Name: ms_selected_answer ms_selected_answer_pkey; Type: CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_selected_answer
    ADD CONSTRAINT ms_selected_answer_pkey PRIMARY KEY (id);


--
-- Name: ms_teacher_course ms_teacher_course_pkey; Type: CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_teacher_course
    ADD CONSTRAINT ms_teacher_course_pkey PRIMARY KEY (id);


--
-- Name: ms_user_account ms_user_account_pkey; Type: CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_user_account
    ADD CONSTRAINT ms_user_account_pkey PRIMARY KEY (id);


--
-- Name: ms_user_account ms_user_account_user_id_key; Type: CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_user_account
    ADD CONSTRAINT ms_user_account_user_id_key UNIQUE (user_id);


--
-- Name: ms_user_course ms_user_course_pkey; Type: CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_user_course
    ADD CONSTRAINT ms_user_course_pkey PRIMARY KEY (id);


--
-- Name: ms_user ms_user_pkey; Type: CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_user
    ADD CONSTRAINT ms_user_pkey PRIMARY KEY (id);


--
-- Name: ms_user_question_answer ms_user_question_answer_pkey; Type: CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_user_question_answer
    ADD CONSTRAINT ms_user_question_answer_pkey PRIMARY KEY (id);


--
-- Name: ms_user_role ms_user_role_pkey; Type: CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_user_role
    ADD CONSTRAINT ms_user_role_pkey PRIMARY KEY (id);


--
-- Name: flyway_schema_history_s_idx; Type: INDEX; Schema: public; Owner: user
--

CREATE INDEX flyway_schema_history_s_idx ON public.flyway_schema_history USING btree (success);


--
-- Name: ms_selected_answer FK_answer_id_ms_selected_answer; Type: FK CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_selected_answer
    ADD CONSTRAINT "FK_answer_id_ms_selected_answer" FOREIGN KEY (answer_id) REFERENCES public.ms_answer(id);


--
-- Name: ms_user_question_answer FK_attempt_id_ms_user_question_answer; Type: FK CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_user_question_answer
    ADD CONSTRAINT "FK_attempt_id_ms_user_question_answer" FOREIGN KEY (attempt_id) REFERENCES public.ms_exam_attempts(id);


--
-- Name: ms_part FK_course_id_ms_part; Type: FK CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_part
    ADD CONSTRAINT "FK_course_id_ms_part" FOREIGN KEY (course_id) REFERENCES public.ms_course(id);


--
-- Name: ms_teacher_course FK_course_id_ms_teacher_course; Type: FK CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_teacher_course
    ADD CONSTRAINT "FK_course_id_ms_teacher_course" FOREIGN KEY (course_id) REFERENCES public.ms_course(id);


--
-- Name: ms_user_course FK_course_id_ms_user_course; Type: FK CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_user_course
    ADD CONSTRAINT "FK_course_id_ms_user_course" FOREIGN KEY (course_id) REFERENCES public.ms_course(id);


--
-- Name: ms_exam_attempts FK_exam_id_ms_exam_attempts; Type: FK CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_exam_attempts
    ADD CONSTRAINT "FK_exam_id_ms_exam_attempts" FOREIGN KEY (exam_id) REFERENCES public.ms_exam(id);


--
-- Name: ms_question FK_exam_id_ms_question; Type: FK CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_question
    ADD CONSTRAINT "FK_exam_id_ms_question" FOREIGN KEY (exam_id) REFERENCES public.ms_exam(id);


--
-- Name: ms_document FK_part_id_ms_document; Type: FK CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_document
    ADD CONSTRAINT "FK_part_id_ms_document" FOREIGN KEY (part_id) REFERENCES public.ms_part(id);


--
-- Name: ms_exam FK_part_id_ms_exam; Type: FK CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_exam
    ADD CONSTRAINT "FK_part_id_ms_exam" FOREIGN KEY (part_id) REFERENCES public.ms_part(id);


--
-- Name: ms_note FK_part_id_ms_note; Type: FK CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_note
    ADD CONSTRAINT "FK_part_id_ms_note" FOREIGN KEY (part_id) REFERENCES public.ms_part(id);


--
-- Name: ms_answer FK_question_id_ms_answer; Type: FK CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_answer
    ADD CONSTRAINT "FK_question_id_ms_answer" FOREIGN KEY (question_id) REFERENCES public.ms_question(id);


--
-- Name: ms_user_question_answer FK_question_id_ms_user_question_answer; Type: FK CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_user_question_answer
    ADD CONSTRAINT "FK_question_id_ms_user_question_answer" FOREIGN KEY (question_id) REFERENCES public.ms_question(id);


--
-- Name: ms_user_role FK_role_id_ms_user_role; Type: FK CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_user_role
    ADD CONSTRAINT "FK_role_id_ms_user_role" FOREIGN KEY (role_id) REFERENCES public.ms_role(id);


--
-- Name: ms_exam_attempts FK_student_id_ms_exam_attempts; Type: FK CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_exam_attempts
    ADD CONSTRAINT "FK_student_id_ms_exam_attempts" FOREIGN KEY (student_id) REFERENCES public.ms_user(id);


--
-- Name: ms_exam FK_teacher_id_ms_exam; Type: FK CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_exam
    ADD CONSTRAINT "FK_teacher_id_ms_exam" FOREIGN KEY (teacher_id) REFERENCES public.ms_user(id);


--
-- Name: ms_teacher_course FK_teacher_id_ms_teacher_course; Type: FK CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_teacher_course
    ADD CONSTRAINT "FK_teacher_id_ms_teacher_course" FOREIGN KEY (teacher_id) REFERENCES public.ms_user(id);


--
-- Name: ms_note FK_user_course_id_ms_note; Type: FK CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_note
    ADD CONSTRAINT "FK_user_course_id_ms_note" FOREIGN KEY (user_course_id) REFERENCES public.ms_user_course(id);


--
-- Name: ms_user_account FK_user_id_ms_user_account; Type: FK CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_user_account
    ADD CONSTRAINT "FK_user_id_ms_user_account" FOREIGN KEY (user_id) REFERENCES public.ms_user(id);


--
-- Name: ms_user_course FK_user_id_ms_user_course; Type: FK CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_user_course
    ADD CONSTRAINT "FK_user_id_ms_user_course" FOREIGN KEY (user_id) REFERENCES public.ms_user(id);


--
-- Name: ms_user_role FK_user_id_ms_user_role; Type: FK CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_user_role
    ADD CONSTRAINT "FK_user_id_ms_user_role" FOREIGN KEY (user_id) REFERENCES public.ms_user(id);


--
-- Name: ms_answer_files FK_user_question_answer_id_ms_answer_files; Type: FK CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_answer_files
    ADD CONSTRAINT "FK_user_question_answer_id_ms_answer_files" FOREIGN KEY (user_question_answer_id) REFERENCES public.ms_user_question_answer(id);


--
-- Name: ms_selected_answer FK_user_question_answer_id_ms_selected_answer; Type: FK CONSTRAINT; Schema: public; Owner: user
--

ALTER TABLE ONLY public.ms_selected_answer
    ADD CONSTRAINT "FK_user_question_answer_id_ms_selected_answer" FOREIGN KEY (user_question_answer_id) REFERENCES public.ms_user_question_answer(id);


--
-- PostgreSQL database dump complete
--

