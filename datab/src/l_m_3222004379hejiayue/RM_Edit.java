package l_m_3222004379hejiayue;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class RM_Edit {
    RM_Edit()throws SQLException {//编辑读者信息模块3222004379何佳樾
        Scanner sc=new Scanner(System.in);
        //0、输入添加的信息
        System.out.print("请输入要修改的读者编号:(6位数字)");
        int Rno=sc.nextInt();
        System.out.println("请修改 ");
        System.out.print("读者姓名Rname: ");
        sc.nextLine();//吸收上一行的换行符
        String Rname=sc.nextLine();
        System.out.print("联系方式phonenum: (6位数字)");
        String phoneum=sc.nextLine();
        //2、获取Connection3222004379何佳樾
        Connection conn=dbconnection.conn();
        //2、定义SQL语句
        String sql="update reader set Rname=?,phonenum=? where Rno=?" ;
        //3、获取pstmt对象
        PreparedStatement pstmt=conn.prepareStatement(sql);
        //4、设置参数3222004379何佳樾
        pstmt.setString(1,Rname);
        pstmt.setString(2,phoneum);
        pstmt.setInt(3,Rno);
        //5、执行SQL
        int count = pstmt.executeUpdate();//影响的行数，查看是否修改成功
        //6、处理结果3222004379何佳樾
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
