package l_m_3222004379hejiayue;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class BRM_Delete {//删除借阅记录模块3222004379何佳樾
    BRM_Delete()throws SQLException {
        Scanner sc=new Scanner(System.in);
        //0、输入删除的信息
        System.out.print("请输入要删除的借阅记录编号:(数字)");
        int BRno=sc.nextInt();//查找BRno
        //1、获取Connection
        Connection conn=dbconnection.conn();
        //2、定义SQL语句
        String sql="delete from br where BRno=?";
        //3、获取pstmt对象3222004379何佳樾
        PreparedStatement pstmt=conn.prepareStatement(sql);
        //4、设置参数
        pstmt.setInt(1,BRno);
        //5、执行SQL，返回影响的行数，可以看是否删除成功
        int count = pstmt.executeUpdate();
        //6、处理结果3222004379何佳樾
        if (count>0) {
            System.out.println("删除成功！");
        }else System.out.println("删除失败！");
        System.out.println("删除完成，随意键入任意值退出");
        sc.nextLine();//查看完结果，随意键入任意值退出
        //7、释放资源
        pstmt.close();
        conn.close();
    }
}
