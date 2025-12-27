DO
$$
    BEGIN
        ALTER TABLE "ms_document"
            ADD COLUMN google_drive_file_id TEXT;

        ALTER TABLE "ms_answer_files"
            ADD COLUMN google_drive_file_id TEXT;
    END
$$