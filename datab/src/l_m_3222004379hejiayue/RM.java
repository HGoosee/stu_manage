package l_m_3222004379hejiayue;

import java.util.Scanner;

public class RM {//读者管理模块3222004379何佳樾
    RM()throws Exception{
        int tag=1;
        Scanner sc=new Scanner(System.in);
        while (tag!=0) {
            System.out.println("\n\n\n\n\t\t\t\t******欢迎来到读者管理模块******");
            System.out.println("\t\t\t\t\t  0、返回主菜单");
            System.out.println("\t\t\t\t\t  1、查询读者信息");
            System.out.println("\t\t\t\t\t  2、添加读者信息");
            System.out.println("\t\t\t\t\t  3、修改读者信息");
            System.out.println("\t\t\t\t\t  4、删除读者信息");
            System.out.println("\t\t\t\t*******************************");
            System.out.print("请输入你要实现的功能(0-4):");
            int choose = sc.nextInt();
            switch (choose) {
                case 1://查询读者信息3222004379何佳樾
                    System.out.println("\n\n\n\n\n\n");
                    new RM_Search();//查询读者信息操作函数
                    break;
                case 2://添加读者信息
                    new RM_Input();//读者信息的插入操作函数
                    break;
                case 3://修改读者信息3222004379何佳樾
                    new RM_Edit();//读者信息的修改操作函数
                    break;
                case 4://删除读者信息
                    new RM_Delete();//读者信息的删除操作函数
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
