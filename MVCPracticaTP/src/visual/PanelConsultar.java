package visual;

import javax.swing.JPanel;
import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JTable;
import javax.swing.JList;
import javax.swing.table.DefaultTableModel;
import java.awt.Font;
import javax.swing.JLabel;

public class PanelConsultar extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTable table;

	/**
	 * Create the panel.
	 */
	public PanelConsultar() {
		setBackground(new Color(197, 175, 205));
		setLayout(null);
		
		JButton btnNewButton = new JButton("Nueva Persona");
		btnNewButton.setFont(new Font("Times New Roman", Font.PLAIN, 19));
		btnNewButton.setBounds(321, 84, 119, 23);
		add(btnNewButton);
		
		table = new JTable();
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"idpersona", "nombre", "nacimiento", "hijoas", "idestudio"
			}
		));
		table.setBounds(28, 58, 276, 193);
		add(table);
		
		JButton btnActualizar = new JButton("Actualizar");
		btnActualizar.setFont(new Font("Times New Roman", Font.PLAIN, 19));
		btnActualizar.setBounds(321, 139, 119, 23);
		add(btnActualizar);
		
		JButton btnEliminar = new JButton("Eliminar");
		btnEliminar.setFont(new Font("Times New Roman", Font.PLAIN, 19));
		btnEliminar.setBounds(321, 193, 119, 23);
		add(btnEliminar);
		
		JLabel lblNewLabel = new JLabel("Consultar Personas");
		lblNewLabel.setFont(new Font("Times New Roman", Font.PLAIN, 19));
		lblNewLabel.setBounds(139, 11, 155, 36);
		add(lblNewLabel);

	}

}
