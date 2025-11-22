package l_m_3222004379hejiayue;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class RM_Search_phonenum {
    RM_Search_phonenum()throws SQLException {//用联系方式查询读者信息模块3222004379何佳樾
        Scanner sc=new Scanner(System.in);
        //1、获取Connection
        Connection conn=dbconnection.conn();
        //2、定义SQL语句
        String sql="select * from reader where phonenum=?";//查询phonenum
        //3、获取pstmt对象3222004379何佳樾
        PreparedStatement pstmt=conn.prepareStatement(sql);
        //4、执行SQL
        System.out.print("请输入要查找的读者的联系方式（6位数字）:");
        String phonenum = sc.nextLine();
        pstmt.setString(1,phonenum);
        ResultSet rs = pstmt.executeQuery();
        //5、处理结果3222004379何佳樾
        int tag1 = 0;//是否找到图书的标记
        System.out.println("    Rno\t\t\tRname\tphonenum");
        while(rs.next()){//获取数据
            System.out.print("  "+rs.getString("Rno")+"\t    ");
            System.out.printf(rs.getString("Rname")+"\t\t");
            System.out.println(rs.getString("phonenum"));
            tag1=1;//查找到图书信息
        }
        if (tag1 ==0){
            System.out.println("查找不到此读者的信息！");
        }
        //释放资源3222004379何佳樾
        rs.close();
        pstmt.close();
        conn.close();
        System.out.println("查看完结果，随意键入任意值退出");
        sc.nextLine();//查看完结果，随意键入任意值退出
    }
}
