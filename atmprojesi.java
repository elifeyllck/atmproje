package TemelKavramlaVeDegiskenler;

import java.util.Scanner;

public class atmprojesi {

	public static void main(String[] args) {
		//bakiye 1000, para yatırma çekme,bakiye sorgulama,çıkış yapma
		Scanner scan= new Scanner(System.in);
		int bakiye=1000,miktar,input;
		System.out.println("Merhaba Eylüş Bank'a hoşgeldinizz: ");
	    System.out.println("Bakiyeniz="+bakiye);
	
	    while(bakiye>0) {
	    System.out.println("1) Para Yatırma");
	    System.out.println("2) Para Çekme");
	    System.out.println("3) Bakiye Sorgulama");
	    System.out.println("4) Çıkış Yapma");
	    System.out.print("Yapmak istediğiniz işlemi seçiniz:");
	    input= scan.nextInt();
	    if(input==1) {
	    System.out.println("Yatırmak istediğiniz tutarı giriniz");
	    miktar=scan.nextInt();
	    bakiye+=miktar;
	    }
	    if(input==2) {
	    System.out.println("Çekmek istediğiniz tutarı giriniz");
	    miktar=scan.nextInt();
	    if(miktar>bakiye) {
	    	System.out.println("Yetersiz bakiye");	    }

	    	else {bakiye-=miktar;}}
	    if(input==3) {
	    	System.out.println("Güncel bakiye tutarınız="+ bakiye+"TL");
	    }if(input==4) {
	    	
	    	System.out.println("Çıkış yaptınız. Eylül Bank İyi Günler Diler Efendim");
	    break;}
	    
	    
	    }
	    
	    
	}

}
