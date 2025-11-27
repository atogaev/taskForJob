CREATE OR REPLACE FUNCTION calculate_late_minutes()
    RETURNS TRIGGER AS $$
DECLARE
    working_time TIME;
    arrival TIME;
    diff_minutes INTEGER;
BEGIN

    SELECT work_start_time
    INTO working_time
    FROM work_rules
    WHERE visible = TRUE
    LIMIT 1;

    IF working_time IS NULL THEN
        NEW.delay_time := '00:00:00';
        RETURN NEW;
    END IF;

    arrival := NEW.arrival_time::time;

    IF arrival IS NOT NULL THEN
        IF arrival > working_time THEN

            diff_minutes := EXTRACT(EPOCH FROM (arrival - working_time)) / 60;

            NEW.delay_time := (diff_minutes || ' minutes')::interval;
        ELSE
            NEW.delay_time := '00:00:00';
        END IF;
    END IF;

    RETURN NEW;
END;
$$ LANGUAGE plpgsql;


CREATE OR REPLACE TRIGGER tr_calculate_late
    BEFORE INSERT ON working_day_info
    FOR EACH ROW
EXECUTE FUNCTION calculate_late_minutes();
