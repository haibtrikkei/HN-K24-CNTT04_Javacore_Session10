package validate_du_lieu;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public abstract class Employee implements IEmployee {
    private String id;
    private String name;
    private int age;

    public Employee() {
    }

    public Employee(String id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public void input() {
        Scanner sc = new Scanner(System.in);
        id = inputId(sc);
        name = inputName(sc);
        age = inputAge(sc);
    }

    private int inputAge(Scanner sc) {
        Pattern p = Pattern.compile("^[-]?\\d{2,}$");
        Matcher mat;
        while(true){
            System.out.println("Nhập tuổi: ");
            String strAge = sc.nextLine();
            mat =  p.matcher(strAge);
            if(!mat.find()){
                System.out.println("Tuổi phải là số!");
            }else{
                int age =  Integer.parseInt(strAge);
                if(age<18){
                    System.out.println("Tuổi phải từ 18 trở lên");
                }else{
                    return age;
                }
            }
        }
    }

    protected String inputName(Scanner sc){
        while (true){
            System.out.println("Nhập họ tên: ");
            String name = sc.nextLine();
            if(name.length()<2){
                System.out.println("Họ tên tối thiểu 2 kí tự");
            }else{
                return name;
            }
        }
    }

    private String inputId(Scanner sc) {
        Pattern p = Pattern.compile("^[a-zA-Z]{2,4}\\d{4}$");
        Matcher match;
        do{
            System.out.println("Nhập id: ");
            String id = sc.nextLine();
            match = p.matcher(id);
            if(!match.matches()){
                System.out.println("Nhập lại id!");
            }else{
                return id;
            }
        }while(true);
    }

    @Override
    public void display() {
        System.out.println("Id: "+id);
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
    }

    public abstract double getSalary();
}
