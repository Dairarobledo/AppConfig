package es.fplumara.dam1.textapp.config;

import es.fplumara.dam1.textapp.exceptions.ConfigException;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class AppConfig {

    private String storeType;
    private String messagesFile;
    private int maxLength;

    public AppConfig() throws ConfigException, IOException {

        Path path = Path.of("data/config.properties");
        Properties propiedades = new Properties();

        InputStream in = Files.newInputStream(path);
        propiedades.load(in);
        storeType = propiedades.get("store.type").toString();
        messagesFile = propiedades.get("messages.file").toString();
        maxLength = Integer.parseInt(propiedades.get("max.Length").toString());
    }

    public String getStoreType() {
        return storeType;
    }

    public String getMessagesFile() {
        return messagesFile;
    }

    public int getMaxLenght() {
        return maxLength;
    }

}


