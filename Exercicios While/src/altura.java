
public class altura {
	public static void main(String[] args) {
		double j=1.34;
		double p=1.45;
		int ano=0;
		
		do {
			j=j+0.025;
			p=p+0.02;		
			ano++;
		}while(j<=p);
		System.out.println("Joao sera mais alto com:"+ano);
		
	}

}
