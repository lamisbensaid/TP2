package tp2;

public class EX2 {

	public static void main(String[] args) {
		int x =3;
		int y=4;
		int z;
		z=x++ + y;
		int compteur = 12;
		if (compteur > 10) {
			System.out.println("compteur est plus grand que 10");	
		}
		int total = 20;
		total-= --x;
		 
		int q=17;
		int diviseur =3;
		q=q % diviseur;
		q%=diviseur;
		
		int somme = 0;
		x=1;
		
		while(x<11){
			somme +=x;
			x++;
		}
		
		System.out.println("la somme vaut :" + somme);
		}
	}


