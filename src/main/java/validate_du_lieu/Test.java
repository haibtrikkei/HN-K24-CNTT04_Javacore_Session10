package validate_du_lieu;

public class Test {
    public static void main(String[] args) {
        Employee e = new Employee() {
            @Override
            public double getSalary() {
                return 0;
            }
        };

        e.input();
        System.out.println("Thông tin nhân viên: ");
        e.display();
    }
}
