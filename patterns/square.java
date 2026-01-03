package patterns;

import java.util.Scanner;

public class square {
    public static void main(String[] args) {
	    Scanner s=new Scanner(System.in);
	    int n=s.nextInt();
		for(int i=0;i<=n;i+=2){
		    for(int j=0;j<=n-i;j+=2){
		        System.out.print(" ");
		    }
		    for(int j=0;j<=i;j++){
		        System.out.print(j);
		    }
		    System.out.println();
		}
	}
}
