package l_m_3222004379hejiayue;

import java.util.Scanner;

public class BRM {//借阅记录管理模块
    BRM()throws Exception{
        int tag=1;
        Scanner sc=new Scanner(System.in);
        while (tag!=0) {
            System.out.println("\n\n\n\n\t\t\t\t******欢迎来到借阅记录管理模块******");
            System.out.println("\t\t\t\t\t  0、返回主菜单");
            System.out.println("\t\t\t\t\t  1、查询借阅记录");
            System.out.println("\t\t\t\t\t  2、添加借阅记录");
            System.out.println("\t\t\t\t\t  3、添加还书记录");
            System.out.println("\t\t\t\t\t  4、删除借阅记录");
            System.out.println("\t\t\t\t*******************************");
            System.out.print("请输入你要实现的功能(0-4):");
            int choose = sc.nextInt();
            switch (choose) {
                case 1://查询借阅记录3222004379何佳樾
                    System.out.println("\n\n\n\n\n\n");
                    new BRM_Search();//查询借阅记录
                    break;
                case 2://添加借阅记录
                    new BRM_Input();//添加借阅记录-》借书
                    break;
                case 3://添加还书记录3222004379何佳樾
                    new BRM_Back();//添加还书记录
                    break;
                case 4://删除借阅记录
                    new BRM_Delete();//删除借阅记录
                    break;
                case 0:
                    tag = 0;
                    System.out.println("返回成功\t\t\t\t\t");
                    break;
                default://输入错误3222004379何佳樾
                    System.out.println("输入错误,请重新输入0-4的数字！");
                    break;
            }
        }
    }
}
