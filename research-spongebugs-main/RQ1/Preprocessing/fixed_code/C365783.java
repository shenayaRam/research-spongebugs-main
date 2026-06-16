<code>
package com.sorald;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class C365783 {
    private Connection connection;

    public C365783() throws SQLException {
        connection = DriverManager.getConnection(DB_URL);
    }

    // Other methods and code here
}
</code>

<end issue>