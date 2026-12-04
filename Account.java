public class Account{
  private int acc_no;
  private double balance;
  private static float roi;
  
  static{
	  roi=7.25f;
  }
  
  public Account(){
   
  }
  public Account(int acc_no,double balance){
    this.acc_no=acc_no;
	this.balance=balance;

  }
  public Account(int acc_no){
  this acc_no=acc_no;
  }
  public double calValue(){
	  return balance*roi/100;
  }
  public static void UpdateValue(float newroi){
	  roi=newroi;
  }
}