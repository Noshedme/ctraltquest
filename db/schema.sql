-- Crea la base de datos (opcional, hazlo manualmente en pgAdmin si prefieres)
CREATE DATABASE ctrlaltquest_db;
-- Tabla para Usuarios (Perfil principal en Ctrl+Alt+Quest)
CREATE TABLE users (
    id SERIAL PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL, -- Hasheado con BCrypt
    avatar VARCHAR(255), -- URL o path a imagen
    selected_class_id INTEGER, -- FK a classes
    level INTEGER DEFAULT 1,
    current_xp INTEGER DEFAULT 0,
    total_xp INTEGER DEFAULT 0,
    coins INTEGER DEFAULT 0,
    health_streak INTEGER DEFAULT 0,
    total_play_time INTERVAL DEFAULT '0 seconds',
    last_sync TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
-- Tabla para Historial de Contraseñas (para auditoría de cambios de password)
CREATE TABLE password_history (
    id SERIAL PRIMARY KEY,
    user_id INTEGER NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    changed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);
-- Tabla para Logs de Inicios de Sesión (Audit de logins)
CREATE TABLE login_logs (
    id SERIAL PRIMARY KEY,
    user_id INTEGER NOT NULL,
    login_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    ip_address VARCHAR(45), -- IPv4 o IPv6
    device_info TEXT, -- e.g., "Windows 10, Chrome"
    success BOOLEAN NOT NULL,
    failure_reason TEXT, -- e.g., "Contraseña incorrecta"
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);
-- Tabla para Clases (e.g., Programador, Escritor)
CREATE TABLE classes (
    id SERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    description TEXT,
    bonus_xp_per_category JSONB,
    missions_exclusive JSONB,
    skins_unlockable JSONB
);
ALTER TABLE users ADD CONSTRAINT fk_user_class FOREIGN KEY (selected_class_id) REFERENCES classes(id) ON DELETE SET NULL;
-- Tabla para Aplicaciones Monitoreadas (Apps específicas como Office, navegadores)
CREATE TABLE apps (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL, -- e.g., 'Microsoft Word', 'Google Chrome'
    category VARCHAR(50), -- e.g., 'office', 'navegador', 'ide'
    executable_path VARCHAR(255), -- Path para detección
    is_productive BOOLEAN DEFAULT TRUE
);
-- Tabla para Misiones (Detalladas)
CREATE TABLE missions (
    id SERIAL PRIMARY KEY,
    user_id INTEGER NOT NULL,
    title VARCHAR(100) NOT NULL,
    category VARCHAR(50),
    difficulty VARCHAR(20),
    xp_reward INTEGER,
    coin_reward INTEGER,
    trigger_type VARCHAR(50),
    conditions JSONB NOT NULL, -- e.g., {"app_id": 1, "duration": "30min"}
    is_manual BOOLEAN DEFAULT FALSE,
    is_daily BOOLEAN DEFAULT FALSE,
    is_weekly BOOLEAN DEFAULT FALSE,
    progress INTEGER DEFAULT 0,
    completed BOOLEAN DEFAULT FALSE,
    completed_at TIMESTAMP,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);
-- Tabla para Item Rewards de Misiones (Muchos-a-Muchos)
CREATE TABLE mission_item_rewards (
    mission_id INTEGER NOT NULL,
    item_id INTEGER NOT NULL,
    quantity INTEGER DEFAULT 1,
    PRIMARY KEY (mission_id, item_id)
    -- FKs agregadas abajo
);
-- Tabla para Logros
CREATE TABLE achievements (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description TEXT NOT NULL,
    condition JSONB NOT NULL,
    xp_reward INTEGER,
    coin_reward INTEGER
);
-- Tabla para User Achievements (Desbloqueos)
CREATE TABLE user_achievements (
    id SERIAL PRIMARY KEY,
    user_id INTEGER NOT NULL,
    achievement_id INTEGER NOT NULL,
    unlocked_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (achievement_id) REFERENCES achievements(id) ON DELETE CASCADE
);
-- Tabla para Achievement Item Rewards
CREATE TABLE achievement_item_rewards (
    achievement_id INTEGER NOT NULL,
    item_id INTEGER NOT NULL,
    quantity INTEGER DEFAULT 1,
    PRIMARY KEY (achievement_id, item_id)
    -- FKs agregadas abajo
);
-- Tabla para Jefes
CREATE TABLE bosses (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description TEXT,
    mechanic VARCHAR(50),
    hp INTEGER NOT NULL,
    spawn_reason VARCHAR(100),
    xp_reward INTEGER,
    coin_reward INTEGER
);
-- Tabla para User Boss Encounters (Encuentros detallados)
CREATE TABLE user_boss_encounters (
    id SERIAL PRIMARY KEY,
    user_id INTEGER NOT NULL,
    boss_id INTEGER NOT NULL,
    spawn_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    defeated BOOLEAN DEFAULT FALSE,
    defeated_at TIMESTAMP,
    hp_remaining INTEGER,
    actions_taken JSONB, -- e.g., {"clics": 100, "tipeo": "texto"}
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (boss_id) REFERENCES bosses(id) ON DELETE CASCADE
);
-- Tabla para Boss Item Rewards
CREATE TABLE boss_item_rewards (
    boss_id INTEGER NOT NULL,
    item_id INTEGER NOT NULL,
    quantity INTEGER DEFAULT 1,
    PRIMARY KEY (boss_id, item_id)
    -- FKs agregadas abajo
);
-- Tabla para Items
CREATE TABLE items (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    type VARCHAR(50), -- e.g., 'cosmetic', 'boost'
    description TEXT,
    effect JSONB,
    duration INTERVAL,
    rarity VARCHAR(20),
    price INTEGER,
    icon_path VARCHAR(255)
);
-- Tabla para User Inventory
CREATE TABLE user_inventory (
    id SERIAL PRIMARY KEY,
    user_id INTEGER NOT NULL,
    item_id INTEGER NOT NULL,
    quantity INTEGER DEFAULT 1,
    equipped BOOLEAN DEFAULT FALSE,
    acquired_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (item_id) REFERENCES items(id) ON DELETE CASCADE
);
-- Tabla para Transacciones de Coins (Historial de ganancias/gastos)
CREATE TABLE coin_transactions (
    id SERIAL PRIMARY KEY,
    user_id INTEGER NOT NULL,
    amount INTEGER NOT NULL,
    reason VARCHAR(100), -- e.g., 'Misión completada', 'Compra item'
    transaction_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);
-- Tabla para Historial de XP (Cambios en XP)
CREATE TABLE xp_history (
    id SERIAL PRIMARY KEY,
    user_id INTEGER NOT NULL,
    amount INTEGER NOT NULL,
    reason VARCHAR(100), -- e.g., 'Subida de nivel', 'Recompensa logro'
    change_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);
-- Tabla para Eventos (Salud, diarios, etc.)
CREATE TABLE events (
    id SERIAL PRIMARY KEY,
    type VARCHAR(50) NOT NULL,
    description TEXT,
    trigger JSONB,
    user_id INTEGER,
    occurred_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    handled BOOLEAN DEFAULT FALSE,
    outcome JSONB, -- e.g., {"success": true, "reward": 50}
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE SET NULL
);
-- Tabla para Logs de Actividad General (Sesiones diarias)
CREATE TABLE activity_sessions (
    id SERIAL PRIMARY KEY,
    user_id INTEGER NOT NULL,
    session_start TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    session_end TIMESTAMP,
    total_screen_time INTERVAL,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);
-- Tabla para Uso de Apps (Detallado por sesión)
CREATE TABLE app_usage_logs (
    id SERIAL PRIMARY KEY,
    session_id INTEGER NOT NULL,
    app_id INTEGER NOT NULL,
    start_time TIMESTAMP,
    end_time TIMESTAMP,
    duration INTERVAL,
    productive_time INTERVAL, -- Tiempo efectivo vs. inactivo
    FOREIGN KEY (session_id) REFERENCES activity_sessions(id) ON DELETE CASCADE,
    FOREIGN KEY (app_id) REFERENCES apps(id) ON DELETE SET NULL
);
-- Tabla para Navegación Web (Dominios visitados)
CREATE TABLE browser_logs (
    id SERIAL PRIMARY KEY,
    session_id INTEGER NOT NULL,
    app_id INTEGER, -- FK a apps si es navegador
    domain VARCHAR(255) NOT NULL,
    visit_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    duration INTERVAL,
    is_productive BOOLEAN,
    FOREIGN KEY (session_id) REFERENCES activity_sessions(id) ON DELETE CASCADE,
    FOREIGN KEY (app_id) REFERENCES apps(id) ON DELETE SET NULL
);
-- Tabla para Logs de Teclado (Tipeo, palabras)
CREATE TABLE keyboard_logs (
    id SERIAL PRIMARY KEY,
    session_id INTEGER NOT NULL,
    keys_typed INTEGER,
    words_typed INTEGER,
    app_id INTEGER, -- App donde ocurrió
    log_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (session_id) REFERENCES activity_sessions(id) ON DELETE CASCADE,
    FOREIGN KEY (app_id) REFERENCES apps(id) ON DELETE SET NULL
);
-- Tabla para Logs de Mouse (Clics, movimientos)
CREATE TABLE mouse_logs (
    id SERIAL PRIMARY KEY,
    session_id INTEGER NOT NULL,
    mouse_clicks INTEGER,
    mouse_movements INTEGER, -- Distancia o conteo
    app_id INTEGER,
    log_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (session_id) REFERENCES activity_sessions(id) ON DELETE CASCADE,
    FOREIGN KEY (app_id) REFERENCES apps(id) ON DELETE SET NULL
);
-- Tabla para Logs de Archivos (Creaciones, cambios)
CREATE TABLE file_logs (
    id SERIAL PRIMARY KEY,
    session_id INTEGER NOT NULL,
    file_path VARCHAR(255),
    action VARCHAR(50), -- e.g., 'creado', 'modificado', 'eliminado'
    file_type VARCHAR(50), -- e.g., 'docx', 'jpg'
    log_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (session_id) REFERENCES activity_sessions(id) ON DELETE CASCADE
);
-- Tabla para Logs de Builds/Compilaciones (Para IDEs)
CREATE TABLE build_logs (
    id SERIAL PRIMARY KEY,
    session_id INTEGER NOT NULL,
    app_id INTEGER NOT NULL, -- e.g., IntelliJ
    success BOOLEAN,
    errors_count INTEGER,
    log_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (session_id) REFERENCES activity_sessions(id) ON DELETE CASCADE,
    FOREIGN KEY (app_id) REFERENCES apps(id) ON DELETE SET NULL
);
-- Tabla para Notificaciones Enviadas (Motivacionales, recordatorios)
CREATE TABLE notifications (
    id SERIAL PRIMARY KEY,
    user_id INTEGER NOT NULL,
    message TEXT NOT NULL,
    type VARCHAR(50), -- e.g., 'motivacional', 'recordatorio'
    sent_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    read BOOLEAN DEFAULT FALSE,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);
-- Tabla para Configuraciones de Usuario (Preferencias, settings)
CREATE TABLE user_settings (
    id SERIAL PRIMARY KEY,
    user_id INTEGER NOT NULL,
    setting_key VARCHAR(100) NOT NULL, -- e.g., 'notificaciones_activadas'
    setting_value TEXT,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);
-- Tabla para Exportaciones de Progreso (PDFs generados)
CREATE TABLE export_logs (
    id SERIAL PRIMARY KEY,
    user_id INTEGER NOT NULL,
    export_type VARCHAR(50), -- e.g., 'pdf_progreso'
    file_path VARCHAR(255),
    generated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);
-- Tabla para Validación de Email
CREATE TABLE email_verifications (
    id SERIAL PRIMARY KEY,
    user_id INTEGER,
    email VARCHAR(100) NOT NULL,
    token UUID NOT NULL,
    sent_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    expires_at TIMESTAMP NOT NULL,
    verified BOOLEAN DEFAULT FALSE,
    verified_at TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);
-- Tabla para Tokens de Sesión (Para online, JWT o similares)
CREATE TABLE session_tokens (
    id SERIAL PRIMARY KEY,
    user_id INTEGER NOT NULL,
    token TEXT NOT NULL,
    issued_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    expires_at TIMESTAMP,
    revoked BOOLEAN DEFAULT FALSE,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);
-- Tabla para Audit General (Cambios en el sistema)
CREATE TABLE audit_logs (
    id SERIAL PRIMARY KEY,
    user_id INTEGER,
    action_type VARCHAR(100) NOT NULL, -- e.g., 'update_profile', 'complete_mission'
    details JSONB,
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE SET NULL
);
-- Agregar FKs pendientes para rewards
ALTER TABLE mission_item_rewards ADD CONSTRAINT fk_mission_item_mission FOREIGN KEY (mission_id) REFERENCES missions(id) ON DELETE CASCADE;
ALTER TABLE mission_item_rewards ADD CONSTRAINT fk_mission_item_item FOREIGN KEY (item_id) REFERENCES items(id) ON DELETE CASCADE;
ALTER TABLE achievement_item_rewards ADD CONSTRAINT fk_achievement_item_achievement FOREIGN KEY (achievement_id) REFERENCES achievements(id) ON DELETE CASCADE;
ALTER TABLE achievement_item_rewards ADD CONSTRAINT fk_achievement_item_item FOREIGN KEY (item_id) REFERENCES items(id) ON DELETE CASCADE;
ALTER TABLE boss_item_rewards ADD CONSTRAINT fk_boss_item_boss FOREIGN KEY (boss_id) REFERENCES bosses(id) ON DELETE CASCADE;
ALTER TABLE boss_item_rewards ADD CONSTRAINT fk_boss_item_item FOREIGN KEY (item_id) REFERENCES items(id) ON DELETE CASCADE;
-- Índices para optimización (agrega más si necesitas)
CREATE INDEX idx_users_email ON users(email);
CREATE INDEX idx_missions_user ON missions(user_id);
CREATE INDEX idx_activity_sessions_user ON activity_sessions(user_id);
CREATE INDEX idx_app_usage_session ON app_usage_logs(session_id);
CREATE INDEX idx_browser_logs_session ON browser_logs(session_id);
CREATE INDEX idx_keyboard_logs_session ON keyboard_logs(session_id);
CREATE INDEX idx_mouse_logs_session ON mouse_logs(session_id);
CREATE INDEX idx_file_logs_session ON file_logs(session_id);
CREATE INDEX idx_build_logs_session ON build_logs(session_id);
CREATE INDEX idx_login_logs_user ON login_logs(user_id);
CREATE INDEX idx_xp_history_user ON xp_history(user_id);
CREATE INDEX idx_coin_transactions_user ON coin_transactions(user_id);
CREATE INDEX idx_audit_logs_user ON audit_logs(user_id);