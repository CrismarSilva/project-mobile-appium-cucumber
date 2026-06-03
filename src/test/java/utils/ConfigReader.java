
package utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static Properties propiedades = new Properties();
    static {
        try (InputStream entrada = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (entrada == null) {
                throw new RuntimeException("¡Error! No se encontró el archivo config.properties en src/test/resources");
            }
            propiedades.load(entrada);
        } catch (IOException e) {
            throw new RuntimeException("Error crítico al intentar leer el archivo config.properties", e);
        }
    }
    public static String getProperty(String clave) {
        return propiedades.getProperty(clave);
    }
}
