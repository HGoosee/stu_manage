package l_m_3222004379hejiayue;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class BRM_Search_All {
    BRM_Search_All()throws SQLException {//查询所有借阅记录模块3222004379何佳樾
        Scanner sc=new Scanner(System.in);
        //1、获取Connection
        Connection conn=dbconnection.conn();
        //2、定义SQL语句
        String sql="select * from r_b_br";
        //3、获取pstmt对象3222004379何佳樾
        PreparedStatement pstmt=conn.prepareStatement(sql);
        //4、执行SQL
        ResultSet rs = pstmt.executeQuery();
        //5、处理结果
        System.out.println("  BRno\t\t  Rno\t   Rname    Bno\t   Bname\tborrow_date\t\treturn_date");
        while(rs.next()){//获取数据
            System.out.printf("%4d\t\t",rs.getInt("BRno"));
            System.out.printf("%6d\t\t",rs.getInt("Rno"));
            System.out.printf(rs.getString("Rname")+"\t  ");
            System.out.printf("%4d\t\t",rs.getInt("Bno"));
            System.out.printf(rs.getString("Bname")+"\t\t");
            System.out.printf(rs.getDate("borrow_date")+"\t\t\t");
            System.out.println(rs.getDate("return_date"));
        }
        //释放资源3222004379何佳樾
        rs.close();
        pstmt.close();
        conn.close();
        System.out.println("查看完结果，随意键入任意值退出");
        sc.nextLine();//吸收缓冲区内存
        sc.nextLine();//查看完结果，随意键入任意值退出
    }
}
