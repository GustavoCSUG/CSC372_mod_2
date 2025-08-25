package java3;
import javax.swing.*;
import javax.swing.JTextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;


public class brthdaycalc {
	
	private JTextField BirthdayInputField;
	private JLabel ageResult;
	private JLabel Label_1;
	private JLabel inputPrompt;
	
	public void CalculatorGUI() {
		JFrame myFrame = new JFrame();
		final int F_WIDTH = 600;
		final int F_HEIGHT = 600;
		myFrame.setSize(F_WIDTH, F_HEIGHT);
		myFrame.setTitle("Age Calculator");
		myFrame.setVisible(true); 
		myFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		ageResult = new JLabel("Age:");
		
		JButton calculateButton = new JButton("Calculate");
		
		Label_1 = new JLabel("Enter Birthday and click submit");
		inputPrompt = new JLabel("Enter Birthday (MM/DD/YYYY)");
		BirthdayInputField = new JTextField(10);
		
		calculateButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				String birthdayString = BirthdayInputField.getText();
				Label_1.setText("You Entered:" + birthdayString);
				calculateAndDisplayAge();
			}
		});
		
		
		JPanel panel = new JPanel();
        panel.add(inputPrompt);
        panel.add(BirthdayInputField);
        panel.add(calculateButton);
        panel.add(ageResult);
        panel.add(Label_1);
        myFrame.add(panel);
	}
	
	
		
	private void calculateAndDisplayAge() {
		String birthdayString = BirthdayInputField.getText();
		
		try {
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
			LocalDate birthDate = LocalDate.parse(birthdayString, formatter);

            LocalDate currentDate = LocalDate.now(); // Get current date

            int age = AgeCalculator.calculateAge(birthDate, currentDate);

            ageResult.setText("Age: " + age + " years");

        }catch (DateTimeParseException ex) {
            ageResult.setText("Invalid birthday format.");
            System.err.println("Error parsing birthday: " + ex.getMessage());
        }
		
	}
	
	public static void main(String[] args) {
		 brthdaycalc obj = new brthdaycalc();
	        obj.CalculatorGUI();}

	    

		
	
	
		
	
		
}
