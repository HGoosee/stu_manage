package l_m_3222004379hejiayue;

import java.sql.SQLException;
import java.util.Scanner;

public class RM_Search {
    RM_Search()throws SQLException {//查询读者信息模块3222004379何佳樾
        Scanner sc=new Scanner(System.in);
        int tag = 1;
        while (tag !=0){
            System.out.println("\t\t\t\t*************RM_Search**************");//显示菜单
            System.out.println("\t\t\t\t\t\t  0、返回主菜单");
            System.out.println("\t\t\t\t\t\t  1、查询所有信息");
            System.out.println("\t\t\t\t\t\t  2、以读者编号为索引");
            System.out.println("\t\t\t\t\t\t  3、以读者姓名为索引");
            System.out.println("\t\t\t\t\t\t  4、以联系方式为索引");
            System.out.println("\t\t\t\t*******************************");
            System.out.print("请输入你要实现的功能(0-4):");
            int choose=sc.nextInt();
            sc.nextLine();//吸收前面输入的换行符3222004379何佳樾
            switch (choose) {
                case 1://查询所有信息
                    new RM_Search_All();
                    break;
                case 2://以读者编号为索引
                    new RM_Search_Rno();
                    break;
                case 3://以读者姓名为索引3222004379何佳樾
                    new RM_Search_Rname();
                    break;
                case 4://以联系方式为索引
                    new RM_Search_phonenum();
                    break;
                case 0://返回主菜单3222004379何佳樾
                    tag =0;
                    System.out.println("返回成功");
                    break;
                default://输入错误
                    System.out.println("输入错误！");
                    break;
            }
        }
    }
}
