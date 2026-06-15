-- =============================================
--  BeCare – V2__add_credentials.sql
--  Adiciona suporte a autenticação com senha
-- =============================================

ALTER TABLE users ADD COLUMN password_hash VARCHAR(200);
ALTER TABLE users ADD COLUMN role          VARCHAR(20) NOT NULL DEFAULT 'ROLE_USER';
