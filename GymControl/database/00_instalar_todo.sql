CREATE USER gymcontrol IDENTIFIED BY "Martinlagos2008$";
GRANT CREATE SESSION, CREATE TABLE, CREATE SEQUENCE TO gymcontrol;
ALTER USER gymcontrol QUOTA UNLIMITED ON DATA;

CREATE SEQUENCE seq_clientes START WITH 1 INCREMENT BY 1 NOCACHE;
CREATE SEQUENCE seq_membresias START WITH 1 INCREMENT BY 1 NOCACHE;

CREATE TABLE clientes (
  id       NUMBER(10) PRIMARY KEY,
  nombre   VARCHAR2(100) NOT NULL,
  correo   VARCHAR2(120) NOT NULL UNIQUE,
  telefono VARCHAR2(30)  NOT NULL
);

CREATE TABLE membresias (
  id           NUMBER(10) PRIMARY KEY,
  codigo       VARCHAR2(20) NOT NULL UNIQUE,
  cliente_id   NUMBER(10) NOT NULL,
  tipo         VARCHAR2(30) NOT NULL,
  estado       VARCHAR2(20) NOT NULL,
  fecha_inicio DATE NOT NULL,
  fecha_fin    DATE NOT NULL,
  precio       NUMBER(10,2) NOT NULL,
  CONSTRAINT fk_membresia_cliente FOREIGN KEY (cliente_id) REFERENCES clientes(id)
);

-- Comprobación:
-- SELECT table_name FROM user_tables;
