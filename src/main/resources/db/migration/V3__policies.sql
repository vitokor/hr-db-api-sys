CREATE TYPE policy_scope AS ENUM ('GLOBAL','COMPANY','CENTER','DEPARTMENT','JOB_PROFILE','EMPLOYEE');

CREATE TABLE policies (
  policy_id   BIGSERIAL PRIMARY KEY,
  scope_type  policy_scope NOT NULL,
  scope_id    TEXT,
  version     INTEGER NOT NULL DEFAULT 1,
  valid_from  DATE NOT NULL DEFAULT CURRENT_DATE,
  valid_to    DATE,
  payload     JSONB NOT NULL,
  is_active   BOOLEAN NOT NULL DEFAULT TRUE,
  created_by  TEXT NOT NULL,
  created_at  TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE INDEX idx_policies_scope ON policies (scope_type, scope_id);
CREATE INDEX idx_policies_validity ON policies (valid_from, COALESCE(valid_to, '9999-12-31'));
