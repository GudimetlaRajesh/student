package comeback;
class count {
    
    static int count = 0;

    
   count() {
        count++; 
    }

   
    void displayCount() {
        System.out.println("Number of objects created: " + count);
    }

    public static void main(String[] args) {
        // Creating objects
        Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();
        Student s4 = new Student();
        Student s5 = new Student();

        
        s1.displayCount();
    }
}