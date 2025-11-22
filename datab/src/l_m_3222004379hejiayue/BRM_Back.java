package l_m_3222004379hejiayue;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.Scanner;

public class BRM_Back {//还书模块3222004379何佳樾
    BRM_Back() throws SQLException, ParseException {
        Scanner sc=new Scanner(System.in);
        //0、输入添加的信息
        System.out.print("请输入要归还的借阅记录编号:(数字)");
        int BRno=sc.nextInt();
        sc.nextLine();//吸收缓冲区内存
        System.out.println("请输入归还日期 (yyyy-MM-dd，形如“2024-12-31”)");
        String rd = sc.nextLine();
        try {
            java.sql.Date retuen_date = java.sql.Date.valueOf(rd);
            // 1、获取Connection
            Connection conn = dbconnection.conn();
            // 2、定义SQL语句
            String sql = "update br set return_date=? where BRno=?";
            ///3、获取pstmt对象
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ///4、设置参数
            pstmt.setDate(1, retuen_date);
            pstmt.setInt(2, BRno);
            // 5、执行SQL
            int count = pstmt.executeUpdate();// 影响的行数，查看是否添加成功
            // 6、处理结果
            if (count > 0) {
                System.out.println("还书成功！");
            } else {
                System.out.println("还书失败！");
            }
            System.out.println("还书完成，随意键入任意值退出");
            sc.nextLine();// 查看完结果，随意键入任意值退出
            // 7释放资源
            pstmt.close();
            conn.close();
        } catch (IllegalArgumentException e) {
            System.out.println("日期格式输入错误，请重新运行程序输入正确格式。");
        }
    }
}
