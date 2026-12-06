import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int t=Integer.parseInt(br.readLine());
		while(t-->0){
        int n=Integer.parseInt(br.readLine());
        String exp = br.readLine();
        Stack<Integer> stack = new Stack<>();
        for(char c:exp.toCharArray()){
            if(Character.isDigit(c)){
                stack.push(c-'0');
            }
            else{
                int b=stack.pop();
                int a = stack.pop();
                
                switch(c){
                    case '+': stack.push(a+b);
                    break;
                    case '-':stack.push(a-b);
                    break;
                    case '*':stack.push(a*b);
                    break;
                    
                }
            }
        }
                System.out.println(stack.pop());
            
        }
		}
	}

