package com.example.bookstore.Util;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.sql.DataSource;

public class DataSourceUtil {
    private static volatile DataSource ds;

    private DataSourceUtil() {}

    public static DataSource getDataSource() {
        if (ds == null) {
            synchronized (DataSourceUtil.class) {
                if (ds == null) {
                    ds = lookup("java:comp/env/jdbc/bookstoreDS");
                }
            }
        }
        return ds;
    }

    private static DataSource lookup(String jndiName) {
        try {
            Context ctx = new InitialContext();
            return (DataSource) ctx.lookup(jndiName);
        } catch (Exception e) {
            throw new RuntimeException("Không lookup được JNDI DataSource: " + jndiName, e);
        }
    }

    public static void close() {

    }
}
