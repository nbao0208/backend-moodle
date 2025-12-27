DO
$$
    BEGIN
        ALTER TABLE "ms_answer_files"
        RENAME COLUMN google_drive_file_id TO get_file_info;
        ALTER TABLE "ms_document"
        RENAME COLUMN google_drive_file_id TO get_file_info;
    END
$$