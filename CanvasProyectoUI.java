import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class CanvasProyectoUI extends JFrame {

    private JComboBox<String> comboProyectos;
    private JButton btnEstado;
    private JTextArea areaDetalles;
    private JTextArea areaHistorial;
    private JTextArea areaObservaciones;
    private boolean enUso = true;

    private Map<String, Map<String, Map<String, String>>> datos;
    private DefaultListModel<String> modeloPlan, modeloEjec, modeloTerm;
    private JList<String> listaPlan, listaEjec, listaTerm;

    public CanvasProyectoUI() {
        setTitle("Canvas por Proyecto");
        setSize(1200, 750);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        datos = new HashMap<>();
        inicializarDatos();

        JPanel panelSuperior = new JPanel(new FlowLayout());
        comboProyectos = new JComboBox<>(datos.keySet().toArray(new String[0]));
        btnEstado = new JButton("USO");
        panelSuperior.add(new JLabel("PROYECTO:"));
        panelSuperior.add(comboProyectos);
        panelSuperior.add(btnEstado);
        add(panelSuperior, BorderLayout.NORTH);

        JPanel panelEtapas = new JPanel(new GridLayout(1, 3));
        modeloPlan = new DefaultListModel<>();
        modeloEjec = new DefaultListModel<>();
        modeloTerm = new DefaultListModel<>();

        listaPlan = crearLista("Planificado", modeloPlan);
        listaEjec = crearLista("Ejecutado", modeloEjec);
        listaTerm = crearLista("Terminado", modeloTerm);

        panelEtapas.add(wrapPanelConBotones(listaPlan, "Planificado", false, true));
        panelEtapas.add(wrapPanelConBotones(listaEjec, "Ejecutado", true, true));
        panelEtapas.add(wrapPanelConBotones(listaTerm, "Terminado", true, false));

        add(panelEtapas, BorderLayout.CENTER);

        JPanel panelInferior = new JPanel(new GridLayout(1, 3));

        areaDetalles = new JTextArea();
        areaDetalles.setBorder(BorderFactory.createTitledBorder("Detalles"));
        areaDetalles.setEditable(false);
        panelInferior.add(new JScrollPane(areaDetalles));

        areaHistorial = new JTextArea();
        areaHistorial.setBorder(BorderFactory.createTitledBorder("Historial"));
        areaHistorial.setEditable(false);
        panelInferior.add(new JScrollPane(areaHistorial));

        areaObservaciones = new JTextArea();
        areaObservaciones.setBorder(BorderFactory.createTitledBorder("Observaciones"));
        areaObservaciones.setEditable(true);
        panelInferior.add(new JScrollPane(areaObservaciones));

        add(panelInferior, BorderLayout.SOUTH);

        comboProyectos.addActionListener(e -> cargarTareas());
        btnEstado.addActionListener(e -> {
            enUso = !enUso;
            btnEstado.setText(enUso ? "USO" : "CERRADO");
        });

        cargarTareas();
    }

    private JPanel wrapPanelConBotones(JList<String> lista, String etapa, boolean mostrarAtras, boolean mostrarAdelante) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(etapa));
        panel.add(new JScrollPane(lista), BorderLayout.CENTER);

        JPanel botones = new JPanel(new GridLayout(1, 2));
        if (mostrarAtras) {
            JButton btnAtras = new JButton("←");
            btnAtras.addActionListener(e -> moverTarea(lista, obtenerEtapaAnterior(etapa), etapa));
            botones.add(btnAtras);
        }
        if (mostrarAdelante) {
            JButton btnAdelante = new JButton("→");
            btnAdelante.addActionListener(e -> moverTarea(lista, obtenerEtapaSiguiente(etapa), etapa));
            botones.add(btnAdelante);
        }

        panel.add(botones, BorderLayout.SOUTH);
        return panel;
    }

    private JList<String> crearLista(String etapa, DefaultListModel<String> modelo) {
        JList<String> lista = new JList<>(modelo);
        lista.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        lista.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                String proyecto = (String) comboProyectos.getSelectedItem();
                String tarea = lista.getSelectedValue();
                if (tarea != null) {
                    String detalles = datos.get(proyecto).get(etapa).get(tarea);
                    areaDetalles.setText("Tarea: " + tarea + "\n" + detalles + "\n");
                }
            }
        });
        return lista;
    }

    private void moverTarea(JList<String> lista, String destino, String origen) {
        if (!enUso) return;

        String tarea = lista.getSelectedValue();
        if (tarea == null || destino == null) return;

        String proyecto = (String) comboProyectos.getSelectedItem();
        Map<String, Map<String, String>> etapas = datos.get(proyecto);
        String detalle = etapas.get(origen).remove(tarea);
        etapas.get(destino).put(tarea, detalle);

        getModeloPorEtapa(origen).removeElement(tarea);
        getModeloPorEtapa(destino).addElement(tarea);

        String log = "[" + proyecto + "] Movido: '" + tarea + "' de " + origen + " a " + destino + "\n";
        areaDetalles.append(log);
        areaHistorial.append(log);
    }

    private String obtenerEtapaAnterior(String actual) {
        switch (actual) {
            case "Ejecutado": return "Planificado";
            case "Terminado": return "Ejecutado";
            default: return null;
        }
    }

    private String obtenerEtapaSiguiente(String actual) {
        switch (actual) {
            case "Planificado": return "Ejecutado";
            case "Ejecutado": return "Terminado";
            default: return null;
        }
    }

    private DefaultListModel<String> getModeloPorEtapa(String etapa) {
        switch (etapa) {
            case "Planificado": return modeloPlan;
            case "Ejecutado": return modeloEjec;
            case "Terminado": return modeloTerm;
            default: return null;
        }
    }

    private void cargarTareas() {
        modeloPlan.clear();
        modeloEjec.clear();
        modeloTerm.clear();
        areaDetalles.setText("");

        String proyecto = (String) comboProyectos.getSelectedItem();
        Map<String, Map<String, String>> etapas = datos.get(proyecto);
        for (String tarea : etapas.get("Planificado").keySet()) modeloPlan.addElement(tarea);
        for (String tarea : etapas.get("Ejecutado").keySet()) modeloEjec.addElement(tarea);
        for (String tarea : etapas.get("Terminado").keySet()) modeloTerm.addElement(tarea);
    }

    private void inicializarDatos() {
        String[] proyectos = {"Compra de Servidores", "Implementación de Red", "Proyectos FISI", "Curso ASI"};
        for (String p : proyectos) {
            Map<String, Map<String, String>> etapas = new LinkedHashMap<>();
            etapas.put("Planificado", new LinkedHashMap<>());
            etapas.put("Ejecutado", new LinkedHashMap<>());
            etapas.put("Terminado", new LinkedHashMap<>());
            datos.put(p, etapas);
        }

        datos.get("Compra de Servidores").get("Planificado").put("Analizar requisitos", "Responsable: Juan\nFecha: 01-06-2025\nObservaciones: Verificar capacidad");
        datos.get("Compra de Servidores").get("Planificado").put("Cotizar precios", "Responsable: Carla\nFecha: 03-06-2025\nObservaciones: Revisar proveedores");

        datos.get("Implementación de Red").get("Planificado").put("Diseño topología", "Responsable: Luis\nFecha: 05-06-2025\nObservaciones: Consultar con infraestructura");
        datos.get("Implementación de Red").get("Planificado").put("Compra de equipos", "Responsable: Ana\nFecha: 06-06-2025\nObservaciones: Evaluar compatibilidad");

        datos.get("Proyectos FISI").get("Planificado").put("Buscar ubicacion", "Responsable: Arnol\nFecha: 05-06-2025\nObservaciones: Consultar con infraestructura");
        datos.get("Proyectos FISI").get("Planificado").put("Gestion de laboratorios", "Responsable: Jose\nFecha: 06-06-2025\nObservaciones: Evaluar compatibilidad");

        datos.get("Curso ASI").get("Planificado").put("Elaborar Canva", "Responsable: Pepe\nFecha: 05-06-2025\nObservaciones: Consultar con infraestructura");
        datos.get("Curso ASI").get("Planificado").put("Elaboracion", "Responsable: Pepa\nFecha: 06-06-2025\nObservaciones: Evaluar compatibilidad");
        datos.get("Curso ASI").get("Planificado").put("Investigacion", "Responsable: Pepo\nFecha: 06-06-2025\nObservaciones: Evaluar compatibilidad");
        datos.get("Curso ASI").get("Planificado").put("Busqueda del problema", "Responsable: Papa\nFecha: 06-06-2025\nObservaciones: Evaluar compatibilidad");
        datos.get("Curso ASI").get("Planificado").put("Gestion", "Responsable: Pipa\nFecha: 06-06-2025\nObservaciones: Evaluar compatibilidad");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CanvasProyectoUI().setVisible(true));
    }
}

