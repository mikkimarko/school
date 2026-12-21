ALTER TABLE student
ADD CONSTRAINT student_age_check CHECK (age >= 16);


ALTER TABLE student
ALTER COLUMN name SET NOT NULL;

ALTER TABLE student
ADD CONSTRAINT student_name_unique UNIQUE (name);


ALTER TABLE faculty
ADD CONSTRAINT faculty_name_colour_unique UNIQUE (name, colour);


ALTER TABLE student
ALTER COLUMN age SET DEFAULT 20;