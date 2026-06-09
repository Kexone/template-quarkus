package com.prorocketeers.config;

import org.eclipse.microprofile.config.spi.ConfigSource;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class DatabaseUrlConfigSource implements ConfigSource {

    private final Map<String, String> properties = new HashMap<>();

    public DatabaseUrlConfigSource() {
        String databaseUrl = System.getenv("DATABASE_URL");
        if (databaseUrl != null && !databaseUrl.isBlank()) {
            parse(databaseUrl);
        }
    }

    private void parse(String databaseUrl) {
        URI uri = URI.create(databaseUrl.replaceFirst("^postgres(ql)?://", "http://"));
        String host = uri.getHost();
        int port = uri.getPort() != -1 ? uri.getPort() : 5432;
        String db = uri.getPath().replaceFirst("^/", "");
        String[] userInfo = uri.getUserInfo() != null ? uri.getUserInfo().split(":", 2) : new String[]{"postgres", ""};

        String jdbcUrl = "jdbc:postgresql://" + host + ":" + port + "/" + db;
        if (uri.getQuery() != null) {
            jdbcUrl += "?" + uri.getQuery();
        }

        properties.put("quarkus.datasource.jdbc.url", jdbcUrl);
        properties.put("quarkus.datasource.username", userInfo[0]);
        properties.put("quarkus.datasource.password", userInfo.length > 1 ? userInfo[1] : "");
    }

    @Override
    public Map<String, String> getProperties() {
        return properties;
    }

    @Override
    public Set<String> getPropertyNames() {
        return properties.keySet();
    }

    @Override
    public String getValue(String propertyName) {
        return properties.get(propertyName);
    }

    @Override
    public String getName() {
        return "DatabaseUrlConfigSource";
    }

    @Override
    public int getOrdinal() {
        return 275;
    }
}
