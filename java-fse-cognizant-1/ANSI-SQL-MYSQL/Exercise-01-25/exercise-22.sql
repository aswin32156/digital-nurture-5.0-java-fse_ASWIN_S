SELECT u.user_id, u.full_name, e.event_id, e.title, COUNT(*) AS registration_count
FROM Registrations r
JOIN Users u ON r.user_id = u.user_id
JOIN Events e ON r.event_id = e.event_id
GROUP BY u.user_id, u.full_name, e.event_id, e.title
HAVING COUNT(*) > 1;