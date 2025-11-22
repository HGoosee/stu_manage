package l_m_3222004379hejiayue;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class dbconnection {//连接数据库与idea模块3222004379何佳樾
    private static final String url="jdbc:mysql:///library_management?useSSL=false";//数据库
    private static final String username="3222004379";//用户名3222004379何佳樾
    private static final String password="4379";//密码3222004379何佳樾

    public static Connection conn() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return DriverManager.getConnection(url, username, password);
    }
}
