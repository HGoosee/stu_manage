package l_m_3222004379hejiayue;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class RM_Search_All {
    RM_Search_All()throws SQLException {//查询所有读者信息模块3222004379何佳樾
        Scanner sc=new Scanner(System.in);
        //1、获取Connection
        Connection conn=dbconnection.conn();
        //2、定义SQL语句
        String sql="select * from reader";
        //3、获取pstmt对象3222004379何佳樾
        PreparedStatement pstmt=conn.prepareStatement(sql);
        //4、执行SQL
        ResultSet rs = pstmt.executeQuery();
        //5、处理结果3222004379何佳樾
        System.out.println("    Rno\t\t\tRname\tphonenum");
        while(rs.next()){//获取数据
            System.out.print("  "+rs.getString("Rno")+"\t    ");
            System.out.printf(rs.getString("Rname")+"\t\t");
            System.out.println(rs.getString("phonenum"));
        }
        //释放资源3222004379何佳樾
        rs.close();
        pstmt.close();
        conn.close();
        System.out.println("查看完结果，随意键入任意值退出");
        sc.nextLine();//查看完结果，随意键入任意值退出
    }
}
