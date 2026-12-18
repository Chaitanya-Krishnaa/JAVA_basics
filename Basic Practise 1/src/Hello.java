
class Calculator {
	int a;
	public int add() 
	{
		 System.out.println("in add");
//		int r = n1 + n2;
		return 0;
	}
}
class Hello {
	public static void main(String[] args) {
//		int num1 = 4;
//		int num2 = 2;
		Calculator calc = new Calculator();
		int result = calc.add();

		// int result = num1 + num2;
		System.out.println(result);
	}
}