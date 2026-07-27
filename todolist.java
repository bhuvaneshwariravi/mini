import java.util.Scanner;
public class todolist {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        String[] tasks=new String[10];
        int count=0;
        int choice;
        do{
            System.out.println("===TO DO LIST===");      
        System.out.println("1.add task"); 
        System.out.println("2.update task"); 
        System.out.println("3.delete task"); 
        System.out.println("4.view task"); 
        System.out.println("5.exit"); 

        System.out.println("enter choice:"); 
        choice=sc.nextInt();
        switch(choice){

            case 1:
                System.out.println("enter task"); 
                tasks[count]=sc.nextLine();
                count++;
                System.out.println("task added successfully!");
                break;
                case 2:
                    System.out.println("enter task number:");
                    int update=sc.nextInt();
                    sc.nextLine();
                    System.out.println("enter new task: ");
                    tasks[update-1]=sc.nextLine();
                    System.out.println("task updated successfully!");
                    break;
                    case 3:
                        System.out.println("enter a task number:");
                        int delete=sc.nextInt();
                        for(int i=delete-1;i<count-1;i++){
                            tasks[i]=tasks[i+1];
                        }
                        count--;
                        System.out.println("task deleted successfully!");
                        break;
                        case 4:
                            System.out.println("tasl list");
                            for (int i=0;i<count;i++){
                                System.out.println((i+1)+","+tasks[i]);
                            }
                            break;
                            case 5:
                                System.out.println("thank you!");
                                break;
                                default:
                                    System.out.println("==Invalid choice==");
                            }
        }while(choice !=5);
        sc.close();
        }
    }
    

