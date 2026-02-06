package demo_tonghop;

import java.text.NumberFormat;

public class Main {
    public static void main(String[] args) {
        CreditCard cc = new CreditCard("NGUYEN MANH HUNG","P001","123214114214","Hung123",20000000);
        EWallet wallet = new EWallet("NGUYEN MANH HUNG","P001","0912321321",30000000);

        Payable pay = new Payable() {
            @Override
            public void pay(double amount) {
                if(amount>=10000000){
                    System.out.println("Bạn có 1000 điểm thưởng!");
                }else if(amount>=5000000){
                    System.out.println("Bạn có 500 điểm thưởng!");
                }else if(amount>=2000000){
                    System.out.println("Bạn có 200 điểm thưởng");
                }
                NumberFormat nf = NumberFormat.getNumberInstance();
                System.out.println("Bạn đã thanh toán thành công "+nf.format(amount)+" (VND)!");
                System.out.println("Hạn mức còn lại trong thẻ tín dụng: "+nf.format(cc.getCreditLimit())+" (VND)!");
            }
        };

        System.out.println("Thanh toán hàng hoá từ thẻ tín dụng: ");
        cc.pay(7000000);
        pay.pay(7000000);

        System.out.println("\nThanh toán trả thẻ tín dụng từ ví điện tử: ");
        wallet.pay(7000000);
        NumberFormat nf = NumberFormat.getNumberInstance();
        System.out.println("Bạn đã thanh toán " + nf.format(7000000)+" (VND) cho thẻ tín dụng: "+cc.getCardNumber());
        System.out.println("Số tiền còn lại trong ví: "+nf.format(wallet.getBalance()));
    }
}
