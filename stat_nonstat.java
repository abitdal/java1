//static and non static 
class stat_nonstat{
	public static void main(String args[]){
		abhi();
		stat_nonstat vari=new stat_nonstat();
		vari.raval();
	}
	static void abhi(){
		System.out.println("hellow");
	}
	static void raval(){
		System.out.println("raval");
	}
}