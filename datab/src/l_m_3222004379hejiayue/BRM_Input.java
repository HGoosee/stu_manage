package l_m_3222004379hejiayue;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class BRM_Input {//添加借阅记录模块（借书）3222004379何佳樾
    BRM_Input() throws SQLException {
        Scanner sc=new Scanner(System.in);
        //输入添加的信息
        System.out.println("请输入要添加的借阅记录");
        System.out.print("读者编号Rno:（6位数字） ");
        String Rno=sc.nextLine();
        System.out.print("图书馆藏号Bno: （数字）");
        int Bno=sc.nextInt();
        sc.nextLine();
        System.out.print("借阅日期borrow_date: (yyyy-MM-dd，形如“2024-12-31”) ");
        String bd = sc.nextLine();
        try {
            java.sql.Date borrow_date = java.sql.Date.valueOf(bd);
            // 后续代码中使用这个 borrow_date 对象进行参数设置等操作
            // 1、获取Connection3222004379何佳樾
            Connection conn = dbconnection.conn();
            //1.1 查询是否可以借出此书
            boolean result=false;
            String sql1="select * from book where Bno=?";//查询Bno
            PreparedStatement pstmt1=conn.prepareStatement(sql1);
            pstmt1.setInt(1,Bno);
            ResultSet rs1 = pstmt1.executeQuery();
            while(rs1.next()){//获取数据
                if(rs1.getInt("stock")>0) result=true;//查找到图书信息
            }
            rs1.close();
            pstmt1.close();
            if(result){//有库存可以借阅
                // 2、定义SQL语句3222004379何佳樾
                String sql = "insert into br(Rno,Bno,borrow_date) values(?,?,?)";
                ///3、获取pstmt对象
                PreparedStatement pstmt = conn.prepareStatement(sql);
                ///4、设置参数
                pstmt.setString(1, Rno);
                pstmt.setInt(2, Bno);
                pstmt.setDate(3, borrow_date);
                // 5、执行SQL3222004379何佳樾
                int count = pstmt.executeUpdate();// 影响的行数，查看是否添加成功
                // 6、处理结果
                if (count > 0) {
                    System.out.println("添加成功！");
                } else {
                    System.out.println("添加失败！");
                }
                // 7释放资源
                pstmt.close();
                conn.close();
            }else {//无库存不能借阅
                System.out.println("此图书没有库存了！");
                System.out.println("借阅失败！");
            }
            System.out.println("随意键入任意值退出");
            sc.nextLine();// 查看完结果，随意键入任意值退出
        } catch (IllegalArgumentException e) {
            System.out.println("日期格式输入错误，请重新运行程序输入正确格式。");
        }
    }
}
