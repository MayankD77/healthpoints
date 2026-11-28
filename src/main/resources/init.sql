--
-- -- =====================================
-- -- 1. EVENT DATA
-- -- =====================================
--
-- INSERT INTO event (event_id, event_description, event_points_value)
-- VALUES
--     (1001, 'Daily Walking', 500),
--     (1002, 'Gym Activity', 1000),
--     (1003, 'Health Assessment', 750)
--     ON CONFLICT (event_id) DO NOTHING;
--
--
-- =====================================
-- 2. MEMBER DATA
-- =====================================

INSERT INTO market (market_id, market_name)
VALUES
    (70, 'Thailand')
     ON CONFLICT (market_id) DO NOTHING;

INSERT INTO member (member_id, name, email, password, market_id)
VALUES
    (1, 'Aman', 'aman@gmail.com', 'aman123', 70),
    (2, 'Rahul', 'rahul@gmail.com', 'rahul123', 70),
    (3, 'Priya', 'priya@gmail.com', 'priya123', 70)
    ON CONFLICT (member_id) DO NOTHING;


-- -- =====================================
-- -- 3. POINT DATA
-- -- =====================================
--
-- INSERT INTO points
-- (points_id, member_id, event_id, total_points, points_description)
-- VALUES
--     (101, 1, 1001, 500, 'Aman completed daily walking'),
--     (102, 2, 1001, 500, 'Rahul completed daily walking'),
--     (103, 3, 1001, 500, 'Priya completed daily walking'),
--
--     (104, 1, 1002, 1000, 'Aman completed gym activity'),
--     (105, 2, 1002, 1000, 'Rahul completed gym activity'),
--
--     (106, 1, 1003, 750, 'Aman completed health assessment')
--     ON CONFLICT (points_id) DO NOTHING;
