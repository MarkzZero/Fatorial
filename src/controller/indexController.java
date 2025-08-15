package controller;

public class indexController {

	public indexController() {
		super();
	}
	
	public static int fatorial(int base, int exp) {
		//Condição de parada: 
		//O expoente será igual a zero
		if(exp == 0) {
			return 1;
		}else {
			//A base será multiplicada pela função com expoente - 1
			
			return base * fatorial(base, exp - 1);
		}
		
	}

}
