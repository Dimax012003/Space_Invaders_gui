
public class Main {
    public static void main(String[] args) {
    	MyFrame frame=new MyFrame();
    	//Bullets bullets=new Bullets(frame);
    	//frame.run();
    	 int timeToWait = 10000000; //second
         System.out.print("Scanning");
         Bullets[] bullets=new Bullets[timeToWait];
         try {
             for (int i=0; i<timeToWait ; i++) {
                 Thread.sleep(200);
                 bullets[i]=new Bullets(frame);
             }
         } catch (InterruptedException ie)
         {
             Thread.currentThread().interrupt();
         }
    }
}
