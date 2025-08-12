import java.util.*;
import java.awt.*;
import java.awt.event.*;

class ChkOrder extends Frame implements ActionListener
{
	Label l1,l2;
	Checkbox chkTea ,chkCoffee,chkSoftDrink;
	Button b1, b2;
	Panel p1,p2;
	TextArea ta;

	ChkOrder()
	{
		setLayout(new GridLayout(6,1,10,10));
		setSize(400,500);
		
		l1=new Label("Select Order :");
		l2=new Label("Order:");
		p1=new Panel();
		p2=new Panel();
		ta=new TextArea(30,60);
		p1.setLayout(new GridLayout(4,1,10,10));
		p2.setLayout(new GridLayout(2,2,10,10));
		chkTea =new Checkbox ("Tea");
		chkCoffee =new Checkbox("Coffee");
		chkSoftDrink =new Checkbox("SoftDrink");
		b1=new Button("Order");
		b2=new Button("Cancel");
	
		p1.add(l1);
		p1.add(chkTea);
		p1.add(chkCoffee);
		p1.add(chkSoftDrink);
		p2.add(b1);
		p2.add(b2);
		p2.add(l2);
		p2.add(ta);
		
		b1.addActionListener(this);
		b2.addActionListener(this);
		add(p1);
		add(p2);

		setVisible(true);
		addWindowListener(new WindowAdapter()
		{
			public void windowClosing(WindowEvent we)
			{
				System.exit(0);
			}
		});
		
	}
	
	public void actionPerformed(ActionEvent ae)
	{
		String ord="Your Order is : " ;
		if(ae.getSource()==b1)
		{
			if(chkTea.getState()== true)
			{
				ord+=" Tea ";
			}
			if(chkCoffee.getState()== true)
			{
				ord+=" Coffee ";
			}
			if(chkSoftDrink.getState()== true)
			{
				ord+=" Soft Drink";
			}
			ta.setText(ord);
		}
		else
		{
			ta.setText("Order : ");
			chkSoftDrink.setState(false);
			chkCoffee.setState(false);
			chkTea.setState(false);
		}
	}

	public static void main(String args[])
	{
		new ChkOrder();
	}
}		
		