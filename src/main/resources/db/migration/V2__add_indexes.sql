-- Add indexes for performance optimization
-- These indexes improve query performance for frequently searched columns

-- Index for searching devices by brand
CREATE INDEX idx_devices_brand ON devices(brand);

-- Index for searching devices by state
CREATE INDEX idx_devices_state ON devices(state);

-- Composite index for searching by brand and state together
CREATE INDEX idx_devices_brand_state ON devices(brand, state);

-- Index for creation_time (useful for sorting and time-based queries)
CREATE INDEX idx_devices_creation_time ON devices(creation_time DESC);

-- Add comments to indexes
COMMENT ON INDEX idx_devices_brand IS 'Index to optimize queries filtering by brand';
COMMENT ON INDEX idx_devices_state IS 'Index to optimize queries filtering by state';
COMMENT ON INDEX idx_devices_brand_state IS 'Composite index for queries filtering by both brand and state';
COMMENT ON INDEX idx_devices_creation_time IS 'Index to optimize queries sorting by creation time';
