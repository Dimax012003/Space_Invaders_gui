import java.awt.Color;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
public class MyFrame implements KeyListener {
	private JFrame frame;
	private JLabel label;
	 ImageIcon icon;
	 ImageIcon bullet;
	    JLabel bullets;
	   int yVelocity=1;
      MyFrame(){
    	  frame=new JFrame();
    	  frame.setSize(1000,1000);
          frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          frame.setLayout(null);
          frame.addKeyListener(this);
    
          icon=new ImageIcon(getClass().getResource("/Images/rocket31.png"));
          label =new JLabel(icon);
          label.setBounds(500, 500, 100, 100);
          frame.getContentPane().setBackground(Color.black);
          //label.setBackground(Color.red);
          //label.setOpaque(true);
          frame.add(label);
          //createBullets();
          frame.setVisible(true);
      }
	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
		switch(e.getKeyChar()) {
		case 'a':
			label.setLocation(label.getX()-10, label.getY());
			break;
		case 's':
			label.setLocation(label.getX(), label.getY()+10);
			break;
		case 'd':
			label.setLocation(label.getX()+10, label.getY());
			break;
		case 'w':
			label.setLocation(label.getX(), label.getY()-10);
			break;
		case 'a'+'w':
			label.setLocation(label.getX()-10, label.getY()-10);
			break;
		case 's'+'a':
			label.setLocation(label.getX()-10, label.getY()+10);
			break;
		case 'd'+'s':
			label.setLocation(label.getX()+10, label.getY()+10);
			break;
		case 'w'+'d':
			label.setLocation(label.getX()+10, label.getY()-10);
			break;
		
		}
	}
	@Override
	public void keyPressed(KeyEvent e) {
		// TODO Auto-generated method stub
		switch(e.getKeyChar()) {
		case 'a':
			label.setLocation(label.getX()-10, label.getY());
			break;
		case 's':
			label.setLocation(label.getX(), label.getY()+10);
			break;
		case 'd':
			label.setLocation(label.getX()+10, label.getY());
			break;
		case 'w':
			label.setLocation(label.getX(), label.getY()-10);
			break;
		case 'a'+'w':
			label.setLocation(label.getX()-10, label.getY()-10);
			break;
		case 's'+'a':
			label.setLocation(label.getX()-10, label.getY()+10);
			break;
		case 'd'+'s':
			label.setLocation(label.getX()+10, label.getY()+10);
			break;
		case 'w'+'d':
			label.setLocation(label.getX()+10, label.getY()-10);
			break;
		}
	}
	@Override
	public void keyReleased(KeyEvent e) {
		// TODO Auto-generated method stub
	

		
	}
	public JLabel getSpacecraft() {
		return label;
	}
	public JFrame getFrame() {
		return frame;
	}


	public void run() {
		long lasttime=System.nanoTime();
		double amountofticks=100.0;
		double ns=1000000000/amountofticks;
		
		double delta=0;
		while(true) {
			long now=System.nanoTime();
			delta+=(now-lasttime)/ns;
			lasttime=now;
			if(delta>=1) {
			delta--;
			
	

		//	System.out.print("yes");
			}
		}
	}

}
