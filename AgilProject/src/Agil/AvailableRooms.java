package Agil;
import java.awt.*;
import javax.swing.JOptionPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JTextField;
  public class AvailableRooms extends JFrame implements ActionListener {
	  private RoomBooking  booking = new RoomBooking();
	private CancelBooking cancel = new CancelBooking(booking);
	  
	  private JLabel l0 = new JLabel("Booking Accomidation Students");
	  private JLabel l1 = new JLabel("Pick a Date");
	  private JLabel l2 = new JLabel("Floor Type");
	  private JLabel l3 = new JLabel("Spefic Room");
	  private JLabel l4 = new JLabel("Check out Time");
	 
	  private JLabel l5 = new JLabel("Room Availability");
	  private JTextField t2 = new JTextField("");
	  private JLabel l6 =  new  JLabel("Show Price");
	  private JTextField t3 = new JTextField("");
	  //
	  private JPanel p1 = new JPanel();
	  
	  private JCheckBox cb1 = new JCheckBox(" Added fee for checkout ");
	  private JLabel lcb1 = new JLabel("€20 will be added if check out time is after 10:00AM");
	  
	  private JMenuBar mbar = new JMenuBar();
	  private JMenu options = new JMenu("Options");
	  private JMenuItem Help = new JMenuItem ("Help");
	  private JMenuItem exit = new JMenuItem ("exit");
	  private JMenuItem info = new JMenuItem ("info");
	  
	  private JButton showPrice = new JButton("show Price");
	  private JButton bookRoom = new JButton("Book Room");
	  private JButton cancelBooking= new JButton("Cancel Booking ");
	  
	  Integer [] dates = {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16
			  				,17,18,19,20,21,22,23,24,25,26,27,28,29,30,31};
	  
	 String [] theFloor = {"GroundFloor", "SecondFloor", "thirdFloor", "FourthFloor"};
	 String [] typesOfRooms = {" €50 SingleRoom ", "€100 SharedRoom", " €150 Terrance", " €200 En-Suite " };
	 String [] checkOutTimes = {"9:00 AM", "10:00 AM" , "11:00 AM", "12:00PM"};
	 private JComboBox<Integer> c1 = new JComboBox<Integer> (dates);
	 private JComboBox c2 = new JComboBox(theFloor);
	 private JComboBox c3 = new JComboBox(typesOfRooms);
	 private JComboBox c4 = new JComboBox(checkOutTimes);
	 
	 
	public AvailableRooms(String s) {
		super(s);
		setLayout(new BorderLayout());
		l0.setFont(new Font("TimesRoman",Font.BOLD,20));
		add(l0, BorderLayout.NORTH);
		lcb1.setForeground(Color.RED);
		
		p1.setLayout(new GridLayout(6,4,15,15));
		
		t2.setEditable(false);;
		cb1.setEnabled(false);
		t3.setEditable(false);
		//Spaceing
				
		
		p1.add(l1);
        p1.add(c1);

        p1.add(l2);
        p1.add(c2);

        p1.add(l3);
        p1.add(c3);

        p1.add(l4);
        p1.add(c4);
        
        p1.add(l5);
        p1.add(t2);
        
        p1.add(l6);
        p1.add(t3);
       
        
       this.setJMenuBar(mbar);
       mbar.add(options);
       options.add(Help);
       options.add(info);
       options.add(exit);
       

        add(p1, BorderLayout.CENTER);
        JPanel checkPanel= new JPanel(new FlowLayout(FlowLayout.CENTER));
        checkPanel.add(cb1);
        checkPanel.add(lcb1);
		
		
		JPanel buttonPanel =  new JPanel(new FlowLayout( FlowLayout.CENTER));
		buttonPanel.setLayout(new FlowLayout());
		buttonPanel.add(showPrice);
		buttonPanel.add(bookRoom);
		buttonPanel.add(cancelBooking);
		
		JPanel bottomPanel = new JPanel(new GridLayout(2,1));
		bottomPanel.add(buttonPanel);
		bottomPanel.add(checkPanel);
		add(bottomPanel,BorderLayout.SOUTH);
		
		showPrice.addActionListener(this);
		bookRoom.addActionListener(this);
		cancelBooking.addActionListener(this);
		
		
		setSize(600,400);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setVisible(true);
	}
	
	private int calculatedPrice() {
		int price =0;
		
		if(c3.getSelectedIndex()==0) {
			price=50;
		}
		if(c3.getSelectedIndex()==1) {
			price=100;
		}
		if(c3.getSelectedIndex()==2) {
			price=150;
		}
		if(c3.getSelectedIndex()==3) {
			price=200;
		}
		if(c4.getSelectedIndex()>=2) {
			price= price+20;
			cb1.setSelected(true);
		}else {
			cb1.setSelected(false);
		}
		return price;
	}
	 
	  
	@Override
	public void actionPerformed(ActionEvent e) {
			Object target = e.getSource();
			
			if(target ==showPrice) {
				
			int price = calculatedPrice();
				t3.setText(  price + "€");
				
			}
			if(target == bookRoom) {
				int date = (Integer) c1.getSelectedItem();
				String floor = (String) c2.getSelectedItem();
				String roomType = (String) c3.getSelectedItem();
				String time = (String)c4.getSelectedItem();
				int price = calculatedPrice();
				boolean result = booking.bookRoom(date, floor, roomType);
					
				if(result) {
					t2.setText("Booked");
					t3.setText( price+"€");
					try {
						new OUTPUT(date,floor,roomType,time,price);
							JOptionPane.showMessageDialog(this,"Room Booked Successfully! \nRecepit Creatd");	
						}catch(Exception ex) {
							JOptionPane.showMessageDialog(this, "Room Booked but error creating Recipt");
						}
					
				}else {
					
					t2.setText("not Available");
					JOptionPane.showMessageDialog(this,"Sorry This room is already booked!" );
				}
			}	
				
			  if(target == cancelBooking) {
				int date = (Integer) c1.getSelectedItem();
				String floor = (String) c2.getSelectedItem();
				String roomType = (String) c3.getSelectedItem();
				
				boolean success = cancel.cancelRoom(date, floor, roomType);
				
				if(success) {
					t2.setText("Available");
					
					JOptionPane.showMessageDialog(this, "Booking cancelled succesfully");
				}else {
					JOptionPane.showMessageDialog(this, "No booking Found to cancel");
				}
			}
		
		
	
	
	}
}
