package l_m_3222004379hejiayue;

import java.util.Scanner;

public class BM {//图书管理功能3222004379何佳樾
    BM() throws Exception{
        int tag=1;
        Scanner sc=new Scanner(System.in);
        while (tag!=0) {
            System.out.println("\n\n\n\n\t\t\t\t******欢迎来到图书管理模块******");
            System.out.println("\t\t\t\t\t  0、返回主菜单");
            System.out.println("\t\t\t\t\t  1、查询图书信息");
            System.out.println("\t\t\t\t\t  2、添加图书信息");
            System.out.println("\t\t\t\t\t  3、修改图书信息");
            System.out.println("\t\t\t\t\t  4、删除图书信息");
            System.out.println("\t\t\t\t*******************************");
            System.out.print("请输入你要实现的功能(0-4):");
            int choose = sc.nextInt();
            switch (choose) {
                case 1://查询图书信息3222004379何佳樾
                    System.out.println("\n\n\n\n\n\n");
                    new BM_Search();//查询图书信息操作函数
                    break;
                case 2://添加图书信息
                    new BM_Input();//图书管理的插入操作函数
                    break;
                case 3://修改图书信息3222004379何佳樾
                    new BM_Edit();//图书管理的修改操作函数
                    break;
                case 4://删除图书信息
                    new BM_Delete();//图书管理的删除操作函数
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
