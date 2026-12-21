//function with overloading

class fun_ovr{
	public static void main(String args[]){
		add(5,20);
		add(5,10,50);
		add(5,50.5f);
	}
			static void add(int a,int b ){
				System.out.println("a + b ="+(a+b));
			}
						static void add(int c,int b,int e ){
							System.out.println("c + b + e="+(c+b+e));
						}
			static void add(int a,float b ){
				System.out.println("float a + b="+(a+b));
			}
		
}