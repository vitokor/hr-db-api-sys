INSERT INTO policies (scope_type, payload, created_by)
VALUES ('GLOBAL', '{
  "timezone":"Europe/Madrid",
  "punch_window":{"early_in_grace_min":30,"late_in_grace_min":120,"early_out_grace_min":0,"late_out_grace_min":60},
  "geofence_policy":{"required":true,"min_accuracy_m":50,"allow_without_gps_with_comment":true},
  "duplicate_policy":{"min_seconds_between_same_type":60,"forbid_in_in":true,"forbid_out_out":true},
  "signature_policy":{"per_punch_required":true,"monthly_required":false},
  "offline_policy":{"allow_offline_capture":true,"max_offline_age_minutes":1440}
}', 'seed') ON CONFLICT DO NOTHING;

INSERT INTO shift_templates (shift_id, name, start_time, end_time, break_minutes)
VALUES ('STD_8H', 'Turno estándar 8h', '09:00', '17:00', 30)
ON CONFLICT DO NOTHING;
