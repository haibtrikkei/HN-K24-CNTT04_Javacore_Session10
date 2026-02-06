package demo_baitap_trenlop;

public class Manager extends Employee implements BonusCalculator{
    private String managerId;
    private String companry;
    private Integer totalEmployeesManage;

    public Manager() {
    }

    public Manager(String name, double basicSalary, String managerId, String companry, Integer totalEmployeesManage) {
        super(name, basicSalary);
        this.managerId = managerId;
        this.companry = companry;
        this.totalEmployeesManage = totalEmployeesManage;
    }

    public String getManagerId() {
        return managerId;
    }

    public void setManagerId(String managerId) {
        this.managerId = managerId;
    }

    public String getCompanry() {
        return companry;
    }

    public void setCompanry(String companry) {
        this.companry = companry;
    }

    public Integer getTotalEmployeesManage() {
        return totalEmployeesManage;
    }

    public void setTotalEmployeesManage(Integer totalEmployeesManage) {
        this.totalEmployeesManage = totalEmployeesManage;
    }

    @Override
    public double getBonus() {
        if(totalEmployeesManage>=30){
            return 10000000;
        }else if(totalEmployeesManage>=20){
            return 7000000;
        }else if(totalEmployeesManage>=10){
            return 5000000;
        }
        return 2000000;
    }

    @Override
    public double calculateSalary() {
        return getBasicSalary() + getBonus();
    }

    @Override
    public String toString() {
        return "Manager:\nmanagerId='" + managerId + '\'' +
                "\ncompanry='" + companry + '\'' +
                "\ntotalEmployeesManage=" + totalEmployeesManage +
                "\nBasic salary: "+getBasicSalary();
    }
}
