package ejercicio_adicional2_trimestre2;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.awt.event.ActionEvent;
import ejercicio_adicional2_trimestre2.Grafico.plataforma;
import javax.swing.DefaultComboBoxModel;

public class Grafico {
	Random ran = new Random();
	
	enum genero {
		FPS, RPG
	};

	enum plataforma {
		PS, XBOX, PC, NSWS
	};

	Videojuego v = new Videojuego();

	List<Videojuego> lista = new ArrayList<>();

	private JFrame frame;
	private JTextField txtId;
	private JTextField txtNombre;
	private JTextField txtEliminar;
	private JTextField txtCompra;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {

		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Grafico window = new Grafico();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Grafico() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		
		frame = new JFrame();
		frame.setBounds(100, 100, 667, 408);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		JLabel lblNuevosJuegos = new JLabel("Nuevos Juegos:");
		lblNuevosJuegos.setBounds(12, 16, 103, 17);
		frame.getContentPane().add(lblNuevosJuegos);

		JComboBox<plataforma> comboBoxPlataforma1 = new JComboBox<>(plataforma.values());
		comboBoxPlataforma1.setBounds(95, 151, 114, 26);
		frame.getContentPane().add(comboBoxPlataforma1);

		JComboBox<genero> comboBoxGenero1 = new JComboBox<>(genero.values());
		comboBoxGenero1.setBounds(95, 113, 114, 26);
		frame.getContentPane().add(comboBoxGenero1);

		txtId = new JTextField();
		txtId.setBounds(95, 80, 114, 21);
		frame.getContentPane().add(txtId);
		txtId.setColumns(10);

		txtNombre = new JTextField();
		txtNombre.setBounds(95, 45, 114, 21);
		frame.getContentPane().add(txtNombre);
		txtNombre.setColumns(10);

		JLabel lblNombre = new JLabel("Nombre:");
		lblNombre.setBounds(12, 45, 60, 17);
		frame.getContentPane().add(lblNombre);

		JLabel lblIdnumerico = new JLabel("Id_numerico:");
		lblIdnumerico.setBounds(12, 80, 103, 17);
		frame.getContentPane().add(lblIdnumerico);

		JLabel lblGenero = new JLabel("Genero:");
		lblGenero.setBounds(12, 118, 60, 17);
		frame.getContentPane().add(lblGenero);

		JLabel lblPlataforma = new JLabel("Plataforma:");
		lblPlataforma.setBounds(12, 156, 103, 17);
		frame.getContentPane().add(lblPlataforma);

		JComboBox<genero> comboBoxGenero2 = new JComboBox<>(genero.values());
		comboBoxGenero2.setBounds(310, 42, 114, 26);
		frame.getContentPane().add(comboBoxGenero2);

		JComboBox<plataforma> comboBoxPlataforma2 = new JComboBox<>(plataforma.values());
		comboBoxPlataforma2.setBounds(476, 42, 141, 26);
		frame.getContentPane().add(comboBoxPlataforma2);

		JButton btnCrear = new JButton("Crear");
		btnCrear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int id_num = 0;
				try {
					id_num = Integer.parseInt(txtId.getText());
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(frame, "Por favor, introduce un número válido para el ID.");
				}
				String nombre = txtNombre.getText();
				genero generoSeleccionado = genero.valueOf(comboBoxGenero1.getSelectedItem().toString());
				plataforma plataformaSeleccionado = plataforma
						.valueOf(comboBoxPlataforma1.getSelectedItem().toString());
				lista.add(v = new Videojuego(id_num, nombre, generoSeleccionado, plataformaSeleccionado,
						ran.nextInt(1, 50),ran.nextDouble(100)));
				txtId.setText("");
				txtNombre.setText("");

			}
		});
		btnCrear.setBounds(95, 189, 114, 27);
		frame.getContentPane().add(btnCrear);

		JLabel lblMostrarPorGenero = new JLabel("Mostrar por genero:");
		lblMostrarPorGenero.setBounds(310, 16, 128, 17);
		frame.getContentPane().add(lblMostrarPorGenero);

		JTextArea textArea1 = new JTextArea();
		JScrollPane textArea = new JScrollPane(textArea1);
		textArea.setBounds(294, 79, 130, 73);
		frame.getContentPane().add(textArea);

		JButton btnMostrar = new JButton("Mostrar");
		btnMostrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				genero generoSeleccionado = genero.valueOf(comboBoxGenero2.getSelectedItem().toString());
				textArea1.setText("");
				for (Videojuego l : lista) {
					if (l.getGenero().equals(generoSeleccionado)) {
						textArea1.setText(textArea1.getText() + l.getNombre() + "\n");
					}
				}
			}
		});

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(486, 80, 128, 73);
		frame.getContentPane().add(scrollPane);

		JTextArea textArea2 = new JTextArea();
		scrollPane.setViewportView(textArea2);
		btnMostrar.setBounds(310, 168, 114, 27);
		frame.getContentPane().add(btnMostrar);

		JLabel lblMostrarPorPlataforma = new JLabel("Mostrar por plataforma:");
		lblMostrarPorPlataforma.setBounds(476, 16, 153, 17);
		frame.getContentPane().add(lblMostrarPorPlataforma);

		JButton btnMostrar_1 = new JButton("Mostrar");
		btnMostrar_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				plataforma plataformaSeleccionado = plataforma
						.valueOf(comboBoxPlataforma2.getSelectedItem().toString());
				textArea2.setText("");
				for (Videojuego l : lista) {
					if (l.getPlataforma().equals(plataformaSeleccionado)) {
						textArea2.setText(textArea2.getText() + l.getNombre() + "\n");
					}
				}
			}
		});
		btnMostrar_1.setBounds(476, 168, 141, 27);
		frame.getContentPane().add(btnMostrar_1);

		JLabel lblEliminarPorIdnumerico = new JLabel("Eliminar por Id_numerico:");
		lblEliminarPorIdnumerico.setBounds(12, 279, 163, 17);
		frame.getContentPane().add(lblEliminarPorIdnumerico);

		txtEliminar = new JTextField();
		txtEliminar.setBounds(173, 277, 114, 21);
		frame.getContentPane().add(txtEliminar);
		txtEliminar.setColumns(10);

		JButton btnNewButton = new JButton("Eliminar");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				int id_num = 0;
				try {
					id_num = Integer.parseInt(txtEliminar.getText());
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(frame, "Por favor, introduce un número válido para el ID.");
				}
				for (int i = 0; i < lista.size(); i++) {
					if (lista.get(i).getId_numerico() == id_num) {
						lista.remove(i);
					}
				}
			}
		});
		btnNewButton.setBounds(173, 309, 114, 27);
		frame.getContentPane().add(btnNewButton);
		
		JLabel lblNombreCompra = new JLabel("Nombre:");
		lblNombreCompra.setBounds(310, 207, 60, 17);
		frame.getContentPane().add(lblNombreCompra);
		
		txtCompra = new JTextField();
		txtCompra.setBounds(384, 205, 114, 21);
		frame.getContentPane().add(txtCompra);
		txtCompra.setColumns(10);
		
		JScrollPane scrollPane_1 = new JScrollPane();
		scrollPane_1.setBounds(373, 279, 214, 73);
		frame.getContentPane().add(scrollPane_1);
		
		JTextArea txtrCompra = new JTextArea();
		scrollPane_1.setViewportView(txtrCompra);
		
		JComboBox comboBoxPlatCompra = new JComboBox();
		comboBoxPlatCompra.setModel(new DefaultComboBoxModel(plataforma.values()));
		comboBoxPlatCompra.setBounds(507, 236, 103, 26);
		frame.getContentPane().add(comboBoxPlatCompra);
		
		JLabel lblPlataformaCompra = new JLabel("Plataforma:");
		lblPlataformaCompra.setBounds(507, 207, 83, 17);
		frame.getContentPane().add(lblPlataformaCompra);
		
		JButton btnComprar = new JButton("Comprar");
		btnComprar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				int id_num = Integer.parseInt(txtCompra.getText());
				plataforma plataformaCompra = plataforma
						.valueOf(comboBoxPlatCompra.getSelectedItem().toString());
				for (Videojuego p : lista) {
					if (p.getUnidades()<1) {
				    	p.setUnidades(1);
				    }
				    if (p.getId_numerico() == id_num&&p.getPlataforma().equals(plataformaCompra)) {
				        p.setUnidades(p.getUnidades() - 1);
				        break;
				    }
				    
				}
				
				txtrCompra.setText(
					    "Compra realizada de: " +
					    lista.stream()
					        .filter(p -> p.getId_numerico() == id_num&&p.getPlataforma().equals(plataformaCompra))
					        .map(p -> p.getNombre() + 
					             " de la plataforma " + plataformaCompra +
					             " unidades restantes: " + p.getUnidades() +
					             " por un precio de: " + String.format("%.2f", p.getPrecio()))
					        .findFirst()
					        .orElse("Producto no encontrado")
					);

			}
		});
		btnComprar.setBounds(373, 238, 105, 27);
		frame.getContentPane().add(btnComprar);
		
	}
}
