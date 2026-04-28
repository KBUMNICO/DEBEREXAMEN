package ec.edu.taller;

import javax.swing.*;
import java.util.List;

public class Ventana extends JFrame {

    private JPanel panelPrincipal;
    private JTextArea txtCodigo;
    private JComboBox<String> cbTipo;
    private JComboBox<String> cbPrioridad;
    private JTextArea txtDescripcion;
    private JList<String> listPendiente;

    private JButton btnRegistrar;
    private JButton btnConsultar;
    private JButton btnAtender;
    private JButton btnListar;

    private GestorIncidentes gestor;
    private DefaultListModel<String> modeloLista;

    public Ventana() {
        gestor = new GestorIncidentes(5);
        modeloLista = new DefaultListModel<>();

        setTitle("Gestor de Incidentes de Seguridad");
        setContentPane(panelPrincipal);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 600);
        setLocationRelativeTo(null);

        configurarCombos();
        listPendiente.setModel(modeloLista);

        btnRegistrar.addActionListener(e -> registrarIncidente());
        btnConsultar.addActionListener(e -> consultarSiguienteIncidente());
        btnAtender.addActionListener(e -> atenderSiguienteIncidente());
        btnListar.addActionListener(e -> listarIncidentes());
    }

    private void configurarCombos() {
        cbTipo.removeAllItems();
        cbTipo.addItem("PHISHING");
        cbTipo.addItem("MALWARE");
        cbTipo.addItem("ACCESO_NO_AUTORIZADO");
        cbTipo.addItem("FUGA_DATOS");
        cbTipo.addItem("OTRO");

        cbPrioridad.removeAllItems();
        cbPrioridad.addItem("CRITICA");
        cbPrioridad.addItem("ALTA");
        cbPrioridad.addItem("MEDIA");
        cbPrioridad.addItem("BAJA");
    }

    private void registrarIncidente() {
        String codigo = txtCodigo.getText();
        String tipo = cbTipo.getSelectedItem().toString();
        String prioridad = cbPrioridad.getSelectedItem().toString();
        String descripcion = txtDescripcion.getText();

        IncidenteSeguridad incidente = new IncidenteSeguridad(
                codigo,
                tipo,
                descripcion,
                prioridad
        );

        boolean registrado = gestor.registrarIncidente(incidente);

        if (registrado) {
            JOptionPane.showMessageDialog(this, "Incidente registrado correctamente");
            limpiarCampos();
            listarIncidentes();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo registrar el incidente");
        }
    }

    private void consultarSiguienteIncidente() {
        IncidenteSeguridad incidente = gestor.consultarSiguienteIncidente();

        if (incidente == null) {
            JOptionPane.showMessageDialog(this, "No hay incidentes pendientes");
        } else {
            JOptionPane.showMessageDialog(this,
                    "Siguiente incidente:\n\n" +
                            "Código: " + incidente.getCodigo() + "\n" +
                            "Tipo: " + incidente.getTipo() + "\n" +
                            "Prioridad: " + incidente.getPrioridad() + "\n" +
                            "Estado: " + incidente.getEstado() + "\n" +
                            "Descripción: " + incidente.getDescripcion()
            );
        }
    }

    private void atenderSiguienteIncidente() {
        IncidenteSeguridad incidente = gestor.atenderSiguienteIncidente();

        if (incidente == null) {
            JOptionPane.showMessageDialog(this, "No hay incidentes para atender");
        } else {
            JOptionPane.showMessageDialog(this,
                    "Incidente atendido:\n\n" +
                            "Código: " + incidente.getCodigo() + "\n" +
                            "Tipo: " + incidente.getTipo() + "\n" +
                            "Prioridad: " + incidente.getPrioridad() + "\n" +
                            "Estado: " + incidente.getEstado() + "\n" +
                            "Descripción: " + incidente.getDescripcion()
            );

            listarIncidentes();
        }
    }

    private void listarIncidentes() {
        modeloLista.clear();

        List<IncidenteSeguridad> incidentes = gestor.listarIncidentes();

        if (incidentes.isEmpty()) {
            modeloLista.addElement("No hay incidentes pendientes");
            return;
        }

        for (IncidenteSeguridad incidente : incidentes) {
            modeloLista.addElement(incidente.toString());
        }
    }

    private void limpiarCampos() {
        txtCodigo.setText("");
        txtDescripcion.setText("");
        cbTipo.setSelectedIndex(0);
        cbPrioridad.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Ventana ventana = new Ventana();
            ventana.setVisible(true);
        });
    }
}