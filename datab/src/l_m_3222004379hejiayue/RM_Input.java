package l_m_3222004379hejiayue;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class RM_Input {
    RM_Input()throws SQLException {//添加读者信息模块3222004379何佳樾
        Scanner sc=new Scanner(System.in);
        //输入添加的信息
        System.out.println("请输入要添加的读者的信息");
        System.out.print("6位长的读者编号Rno: ");
        String Rno=sc.nextLine();
        System.out.print("读者姓名Rname: ");
        String Rname=sc.nextLine();
        System.out.print("6位长的联系电话phonenum: ");
        String phonenum=sc.nextLine();
        //获取Connection3222004379何佳樾
        Connection conn=dbconnection.conn();
        //定义SQL语句
        String sql="insert into reader(Rno,Rname,phonenum) values(?,?,?)";
        //获取pstmt对象
        PreparedStatement pstmt=conn.prepareStatement(sql);
        //设置参数
        pstmt.setString(1,Rno);
        pstmt.setString(2,Rname);
        pstmt.setString(3,phonenum);
        //5、执行SQL3222004379何佳樾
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
