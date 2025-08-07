package DSA;


import java.util.Scanner;

public class Stack
 {
    ///  created the static array for access al mathod is vary easy
    public static int[] Stack_arr;
    public static int top = -1;
    public static int max;
    static Scanner sc = new Scanner(System.in);

    // chack Stack is empty
    public static boolean isEmpty() {
        if (top == -1) {
            return true;
        }
        return false;
    }

    // chack Stack is Full

    public static boolean isFull() {
        // sou
        if (top == max - 1) {
            return true;
        }
        return false;
    }

    // add element into stack
    public static void push() {
        if (isFull()) {
            System.out.println("Stack is overFlow!!");
        } else {
            int num;
            System.out.print("Enter element  : ");
            num = sc.nextInt();
            top++;
            Stack_arr[top] = num;
            System.out.println(num + "  is Added in stack ");
        }
    }

    // deleted element in the stack

    public static int pop() {
        if (isEmpty()) {
            System.out.println("Stack is underFlow!!");
            return 0;
        }
        else {
            int result = Stack_arr[top];
            top--;
            return result;
        }
    }

    // return the top element of the array
    public static int peek() {
        if (isEmpty()) {
            System.out.println("Stack is underflow !!");
            return 0;
        }
        else {
            return Stack_arr[top];
        }
    }

    // print all element

    public static void dispaly() {
        if (isEmpty()) {
            System.out.println("Stack is empty ");
        }
        else {
            System.out.print("The all element of the stack :  ");
            for (int i = 0; i <= top; i++) {
                System.out.print(Stack_arr[i] + " ");
            }
        }
        System.out.println();
    }


    public static void main(String[] args) {


        // ask the user size of the array
        System.out.println("................................................");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array : ");
        max = sc.nextInt();
        //assign the size in to array
        Stack_arr = new int[max];
        boolean isrunning = true;
        while (isrunning) {
            System.out.println(".....................Stack program..............");


            System.out.println(" 1 push \n 2 pop \n 3 Display \n 4 peek \n 5 isEmpty \n 6 isFull \n 7 Exit");
            System.out.println("........................................................");
            // user choice

            System.out.print("Enter your Choice : ");
            int choice = sc.nextInt();
            System.out.println(".....................................................");
            int temp;

            switch (choice) {
                case 1 -> push();
                case 2 -> {
                    temp = pop();
                    if (temp != 0) {
                        System.out.println(temp + " is deleted !!");
                    }
                }
                case 3 -> dispaly();
                case 4 -> {
                    temp = peek();
                    if (temp != 0) {
                        System.out.println("The top most element is  : " + temp);
                    }
                }
                case 5 -> {
                    if (isEmpty()) {
                        System.out.println("The stack is Empty !!");
                    } else {
                        System.out.println("The stack is not Empty !!");
                    }
                }
                case 6 -> {
                    if (isFull()) {
                        System.out.println("The Stack is Full");
                    } else {
                        System.out.println("The stack is not full");
                    }
                }
                case 7 -> {
                    isrunning = false;
                }

                default -> System.out.println("Invalid Choice !!");


            }


        }
    }
}


