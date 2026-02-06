package demo_kethua_baitonghop;

import java.text.NumberFormat;
import java.util.Scanner;

public class Employee implements IEmployee {
    private String empName;
    private double basicSalary;

    public Employee() {
    }

    public Employee(String empName, double basicSalary) {
        this.empName = empName;
        this.basicSalary = basicSalary;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(double basicSalary) {
        this.basicSalary = basicSalary;
    }

    public void input(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập họ tên: ");
        empName = sc.nextLine();
        System.out.println("Nhập lương cơ bản: ");
        basicSalary = sc.nextDouble();
    }

    public void display(){
        System.out.println("Họ tên: "+empName);
        NumberFormat nf = NumberFormat.getNumberInstance();
        System.out.println("Lương cơ bản: "+nf.format(basicSalary));
    }

    @Override
    public double calSalary(){
        return basicSalary;
    }
}
