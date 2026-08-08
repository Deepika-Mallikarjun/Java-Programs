import java.util.scanner;
public class Palindrome {
  public static void main(string[]args)
  {
  Scanner sc = new Scanner (system.in);
  System.out.print("Enter a number:")
    int n = sc. nextInt();
    int original=n;
    int reverse=0;
    while (n!=0);
    {
      int digit=n%10;
      reverse=reverse*10+digit;
      n=n/10;
    }
    if(original==reverse)
    {
      System.out.print(original+"is a palindrome");
      else
      System.out.print(original+"is not a palindrome");
  }
  sc.close();
}
}
