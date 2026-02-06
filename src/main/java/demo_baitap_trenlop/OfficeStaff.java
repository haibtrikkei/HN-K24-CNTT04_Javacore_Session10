package demo_baitap_trenlop;

import java.util.Date;

public class OfficeStaff extends Employee implements BonusCalculator{
    private String staffId;
    private String company;
    private Integer startYear;

    public OfficeStaff() {
    }

    public OfficeStaff(String name, double basicSalary, String staffId, String company, Integer startYear) {
        super(name, basicSalary);
        this.staffId = staffId;
        this.company = company;
        this.startYear = startYear;
    }

    public String getStaffId() {
        return staffId;
    }

    public void setStaffId(String staffId) {
        this.staffId = staffId;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public Integer getStartYear() {
        return startYear;
    }

    public void setStartYear(Integer startYear) {
        this.startYear = startYear;
    }

    @Override
    public double getBonus() {
        if(new Date().getYear()-startYear>=10){
            return 5000000;
        }else if(new Date().getYear()-startYear>=5){
            return 3000000;
        }else if(new Date().getYear()-startYear>=2){
            return 1000000;
        }
        return 0;
    }

    @Override
    public double calculateSalary() {
        return getBasicSalary() + getBonus();
    }

    @Override
    public String toString() {
        return "Employee id: "+getStaffId()+"\nName: "+getName()+"\nCompanay: "+getCompany()+"\nStart year: "+getStartYear()+"\nBasic salary: "+getBasicSalary();
    }
}
