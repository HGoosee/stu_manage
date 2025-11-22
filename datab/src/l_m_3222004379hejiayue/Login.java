package l_m_3222004379hejiayue;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Login {
    public boolean Login() throws SQLException {//登录模块3222004379何佳樾
        Scanner sc=new Scanner(System.in);
        boolean result=false;
        System.out.print("请输入用户名username：");
        String username=sc.nextLine();
        System.out.print("请输入密码pw：");
        String pw=sc.nextLine();
        //1、获取Connection
        Connection conn=dbconnection.conn();
        //2、定义SQL语句
        String sql="select * from admin where username=?";
        //3、获取pstmt对象
        PreparedStatement pstmt=conn.prepareStatement(sql);
        //4、执行SQL
        pstmt.setString(1,username);
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()){
            if (username.equals(rs.getString("username"))
                    &&pw.equals(rs.getString("pw"))){//存在此用户名的情况下判断密码3222004379何佳樾
                result=true;
            }
        }
        return result;
    }
}
