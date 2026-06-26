package com.wip;

	public class App {
		
		public int add(int... number) {   // Variable Argument
			int result =0;
			for(int i : number) {
				result += i;
			}		
			return result;
			
		}
		
		public int multiply(int... number) {   // Variable Argument
			int result =1;
			for(int i : number) {
				result *= i;
			}		
			return result;
			
		}
		
		public int divide(int a, int b) throws ArithmeticException{   // Variable Argument
			int result =0;
			result = a/b;
			return result;
			
		}

		public static void main(String[] args) {  //Command Line Argument
			App app = new App();
			System.out.println(app.add(1,1));
			app.divide(1, 0);
			

		}

	}


