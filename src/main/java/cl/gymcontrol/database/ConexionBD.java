package cl.gymcontrol.database;

import java.sql.*;
import java.util.Properties;

public final class ConexionBD {


    private static final String ALIAS = valor("GYM_DB_ALIAS", "ilvb0ystyc0eht5m_low");
    private static final String WALLET = valor("GYM_DB_WALLET", "C:/Users/sj-alumno/Downloads/Wallet_ILVB0YSTYC0EHT5M");
    private static final String USUARIO = valor("GYM_DB_USER", "GYMCONTROL");
    private static final String CLAVE = valor("GYM_DB_PASSWORD", "Martinlagos2008$");

    private static final int ORA_NOMBRE_YA_EXISTE = 955;

    private ConexionBD() {}

    private static String valor(String variable, String porDefecto) {
        String v = System.getenv(variable);
        return (v == null || v.isBlank()) ? porDefecto : v;
    }

    public static Connection obtenerConexion() throws SQLException {
        Properties props = new Properties();
        props.setProperty("user", USUARIO);
        props.setProperty("password", CLAVE);
        // Ubicacion del wallet (equivale a TNS_ADMIN)
        props.setProperty("oracle.net.tns_admin", WALLET);
        return DriverManager.getConnection("jdbc:oracle:thin:@" + ALIAS, props);
    }

    /** Crea tablas y secuencias si no existen (Oracle no tiene CREATE ... IF NOT EXISTS en 11g/12c/19c). */
    public static void inicializar() throws SQLException {
        try (Connection c = obtenerConexion(); Statement s = c.createStatement()) {
            crear(s, "CREATE SEQUENCE seq_clientes START WITH 1 INCREMENT BY 1 NOCACHE");
            crear(s, "CREATE SEQUENCE seq_membresias START WITH 1 INCREMENT BY 1 NOCACHE");
            crear(s, "CREATE TABLE clientes ("
                    + "id NUMBER(10) PRIMARY KEY, "
                    + "nombre VARCHAR2(100) NOT NULL, "
                    + "correo VARCHAR2(120) NOT NULL UNIQUE, "
                    + "telefono VARCHAR2(30) NOT NULL)");
            crear(s, "CREATE TABLE membresias ("
                    + "id NUMBER(10) PRIMARY KEY, "
                    + "codigo VARCHAR2(20) NOT NULL UNIQUE, "
                    + "cliente_id NUMBER(10) NOT NULL, "
                    + "tipo VARCHAR2(30) NOT NULL, "
                    + "estado VARCHAR2(20) NOT NULL, "
                    + "fecha_inicio DATE NOT NULL, "
                    + "fecha_fin DATE NOT NULL, "
                    + "precio NUMBER(10,2) NOT NULL, "
                    + "CONSTRAINT fk_membresia_cliente FOREIGN KEY (cliente_id) REFERENCES clientes(id))");
        }
    }

    private static void crear(Statement s, String ddl) throws SQLException {
        try {
            s.executeUpdate(ddl);
        } catch (SQLException e) {
            // ORA-00955: el objeto ya existe -> no es un problema
            if (e.getErrorCode() != ORA_NOMBRE_YA_EXISTE) {
                throw e;
            }
        }
    }
}
