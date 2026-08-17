package javaprograms.basics;
import java.util.Scanner;

public class EMI {
	static double loan=20000;
	static double calculateEmi(double loan,int months) {
		double Emi=loan/months;
		return Emi;
	}
	  static double calculateInterest(double loanamount,int interestrate) {
		double interest=(loanamount*interestrate)/100;
		return interest;
	}
	  static double calculateTotalamount(double loanamount,int interest) {
		  double Totalamount=loanamount+interest;
		  return Totalamount;
		  
	  }
	  static double calculateGst(double amount,double percentage) {
		  double Gst=(amount*gstpercentage)/100;
		  return Gst;
	  }
	
	
	
	
		
	

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the loan:"+loan);
		System.out.println("enter the months:");
		double i=sc.nextDouble();
		System.out.println("emi is:"+calculateEmi(loan,months));
		System.out.println("enter the loanamount:"+loanamount);
		
		
		
		
	}

}
