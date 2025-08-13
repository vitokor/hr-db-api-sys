CREATE TABLE shift_templates (
  shift_id      TEXT PRIMARY KEY,
  name          TEXT NOT NULL,
  start_time    TIME NOT NULL,
  end_time      TIME NOT NULL,
  break_minutes INTEGER NOT NULL DEFAULT 0
);

CREATE TABLE employee_shifts (
  employee_id   TEXT NOT NULL REFERENCES employees(employee_id),
  valid_from    DATE NOT NULL,
  valid_to      DATE,
  shift_id      TEXT NOT NULL REFERENCES shift_templates(shift_id),
  PRIMARY KEY (employee_id, valid_from)
);
