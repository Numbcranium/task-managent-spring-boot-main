
CREATE TABLE IF NOT EXISTS profile_images (
  id BIGSERIAL PRIMARY KEY,
  user_id BIGINT NOT NULL,
  url TEXT NOT NULL,
  public_id VARCHAR(500) NOT NULL,
  file_type VARCHAR(100),
  file_size BIGINT,
  uploaded_at TIMESTAMP DEFAULT NOW()
);

ALTER TABLE users
  ADD COLUMN IF NOT EXISTS profile_image_id BIGINT;
