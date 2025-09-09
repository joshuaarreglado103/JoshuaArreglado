public class MyList {
    
    private String[] items;
    private int currentIndex;
    private int maxCapacity;

    public MyList(int size){
        this.items = new String[size];
        this.maxCapacity = size;
        this.currentIndex = 0;
    }
    public void add(String value) {
        if(this.currentIndex > this.maxCapacity){
            System.out.println("List is full");
        }
        
        this.items[this.currentIndex] = value;
        this.currentIndex++;    
        
    }
    
    public void remove(int index){
        if (currentIndex >= 0 && index < currentIndex){
            for (int a = index; a < currentIndex - 1; a++) {
                items[a] = items [a + 1];
            }
            currentIndex--;
        }
        
    }
    
    public void modify(int index, String newValue){
       if (index >= 0 && index < currentIndex){
        items[index] = newValue;
       }
        this.items[this.currentIndex] = newValue;
    }

    public void display() {
        for (int i = 0; i < this.currentIndex; i++){
            System.out.println("Item # " + (i + 1) + ": " + this.items[i]);
        }
    }
    
    public static void main(String [] args){
        MyList List = new MyList(5);

        List.add("Juan");
        List.add("Maria");
        List.add("Pedro");
        List.display();
        System.out.println();
        List.add("George");
        List.display();
        System.out.println();
        List.modify(1, "Carlos");
        List.display();
        System.out.println();
        List.remove(0);
        List.display();
    }

    







}

