import java.util.Scanner;

public class TwoDArray {
    public static void main(String[]args) {
    	Scanner sc = new Scanner(System.in);
        System.out.println("Enter row size:");
        int row = sc.nextInt();
        System.out.println("Enter column size:");
        int col=sc.nextInt();
        
        int[][]numbers = new int[row][col];
        
        for(int i=0 ;i<row;i++) {
        	for(int j=0;j<col;j++) {
        		numbers[i][j]=sc.nextInt();
        	}
        }
        
        for(int i=0; i<row ;i++) {
        	for(int j=0;j<col;j++) {
        		System.out.print(numbers[i][j]+" ");
        	}
        	System.out.println();
        }
        
        System.out.println("enter a value:");
        int x = sc.nextInt();
        
        for(int i=0;i<row;i++) {
        	for(int j=0;j<col;j++) {
        		if(numbers[i][j]==x) {
        			System.out.println("index :"+i+" "+j);
        		}
        	}
        }
        
        
    }
}
