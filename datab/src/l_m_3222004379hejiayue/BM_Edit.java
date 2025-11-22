package l_m_3222004379hejiayue;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class BM_Edit {//图书管理的修改操作函数3222004379何佳樾
    BM_Edit()throws SQLException {
        Scanner sc=new Scanner(System.in);
        //0、输入添加的信息
        System.out.print("请输入要修改的图书的馆藏号:(数字)");
        int Bno=sc.nextInt();
        System.out.println("请修改 ");
        System.out.print("图书名字Bname: ");
        sc.nextLine();//吸收上一行的换行符
        String Bname=sc.nextLine();
        System.out.print("作者author: ");
        String auhtor=sc.nextLine();
        System.out.print("出版社publisher: ");
        String publisher=sc.nextLine();
        System.out.print("位置location:(楼层+区域+几号书架，eg.3A1) ");
        String location=sc.nextLine();
        System.out.print("库存量stock: ");
        int stock=sc.nextInt();
        //2、获取Connection
        Connection conn=dbconnection.conn();
        //2、定义SQL语句3222004379何佳樾
        String sql="update book set Bname=?,author=?,publisher=?," +
                "location=?,stock=? where Bno=?";
        //3、获取pstmt对象
        PreparedStatement pstmt=conn.prepareStatement(sql);
        //4、设置参数
        pstmt.setString(1,Bname);
        pstmt.setString(2,auhtor);
        pstmt.setString(3,publisher);
        pstmt.setString(4,location);
        pstmt.setInt(5,stock);
        pstmt.setInt(6,Bno);
        //5、执行SQL3222004379何佳樾
        int count = pstmt.executeUpdate();//影响的行数，查看是否修改成功
        //6、处理结果
        if (count>0){
            System.out.println("编辑成功！");
        }else System.out.println("编辑失败！");
        System.out.println("编辑完成，随意键入任意值退出");
        sc.nextLine();//查看完结果，随意键入任意值退出
        //7释放资源
        pstmt.close();
        conn.close();
    }
}
