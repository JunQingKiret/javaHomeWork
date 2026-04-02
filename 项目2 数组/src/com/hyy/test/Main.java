package com.hyy.test;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("请输入班级的人数：");
		int n = sc.nextInt();
		Student stus[] = new Student [n];
		Student.teacher = "潘老师";
		for(int i=0; i<stus.length; i++) {
			Student stu = new Student();
			System.out.println("请输入第"+(i+1)+"个学生的姓名");
			stu.setName(sc.next());
			System.out.println("请输入第"+(i+1)+"个学生的成绩");
			stu.setGrade(sc.nextDouble());
			stus[i] = stu;
		}
		for(int i=0; i<stus.length; i++) {
			System.out.println(stus[i].toString());
		}
		System.out.println("补考费用为："+Tools.fee(stus));
	}

}
