import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Timer;
import java.util.TimerTask;

import javax.swing.ImageIcon;
import javax.swing.JLabel;


public class Bullets  implements ActionListener{
    ImageIcon bullet;
    JLabel bullets;
    Timer timer;
    int x=0;
    int y=0;
    MyFrame frame;
    TimerTask task;
	Bullets(MyFrame frame){
		this.frame=frame;
		bullet=new ImageIcon(getClass().getResource("/Images/newbullets.png"));
		bullets=new JLabel(bullet);
		bullets.setBounds(frame.getSpacecraft().getX()+40, frame.getSpacecraft().getY()-20, 10, 10);
		frame.getFrame().add(bullets);
	    x=frame.getSpacecraft().getX()+40;
	    y= frame.getSpacecraft().getY()-20;
	
		timer=new Timer();
	   task=new TimerTask() {
   
			@Override
			public void run() {
      			y=y-10;
				// TODO Auto-generated method stub
				bullets.setBounds(x,y,5,40 );
				
			 
		frame.getFrame().add(bullets);
//timer.schedule(task, 2000);
			}
       
	    };
	    timer.schedule(task, 10,80);
		
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		y=y+1000;
	
	}

}
