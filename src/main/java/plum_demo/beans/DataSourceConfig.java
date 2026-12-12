package plum_demo.beans;

import jakarta.annotation.sql.DataSourceDefinition;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener

// @formatter:off
@DataSourceDefinition(
    name = "java:app/jdbc/MyH2DS",
    className = "org.h2.jdbcx.JdbcDataSource",
    url = "jdbc:h2:mem:mydb;DB_CLOSE_DELAY=-1",
    user = "sa",
    password = "",
    transactional = true
)
//@formatter:on
public class DataSourceConfig implements ServletContextListener {
}
