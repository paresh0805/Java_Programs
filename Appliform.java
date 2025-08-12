import java.util.*;
import java.awt.*;
import java.awt.event.*;

class Appliform extends Frame implements ActionListener
{
	Label l1,l2,l3,l4,l5;
	TextArea ta1,ta2;
	Checkbox chkAadhar ,chkPan,chkSSC , chkHSC, chkDrive, chkMale, chkFemale;
	CheckboxGroup cbg;
	Button b1,b2;
	
	Appliform ()
	{
		setLayout(new FlowLayout());
		setSize(400,500);
		
		l1=new Label("Enter Name:");
		ta1=new TextArea();
		ta2=new TextArea();
		l2=new Label("Enter Standard:");
		l3=new Label("Choose Documents");
		l4=new Label("Choose Gender");
		l5=new Label("Submitted Information");
		chkAadhar=new Checkbox ("Aadhar Card");
		chkPan =new Checkbox("Pan Card");
		chkSSC =new Checkbox("SSC Marklist");
		chkHSC =new Checkbox("HSC Marklist");
		chkDrive =new Checkbox("Driving License");
		chkMale =new Checkbox("Male",cbg,false);
		chkFemale =new Checkbox("Female",cbg,false);
		b1=new Button("Enter");
		b2=new Button("Cancel");
	
		add(l1);
		add(ta1);
		add(l2);
		add(ta2);
		add(l3);
		add(chkAadhar);
		add(chkPan);
		add(chkSSC);
		add(chkHSC);
		add(chkDrive);
		add(l4);
		add(chkMale);
		add(chkFemale);
		add(b1);
		add(b2);
		add(l5);
		
		b1.addActionListener(this);
		b2.addActionListener(this);
		
		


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
		String doc="Name of the student : " ;
		if(ae.getSource()==b1)
		{
			doc+=(ta1.getText());
			doc+=(" Standard of the student :"+ ta2.getText()+" Documents submitted ");
			if(chkAadhar.getState()== true)
			{
				doc+=" Aadhar Card ";
			}
			if(chkPan.getState()== true)
			{
				doc+=" Pan Card ";
			}
			 if(chkSSC.getState()== true)
			{
				doc+=" SSC Marklist ";
			}
			 if(chkHSC.getState()== true)
			{
				doc+=" HSC Marklist ";
			}
			 if(chkDrive.getState()== true)
			{
				doc+=" Driving License ";
			}
			
			doc+="Gender :";
			if(chkMale.getState()==true)
			{
				doc+=" Male ";
			}
			else if(chkFemale.getState()==true)
			{
				doc+=" Female ";
			}

			l5.setText(doc);
		}
		else{
			l5.setText("Submitted Documents :");
			ta1.setText("");
			ta2.setText("");
			chkAadhar.setState(false);
			chkPan.setState(false);
			chkSSC.setState(false);
			chkHSC.setState(false);
			chkDrive.setState(false);
			chkMale.setState(false);
			chkFemale.setState(false);


		}
	}

	public static void main(String args[])
	{
		new Appliform();
	}
}		
		