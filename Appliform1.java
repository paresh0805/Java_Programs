import java.util.*;
import java.awt.*;
import java.awt.event.*;

class Appliform1 extends Frame implements ActionListener
{
	Label l1,l2,l3,l4,l5,l6;
	TextField t1,t2;
	Checkbox chkAadhar ,chkPan,chkSSC, chkLeave ,chkMale, chkFemale, chkOther,chkSC,chkNT,chkST,chkOBC,chkOPEN;
	CheckboxGroup cbg;
	Button b1,b2;
	
	Appliform1()
	{
		setLayout(new GridLayout(12,2));
		setSize(500,400);
		cbg=new CheckboxGroup();
		l1=new Label("Enter Name:");
		t1=new TextField(30);
		t2=new TextField(30);
		l2=new Label("Enter Standard:");
		l3=new Label("Choose Documents");
		l4=new Label("Choose Gender");
		l5=new Label("Submitted Information");
		l6=new Label("Choose Category");
		chkAadhar=new Checkbox ("Aadhar Card");
		chkPan =new Checkbox("Pan Card");
		chkSSC =new Checkbox("SSC Marklist");
		chkLeave=new Checkbox("Leaving Certificate");
		chkMale =new Checkbox("Male",cbg,false);
		chkFemale =new Checkbox("Female",cbg,false);
		chkOther =new Checkbox("Other",cbg,false);
		chkSC=new Checkbox("SC",cbg,false);
		chkST=new Checkbox("ST",cbg,false);
		chkNT=new Checkbox("NT",cbg,false);
		chkOBC=new Checkbox("OBC",cbg,false);
		chkOPEN=new Checkbox("OPEN",cbg,false);
		b1=new Button("Enter");
		b2=new Button("Cancel");
	
		add(l1);
		add(t1);
		add(l2);
		add(t2);
		add(l3);
		add(chkAadhar);
		add(chkPan);
		add(chkSSC);
		add(chkLeave);
		add(l4);
		add(chkMale);
		add(chkFemale);
		add(chkOther);
		add(l6);
		add(chkSC);
		add(chkST);
		add(chkNT);
		add(chkOBC);
		add(chkOPEN);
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
			doc+=(t1.getText());
			doc+=(" Standard of the student :"+ t2.getText()+" Documents submitted ");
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
			 if(chkLeave.getState()== true)
			{
				doc+=" Leaving Certificate ";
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
			else if(chkOther.getState()==true)
			{
				doc+=" Other ";
			}
			
			doc+=" Category :";
			if(chkSC.getState()==true)
			{
				doc+=" SC ";
			}
			else if(chkST.getState()==true)
			{
				doc+=" ST ";
			}
			else if(chkNT.getState()==true)
			{
				doc+=" NT ";
			}
			else if(chkOBC.getState()==true)
			{
				doc+=" OBC ";
			}
			else if(chkOPEN.getState()==true)
			{
				doc+=" OPEN ";
			}
			
		

			l5.setText(doc);
		}
		else{
			l5.setText("Submitted Documents :");
			t1.setText("");
			t2.setText("");
			chkAadhar.setState(false);
			chkPan.setState(false);
			chkSSC.setState(false);
			chkLeave.setState(false);
			chkMale.setState(false);
			chkFemale.setState(false);
			chkSC.setState(false);
			chkST.setState(false);
			chkNT.setState(false);
			chkOBC.setState(false);
			chkOPEN.setState(false);
			
			

			

		}
	}

	public static void main(String args[])
	{
		new Appliform1();
	}
}		
		