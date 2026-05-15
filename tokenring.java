import java.util.Scanner;
class tokenring 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("------------------------------------------------------------------------");
        System.out.print("Enter Number Of Nodes : ");
        int n = sc.nextInt();
        System.out.println("------------------------------------------------------------------------");
        
        System.out.println("Ring Formed : ");
        System.out.println("------------------------------------------------------------------------");
        for(int i = 0 ; i<n ; i++){
            System.out.print(i+" ");
        }
        System.out.println("0");
        System.out.println("------------------------------------------------------------------------");
        int choice = 0;
        int token = 0;
        do{
            System.out.println("------------------------------------------------------------------------");
            System.out.print("Enter The Sender : ");
            int sender =sc.nextInt();
            
            System.out.print("Enter The Receiver : ");
            int receiver = sc.nextInt();
            
            System.out.print("Enter The Data : ");
            int data = sc.nextInt();
            System.out.println("------------------------------------------------------------------------");
            System.out.println("Token Passing As Followed : ");
            System.out.println("------------------------------------------------------------------------");
            for(int i = token ; i!=sender ; i=(i+1)%n){
                System.out.print(i + " -> ");
            }
            System.out.println(sender);
            
            System.out.println("------------------------------------------------------------------------");
            
            System.out.println("Sender : "+ sender + " Sending Data : "+data);
            System.out.println("------------------------------------------------------------------------");
            
            for(int i= sender ; i !=receiver ; i=(i+1)%n){
                System.out.println("Data Forwarded By Node : "+ i + " To Node : "+(i+1)%n);
            }
            System.out.println("------------------------------------------------------------------------");
            System.out.println("Receiver : "+receiver+" Received The Data : "+data);
            System.out.println("------------------------------------------------------------------------");
            
            token = sender;
            
            System.out.print("Do You Want To Continue ? If YES Enter 1 , If NO Enter 0 : ");
            choice = sc.nextInt();
            
        }while(choice==1);
    }
}
