package demo_baitap_trenlop;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Employee[] list;
        int n;

        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập vào số lượng nhân viên: ");
        n = Integer.parseInt(sc.nextLine());

        list = new Employee[n];
        for (int i = 0; i < n; i++) {
            boolean check = true;
            while(check){
                System.out.println("Nhập thông tin nhân viên hay quản lý (1-employee, 2-manager): ");
                int anwser = Integer.parseInt(sc.nextLine());
                switch (anwser) {
                    case 1:
                        OfficeStaff of = new OfficeStaff();
                        System.out.println("Nhập mã nhân viên: ");
                        of.setStaffId(sc.nextLine());
                        System.out.println("Nhập họ tên nhân viên: ");
                        of.setName(sc.nextLine());
                        System.out.println("Nhập tên công ty: ");
                        of.setCompany(sc.nextLine());
                        System.out.println("Nhập năm bắt đầu vào làm: ");
                        of.setStartYear(Integer.parseInt(sc.nextLine()));
                        System.out.println("Nhập lương cơ bản: ");
                        of.setBasicSalary(Double.parseDouble(sc.nextLine()));
                        list[i] = of;
                        check = false;
                        break;
                    case 2:
                        Manager m = new Manager();
                        System.out.println("Nhập mã người quản lý: ");
                        m.setManagerId(sc.nextLine());
                        System.out.println("Nhập họ tên người quản lý: ");
                        m.setName(sc.nextLine());
                        System.out.println("Nhập tên công ty: ");
                        m.setCompanry(sc.nextLine());
                        System.out.println("Nhập số nhân viên quản lý: ");
                        m.setTotalEmployeesManage(Integer.parseInt(sc.nextLine()));
                        System.out.println("Nhập lương cơ bản: ");
                        m.setBasicSalary(Double.parseDouble(sc.nextLine()));
                        list[i] = m;
                        check = false;
                        break;
                    default:
                        System.out.println("Bạn chỉ được chọn là 1 hoặc 2!");
                }
            }
        }

        System.out.println("\nBảng lương nhân viên: ");
        for(Employee e : list){
            if(e instanceof OfficeStaff){
                System.out.println("==========Nhân viên=============");
                OfficeStaff of = (OfficeStaff)e;
                System.out.println(of);
                System.out.println("Lương: "+of.calculateSalary());
                System.out.println(of.getBonus()>0?"Thưởng: "+of.getBonus():"Không có thưởng");
            }
        }

        System.out.println("\nBảng lương quản lý: ");
        for(Employee e : list){
            if(e instanceof Manager){
                Manager m = (Manager)e;
                System.out.println("============Quản lý==============");
                System.out.println(m);
                System.out.println("Lương: "+m.calculateSalary());
                System.out.println(m.getBonus()>0?"Thưởng: "+m.getBonus():"Không có thưởng");
            }
        }
    }
}
