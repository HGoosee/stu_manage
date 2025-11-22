package l_m_3222004379hejiayue;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class BM_Search_Bname {//按书名查询图书信息模块3222004379何佳樾
    BM_Search_Bname()throws SQLException {
        Scanner sc=new Scanner(System.in);
        //1、获取Connection
        Connection conn=dbconnection.conn();
        //2、定义SQL语句
        String sql="select * from book where Bname=?";//查询Bname
        //3、获取pstmt对象
        PreparedStatement pstmt=conn.prepareStatement(sql);
        //4、执行SQL
        System.out.print("请输入要查找的图书的书名:");
        String Bname = sc.nextLine();
        pstmt.setString(1,Bname);
        ResultSet rs = pstmt.executeQuery();
        //5、处理结果3222004379何佳樾
        int tag1 = 0;//是否找到图书编号的标记
        System.out.println("  Bno   Bname   author   publisher   location   stock");
        while(rs.next()){//获取数据
            System.out.printf("%4d\t ",rs.getInt("Bno"));
            System.out.print(rs.getString("Bname")+"\t\t   ");
            System.out.printf(rs.getString("author")+"\t\t");
            System.out.printf(rs.getString("publisher")+"\t\t\t");
            System.out.printf(rs.getString("location")+"\t\t");
            System.out.printf("%2d\n",rs.getInt("stock"));
            tag1=1;//查找到图书信息
        }
        if (tag1 ==0){
            System.out.println("查找不到此图书信息！");
        }
        rs.close();
        pstmt.close();
        conn.close();
        System.out.println("查看完结果，随意键入任意值退出");
        sc.nextLine();//查看完结果，随意键入任意值退出
    }
}
