import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Stack<Integer> stack = new Stack<>();
		
       BufferedReader scanner = new BufferedReader(new InputStreamReader(System.in));
        int test = Integer.parseInt(scanner.readLine().trim());
        for(int k=0;k<test;k++){
            long maxi=0;
        int n= Integer.parseInt(scanner.readLine().trim());
        int [] arr = new int[n];
        String []parts = scanner.readLine().trim().split("\\s+");
        for(int i=0;i<n;i++){
            arr[i]= Integer.parseInt(parts[i]);
        }
        
        for(int i=0;i<n;i++){
            while((!stack.isEmpty())&&(arr[stack.peek()]>arr[i])){
                int ele = stack.peek();
                stack.pop();
                int nse = i;
                int pse= stack.isEmpty()?-1:stack.peek();
                maxi = Math.max(maxi,(long)arr[ele]*(nse-pse-1));
            }
            stack.push(i);
        }
        while(!stack.isEmpty()){
            int ele= stack.peek();
            stack.pop();
            int nse = n;
            int pse=stack.isEmpty()?-1:stack.peek();
            maxi= Math.max(maxi,(long)arr[ele]*(nse-pse-1));
        }
        System.out.println(maxi);
        }
	}
}
