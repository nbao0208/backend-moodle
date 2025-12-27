DO
$$
    BEGIN
        ALTER TABLE "ms_document"
            ADD COLUMN status VARCHAR(50) NOT NULL ;

        ALTER TABLE "ms_answer_files"
            ADD COLUMN status VARCHAR(50) NOT NULL ;
    END
$$