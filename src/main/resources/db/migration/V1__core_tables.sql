CREATE TABLE employees (
  employee_id TEXT PRIMARY KEY,
  full_name   TEXT NOT NULL,
  department_id TEXT,
  status      TEXT NOT NULL DEFAULT 'ACTIVE'
);

CREATE TABLE geofences (
  geofence_id  TEXT PRIMARY KEY,
  name         TEXT NOT NULL,
  center_lat   DOUBLE PRECISION,
  center_lon   DOUBLE PRECISION,
  radius_m     INTEGER,
  polygon_geojson JSONB,
  active       BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE employee_geofences (
  employee_id TEXT NOT NULL REFERENCES employees(employee_id),
  geofence_id TEXT NOT NULL REFERENCES geofences(geofence_id),
  PRIMARY KEY (employee_id, geofence_id)
);

CREATE TABLE clock_events (
  punch_id         TEXT PRIMARY KEY,
  employee_id      TEXT NOT NULL REFERENCES employees(employee_id),
  type             TEXT NOT NULL CHECK (type IN ('IN','OUT','BREAK_START','BREAK_END')),
  ts_utc           TIMESTAMPTZ NOT NULL,
  tz               TEXT NOT NULL,
  source           TEXT NOT NULL CHECK (source IN ('WEB','MOBILE','TERMINAL')),
  geo_lat          DOUBLE PRECISION,
  geo_lon          DOUBLE PRECISION,
  geo_accuracy_m   DOUBLE PRECISION,
  geofence_id      TEXT REFERENCES geofences(geofence_id),
  geofence_ok      BOOLEAN,
  signature_sha256 TEXT,
  signature_ref    TEXT,
  comment          TEXT,
  client_ip        INET,
  user_agent       TEXT,
  incidences       JSONB NOT NULL DEFAULT '[]'::jsonb,
  policy_hash      TEXT,
  created_by       TEXT NOT NULL,
  created_at       TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE INDEX IF NOT EXISTS idx_clock_events_emp_ts ON clock_events (employee_id, ts_utc DESC);
CREATE INDEX IF NOT EXISTS idx_clock_events_incidences ON clock_events USING GIN (incidences);
