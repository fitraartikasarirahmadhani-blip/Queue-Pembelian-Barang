package pQueue;
import java.util.Scanner;
class Order {
    String name;
    String item;
    int harga;
    int price;
    int qty;
    Order(String n, String i, int p, int q){
        name=n; item=i; price=p; qty=q;
    }
    String getName() { return name;}
    String getItem() { return item;}
    int getPrice() { return price; }
    int getQty() { return qty; }
}
class Node {
    Order order;
    Node next;
    Node() {}
}
class Queue{
    Node front,rear;
    int count, total;
    Queue(){}
    void enqueue(Node OrderNode){
        if(rear==null){
            front=rear=OrderNode;
        }else{
            rear.next=OrderNode;
            rear=OrderNode;
        }
        total=total+(OrderNode.order.price*OrderNode.order.qty);
    }
    void dequeue(){
        Node t=front;
        if(t==null){   //queue emty
            System.out.println("Queue is emty");
        }else if(t.next==null){  //queue only 1 item
            front=rear=null;
        }else{
            front=front.next;
            t.next=null;
        }
        if(t==null){
            System.out.println("Emty queue...");
        }else{
            System.out.println(t.order.item+" Out...");
        }
    }
    void view(){
    System.out.println("Order Queue");

    String buyer = "";

    for(Node t = front; t != null; t = t.next){

        if(!t.order.name.equals(buyer)){
            if(!buyer.equals("")) System.out.println("\n");

            buyer = t.order.name;
            System.out.println(buyer + " :");
        }   

        System.out.println("   [" + t.order.item + ", "
                           + t.order.price + ", "
                           + t.order.qty + "]");
        }
    }
}
public class appQueue {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        Queue queue = new Queue ();
        int choice=0;
        do{
            System.out.println("App Queue");
            System.out.println("1. Order\n2. Process\n3. View");
            System.out.println("4. Exit");
            System.out.print("Choice = ");
            choice=sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println("Buyer's Name = ");
                    String buyer = sc.next();
                    int again; 
                    do{
                    System.out.println("1. Shoes\n2. Sandals");
                    System.out.println("3. Jackets");
                    System.out.print("Choice = ");
                    int choice2 = sc.nextInt();
                    String item="";
                    if (choice2==1) item="Shoes";
                    else if (choice2==2) item="Sandals";
                    else if (choice2==3) item="Jacket";       
                    System.out.print("Price = ");
                    int prc = sc.nextInt();
                    System.out.print("Quantity = ");
                    int qty = sc.nextInt();
                    Order ord = new Order(buyer,item,prc,qty);
                    Node node = new Node();
                    node.order=ord;
                    queue.enqueue(node);
                    
                    System.out.print("Buy again? (1.Yes / 2.No) :  ");
                    again = sc.nextInt();
                    // input : buy again 1.Yes 2.No
                    // end loop
                 }while (again==1);
                    break;
                case 2:
                    queue.dequeue();
                    break;
                case 3: 
                    queue.view();
                    break;
                case 4: System.out.println("Thank You...");
            }
        }while(choice!=4);
    }
}
