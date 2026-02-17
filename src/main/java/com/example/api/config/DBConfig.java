
package com.example.api.config;

import java.sql.Connection;

/** Placeholder DB config interface. Implement when DB access is needed. */
public interface DBConfig {
    Connection getConnection();
}
