package l_m_3222004379hejiayue;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class BM_Input {//图书管理的插入操作函数3222004379何佳樾
    BM_Input()throws SQLException {
        Scanner sc=new Scanner(System.in);
        //输入添加的信息
        System.out.println("请输入要添加的图书的信息");
        System.out.print("图书名字Bname: ");
        String Bname=sc.nextLine();
        System.out.print("作者author: ");
        String auhtor=sc.nextLine();
        System.out.print("出版社publisher: ");
        String publisher=sc.nextLine();
        System.out.print("位置location: (楼层+区域+几号书架，eg.3A1)");
        String location=sc.nextLine();
        System.out.print("库存量stock: ");
        int stock=sc.nextInt();
        //获取Connection3222004379何佳樾
        Connection conn=dbconnection.conn();
        //定义SQL语句
        String sql="insert into book(Bname,author,publisher,location,stock) values(?,?,?,?,?)";
        //获取pstmt对象
        PreparedStatement pstmt=conn.prepareStatement(sql);
        //设置参数3222004379何佳樾
        pstmt.setString(1,Bname);
        pstmt.setString(2,auhtor);
        pstmt.setString(3,publisher);
        pstmt.setString(4,location);
        pstmt.setInt(5,stock);
        //5、执行SQL
        int count = pstmt.executeUpdate();//影响的行数，查看是否添加成功
        //6、处理结果
        if (count>0){
            System.out.println("添加成功！");
        }else System.out.println("添加失败！");
        System.out.println("添加完成，随意键入任意值退出");
        sc.nextLine();//查看完结果，随意键入任意值退出
        //7释放资源3222004379何佳樾
        pstmt.close();
        conn.close();
    }
}
