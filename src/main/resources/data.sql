-- vendors first (safe to keep fixed ids)
INSERT INTO vendors (id,vendor,region,rating,story) VALUES
(1,'SpiceCo','Hyderabad',4.6,'Family-run spice merchant'),
(2,'DailyFresh','Hyderabad',4.2,'Everyday essentials'),
(3,'KiranaMart','Hyderabad',4.0,'Neighborhood favorite')
ON CONFLICT (id) DO NOTHING;

-- products
INSERT INTO products (id,name,category,unit,price,region,vendor,stock,description) VALUES
(1,'Basmati Rice','Grains','1 kg',129.0,'Hyderabad','SpiceCo',200,'Premium long grain'),
(2,'Sunflower Oil','Oils','1 L',159.0,'Hyderabad','DailyFresh',120,'Refined cooking oil'),
(3,'Sugar','Staples','1 kg',54.0,'Hyderabad','KiranaMart',300,'Fine granulated')
ON CONFLICT (id) DO NOTHING;

-- products/vendors you already had …

-- price history
INSERT INTO price_history (item,vendor,ts,price) VALUES
('basmati rice','SpiceCo','2025-10-01T00:00:00Z',129.0),
('basmati rice','SpiceCo','2025-10-15T00:00:00Z',135.0),
('basmati rice','SpiceCo','2025-11-01T00:00:00Z',132.0);

