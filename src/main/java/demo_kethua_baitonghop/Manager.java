package demo_kethua_baitonghop;

import java.text.NumberFormat;
import java.util.Scanner;

public class Manager extends Employee {
    private int membersManager;
    private double bonus;

    public Manager()
    {
    }

    public Manager(String empName, double basicSalary, int membersManager, double bonus) {
        super(empName, basicSalary);
        this.membersManager = membersManager;
        this.bonus = bonus;
    }

    public int getMembersManager() {
        return membersManager;
    }

    public void setMembersManager(int membersManager) {
        this.membersManager = membersManager;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    @Override
    public void input() {
        Scanner sc = new Scanner(System.in);
        super.input();
        System.out.println("Nhập số người quản lý ");
        membersManager = sc.nextInt();
        System.out.println("Nhập thưởng: ");
        bonus = sc.nextDouble();
    }

    @Override
    public void display() {
        System.out.println("---------------------");
        super.display();
        System.out.println("Số người quản lý :"+membersManager);
        NumberFormat nf = NumberFormat.getNumberInstance();
        System.out.println("Thưởng: "+nf.format(bonus));
        System.out.println("Tổng lương: "+nf.format(calSalary()));
    }

    @Override
    public double calSalary() {
        return super.getBasicSalary() + bonus;
    }
}
