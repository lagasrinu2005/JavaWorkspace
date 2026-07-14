package oopos;


		class Bank {
			double getIntrestRate() {
				return 0.0;// Default rate
			}
		}
		// Subclasses overriding the method
		class SBI extends Bank {
			double getIntrestRate() {
				return 6.5;//SBIintrest  rate
			}
		}
		class HDFC extends Bank{
			double getIntrestRate() {
				return 7.0; //HDFCintrest rate
			}
		}
		class ICICI extends Bank {
			double getIntrestRate() {
				return 6.8; //ICICIintrest rate
			}
		}
		//main class to demonstrate overriding
		public class BankingSystem {
			public static void main(String[] args) {
				Bank sbi = new  SBI();
				Bank hdfc = new HDFC();
				Bank icici = new ICICI();
				System.out.println("SBI Intrest Rate:" + sbi.getIntrestRate() + "%" );
				System.out.println("HDFC Intrest Rate:"+ hdfc.getIntrestRate() + "%");
				System.out.println("ICICI Intrest Rate:"+ icici.getIntrestRate()+ "%");
			}
		}
				
				
				
				
				
				
				
				
				
			
			
			
			
			
		

	


