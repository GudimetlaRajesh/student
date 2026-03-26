package comeback;
class GarbageCollectionDemo {
	
		      protected void finalize() throws Throwable {
		        System.out.println("Object is garbage collected");
		    }

		    public static void main(String[] args) {

		        
		        GarbageCollectionDemo obj1 = new GarbageCollectionDemo();
		        obj1 = null; 

		       
		        GarbageCollectionDemo obj2 = new GarbageCollectionDemo();
		        obj2 = new GarbageCollectionDemo(); 
		      

		     
		        new GarbageCollectionDemo(); 
		        
		        System.gc();

		        System.out.println("End of main method");
		    }
		}

