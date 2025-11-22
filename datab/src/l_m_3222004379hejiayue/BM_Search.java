package l_m_3222004379hejiayue;

import java.sql.SQLException;
import java.util.Scanner;

public class BM_Search {
    BM_Search()throws SQLException {
        Scanner sc=new Scanner(System.in);
        int tag = 1;
        while (tag !=0){
            System.out.println("\t\t\t\t*************BM_Search**************");//显示菜单3222004379何佳樾
            System.out.println("\t\t\t\t\t\t  0、返回主菜单");
            System.out.println("\t\t\t\t\t\t  1、查询所有信息");
            System.out.println("\t\t\t\t\t\t  2、以馆藏编号为索引");
            System.out.println("\t\t\t\t\t\t  3、以书名为索引");
            System.out.println("\t\t\t\t\t\t  4、以作者为索引");
            System.out.println("\t\t\t\t*******************************");
            System.out.print("请输入你要实现的功能(0-4):");
            int choose=sc.nextInt();
            sc.nextLine();//吸收前面输入的换行符
            switch (choose) {
                case 1://查询所有信息3222004379何佳樾
                    new BM_Search_All();
                    break;
                case 2://以馆藏编号为索引
                    new BM_Search_Bno();
                    break;
                case 3://以书名为索引
                    new BM_Search_Bname();
                    break;
                case 4://以作者为索引
                    new BM_Search_author();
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
