package l_m_3222004379hejiayue;

import java.sql.SQLException;
import java.util.Scanner;

public class BRM_Search {
    BRM_Search()throws SQLException {//查询借阅记录模块3222004379何佳樾
        Scanner sc=new Scanner(System.in);
        int tag = 1;
        while (tag !=0){
            System.out.println("\t\t\t\t*************BRM_Search**************");//显示菜单
            System.out.println("\t\t\t\t\t\t  0、返回主菜单");
            System.out.println("\t\t\t\t\t\t  1、查询所有借阅");
            System.out.println("\t\t\t\t\t\t  2、以借阅记录编号为索引");
            System.out.println("\t\t\t\t\t\t  3、以读者编号或读者姓名为索引");
            System.out.println("\t\t\t\t*************************************");
            System.out.print("请输入你要实现的功能(0-3):");
            int choose=sc.nextInt();
            sc.nextLine();//吸收前面输入的换行符3222004379何佳樾
            switch (choose) {
                case 1://查询所有借阅
                    new BRM_Search_All();
                    break;
                case 2://以借阅记录编号为索引
                    new BRM_Search_BRno();
                    break;
                case 3://以读者编号或读者姓名为索引3222004379何佳樾
                    new BRM_Search_Reader();
                    break;
                case 0://返回主菜单
                    tag =0;
                    System.out.println("返回成功");
                    break;
                default://输入错误3222004379何佳樾
                    System.out.println("输入错误！");
                    break;
            }
        }
    }
}
