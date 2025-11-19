-- data.sql — canonical seed data for LiveMART
-- Safe to run multiple times (uses ON CONFLICT DO NOTHING)

-- Vendors (fixed IDs safe to keep for demo)
INSERT INTO vendors (id, vendor, region, rating, story) VALUES
  (1, 'SpiceCo', 'Hyderabad', 4.6, 'Family-run spice merchant'),
  (2, 'DailyFresh', 'Hyderabad', 4.2, 'Everyday essentials and dairy'),
  (3, 'KiranaMart', 'Hyderabad', 4.0, 'Neighborhood favorites'),
  (4, 'FreshFarm', 'Bangalore', 4.5, 'Farm-to-home fresh vegetables'),
  (5, 'Kochi Organics', 'Kochi', 4.7, 'Organic coastal produce')
ON CONFLICT (id) DO NOTHING;

-- Products (use ON CONFLICT on id so seeding is idempotent)
INSERT INTO products (id, name, category, unit, price, region, vendor, stock, description) VALUES
  (1, 'Basmati Rice', 'Grains', '1 kg', 129.0, 'Hyderabad', 'SpiceCo', 189, 'Premium long-grain basmati rice'),
  (2, 'Tur Dal', 'Dal', '1 kg', 145.0, 'Hyderabad', 'SpiceCo', 120, 'Polished tur dal'),
  (3, 'Red Chilli Powder', 'Spices', '500 g', 110.0, 'Hyderabad', 'SpiceCo', 80, 'Fiery chilli powder'),
  (4, 'Sunflower Oil', 'Oils', '1 L', 159.0, 'Hyderabad', 'DailyFresh', 120, 'Refined sunflower oil'),
  (5, 'Wheat Flour', 'Staples', '5 kg', 265.0, 'Hyderabad', 'DailyFresh', 90, 'Multi-purpose wheat flour'),
  (6, 'Milk', 'Dairy', '1 L', 65.5, 'Hyderabad', 'DailyFresh', 200, 'Toned milk'),
  (7, 'Eggs (12 pcs)', 'Non-veg', '12 pcs', 78.0, 'Hyderabad', 'DailyFresh', 150, 'Farm-fresh eggs'),
  (8, 'Sugar', 'Staples', '1 kg', 54.0, 'Hyderabad', 'KiranaMart', 300, 'Fine granulated sugar'),
  (9, 'Jaggery Cubes', 'Staples', '1 kg', 98.0, 'Hyderabad', 'KiranaMart', 140, 'Traditional jaggery'),
  (10, 'Chicken Breast', 'Non-veg', '500 g', 189.0, 'Hyderabad', 'KiranaMart', 75, 'Boneless chicken breast fillets'),
  (11, 'Tomatoes', 'Vegetables', '1 kg', 36.0, 'Bangalore', 'FreshFarm', 220, 'Fresh local tomatoes'),
  (12, 'Onions', 'Vegetables', '1 kg', 42.0, 'Bangalore', 'FreshFarm', 210, 'Everyday cooking onions'),
  (13, 'Coriander Leaves', 'Vegetables', '100 g', 15.0, 'Bangalore', 'FreshFarm', 90, 'Fresh coriander bunch'),
  (14, 'Matta Rice', 'Grains', '1 kg', 75.0, 'Kochi', 'Kochi Organics', 160, 'Kerala red matta rice'),
  (15, 'Coconut Oil', 'Oils', '1 L', 210.0, 'Kochi', 'Kochi Organics', 95, 'Cold-pressed coconut oil'),
  (16, 'Bananas (Nendran)', 'Fruits', '1 kg', 58.0, 'Kochi', 'Kochi Organics', 130, 'Nendran bananas'),
  (17, 'Basmati Rice - Extra', 'Grains', '5 kg', 599.0, 'Hyderabad', 'SpiceCo', 50, 'Bulk premium basmati'),
  (18, 'Sunflower Oil - Extra', 'Oils', '5 L', 699.0, 'Hyderabad', 'DailyFresh', 30, 'Bulk cooking oil')
ON CONFLICT (id) DO NOTHING;

-- Optional price history to support /api/v1/price-history
INSERT INTO price_history (item, vendor, ts, price) VALUES
  ('basmati rice', 'SpiceCo', '2025-10-01T00:00:00Z', 129.0),
  ('basmati rice', 'SpiceCo', '2025-10-15T00:00:00Z', 135.0),
  ('basmati rice', 'SpiceCo', '2025-11-01T00:00:00Z', 132.0)
ON CONFLICT DO NOTHING;

-- Notes:
-- 1) This file is idempotent: re-running it will not duplicate rows because of ON CONFLICT clauses.
-- 2) If your products table has a different column naming (e.g. calories_per_100g), update the column list accordingly.
-- 3) Keep schema.sql disabled (you already renamed to schema.ignore). Use this data.sql to seed demo data.
-- 4) To apply manually using psql (if installed):
--    psql -U <user> -d <db> -f data.sql
-- 5) If you prefer to push this to git, copy this file into src/main/resources/data.sql (or project root) and commit.