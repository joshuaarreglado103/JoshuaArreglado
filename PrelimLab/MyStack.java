public class MyStack {
    private String[] stack;
    private int top;

    public MyStack(String capacity){
        this.stack = new String[capacity];
        this.top = -1;
    }
    public void push(String value){
        this.stack = new String[value];
        if(this.top < this.capacity){
            this.top++;
        }else{
            System.out.println("Stack is full.");
        }
    }
    public int pop(){
        
    }



}
