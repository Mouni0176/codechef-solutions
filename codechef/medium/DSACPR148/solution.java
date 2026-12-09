import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Stack<Integer> stack = new Stack<>();
		
        Scanner scanner = new Scanner(System.in);
        int test = scanner.nextInt();
        for(int k=0;k<test;k++){
            int maxi=0;
        int n= scanner.nextInt();
        int [] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i]= scanner.nextInt();
        }
        
        for(int i=0;i<n;i++){
            while((!stack.isEmpty())&&(arr[stack.peek()]>arr[i])){
                int ele = stack.peek();
                stack.pop();
                int nse = i;
                int pse= stack.isEmpty()?-1:stack.peek();
                maxi = Math.max(maxi,arr[ele]*(nse-pse-1));
            }
            stack.push(i);
        }
        while(!stack.isEmpty()){
            int ele= stack.peek();
            stack.pop();
            int nse = n;
            int pse=stack.isEmpty()?-1:stack.peek();
            maxi= Math.max(maxi,arr[ele]*(nse-pse-1));
        }
        System.out.println(maxi);
        }
	}
}
