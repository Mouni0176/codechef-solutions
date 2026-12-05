import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    static int priority(char c){
        if((c=='+')||(c=='-')) return 1;
        if((c=='*')||(c=='/')) return 2;
        if(c=='^') return 3;
        return -1;
    }
	public static void main (String[] args) throws java.lang.Exception
	{
        Scanner scanner = new Scanner(System.in);
        int n=scanner.nextInt();
        scanner.nextLine();
        while(n>0){
            String exp=scanner.next();
            Vector<Character> v=new Vector<>();
            Deque<Character>d=new ArrayDeque<>();
            int s=exp.length();
            int i=0;
            while(i<s){
                char c=exp.charAt(i);
                if(((c>='A')&& (c<='Z'))||((c>='a')&&(c<='z'))){
                    v.add(c);
                }
                else if(c=='('){
                    d.push(c);
                }
                else if(c==')'){
                   
                    while((!d.isEmpty()) &&(d.peek()!='(')){
                    
                    v.add(d.peek());
                    d.pop();
                }
                d.pop();
                }
                else{
                   
                    while((!d.isEmpty()) &&(priority(c)<=priority(d.peek()))){
                        v.add(d.peek());
                        d.pop();
                    }
                    d.push(c);
                }
                i++;
            }
           
            while(!d.isEmpty()){
                v.add(d.peek());
                d.pop();
            }
            for(char ch:v){
                System.out.print(ch);
            }
            System.out.println();
           n--; 
        }

	}
}
