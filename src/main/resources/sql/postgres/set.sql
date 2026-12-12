INSERT INTO sprint_modifiers
VALUES (?, ?)
ON CONFLICT(uuid)
DO UPDATE SET modifier = EXCLUDED.modifier;