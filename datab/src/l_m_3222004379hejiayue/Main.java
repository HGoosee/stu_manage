package l_m_3222004379hejiayue;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {//显示主菜单页面3222004379何佳樾
        Scanner sc=new Scanner(System.in);
        boolean result=false;
        int time=0;
        System.out.println("\t\t\t\t******图书管理系统登陆界面******");
        Login login=new Login();
        result=login.Login();
        while (!result&&time<5){//不正确就重新输入3222004379何佳樾
            result=login.Login();
            System.out.println("用户不存在或密码错误！！！还有"+(4-time)+"次机会");
            System.out.println("请重新输入\n\n");
            time++;
        }
        if(time==5){//错误次数过多退出系统
            System.out.println("输入错误次数过多，退出系统！！！");
            System.exit(0);
        }
        System.out.println("\n\n\n\n\n\n");
        while (result){
            System.out.println("\t\t\t\t******欢迎来到图书管理系统******");
            System.out.println("\t\t\t\t\t\t0、退出系统");
            System.out.println("\t\t\t\t\t\t1、图书管理模块");
            System.out.println("\t\t\t\t\t\t2、读者管理模块");
            System.out.println("\t\t\t\t\t\t3、借阅记录管理模块");
            System.out.println("\t\t\t\t*******************************");
            System.out.print("请输入你要实现的功能(0-3):");
            int choose=sc.nextInt();
            switch (choose) {
                case 1://图书管理功能
                    new BM();
                    break;
                case 2://读者管理功能
                    new RM();
                    break;
                case 3://借阅记录管理功能
                    new BRM();
                    break;
                case 0://退出系统3222004379何佳樾
                    System.out.println("感谢您的使用，下次再见~");
                    System.exit(0);
                default://输入错误
                    System.out.println("输入错误！请重新输入0-3之间的数！");
                    break;
            }
        }
    }
}

