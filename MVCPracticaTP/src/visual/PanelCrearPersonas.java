package visual;

import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JSpinner;
import javax.swing.JComboBox;
import javax.swing.JCheckBox;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class PanelCrearPersonas extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField textField;
	private JTextField textField_1;
	private JLabel lblEstudios;

	/**
	 * Create the panel.
	 */
	public PanelCrearPersonas() {
		setBackground(new Color(111, 112, 145));
		setForeground(new Color(0, 0, 0));
		setLayout(null);
		
		textField = new JTextField();
		textField.setBounds(94, 85, 115, 26);
		add(textField);
		textField.setColumns(10);
		
		JLabel lblNewLabel = new JLabel("Nombre");
		lblNewLabel.setFont(new Font("Times New Roman", Font.PLAIN, 22));
		lblNewLabel.setBounds(12, 87, 79, 24);
		add(lblNewLabel);
		
		JLabel lblNacimiento = new JLabel("Nacimiento");
		lblNacimiento.setFont(new Font("Times New Roman", Font.PLAIN, 22));
		lblNacimiento.setBounds(12, 122, 79, 24);
		add(lblNacimiento);
		
		textField_1 = new JTextField();
		textField_1.setColumns(10);
		textField_1.setBounds(94, 122, 115, 26);
		add(textField_1);
		
		lblEstudios = new JLabel("Estudios");
		lblEstudios.setFont(new Font("Times New Roman", Font.PLAIN, 22));
		lblEstudios.setBounds(12, 157, 79, 26);
		add(lblEstudios);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setBackground(new Color(177, 179, 190));
		comboBox.setBounds(94, 160, 115, 26);
		add(comboBox);
		
		JCheckBox chckbxNewCheckBox = new JCheckBox("Hij@s?");
		chckbxNewCheckBox.setBackground(new Color(111, 112, 145));
		chckbxNewCheckBox.setFont(new Font("Times New Roman", Font.PLAIN, 17));
		chckbxNewCheckBox.setBounds(104, 203, 115, 26);
		add(chckbxNewCheckBox);
		
		JButton btnNewButton = new JButton("Crear");
		btnNewButton.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnNewButton.setBounds(187, 262, 122, 32);
		add(btnNewButton);
		
		JLabel lblNewLabel_1 = new JLabel("Crea una persona");
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		lblNewLabel_1.setBounds(172, 29, 137, 32);
		add(lblNewLabel_1);

	}
}
