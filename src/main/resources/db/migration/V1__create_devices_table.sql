-- Create devices table
-- This migration creates the main devices table with all required fields and constraints

CREATE TABLE devices (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(255) NOT NULL,
    brand VARCHAR(255) NOT NULL,
    state VARCHAR(20) NOT NULL,
    creation_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_modified_time TIMESTAMP,
    version BIGINT DEFAULT 0,
    CONSTRAINT check_device_state CHECK (state IN ('AVAILABLE', 'IN_USE', 'INACTIVE'))
);

-- Add comment to table
COMMENT ON TABLE devices IS 'Table to store device information';

-- Add comments to columns
COMMENT ON COLUMN devices.id IS 'Unique identifier for the device';
COMMENT ON COLUMN devices.name IS 'Name of the device';
COMMENT ON COLUMN devices.brand IS 'Brand/manufacturer of the device';
COMMENT ON COLUMN devices.state IS 'Current state of the device: AVAILABLE, IN_USE, or INACTIVE';
COMMENT ON COLUMN devices.creation_time IS 'Timestamp when the device was created (immutable)';
COMMENT ON COLUMN devices.last_modified_time IS 'Timestamp of the last modification';
COMMENT ON COLUMN devices.version IS 'Version number for optimistic locking';
