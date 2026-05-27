
package tareanodos;

import java.awt.*;
import java.util.Iterator;
import java.util.NoSuchElementException;
import javax.swing.*;

// ==========================================
// CONTRATOS DE DISEÑO (INTERFACES)
// ==========================================

interface EstrategiaOrdenamiento<T extends Comparable<T>> {
    void ordenar(ListaDobleImpl<T> lista);
}

interface IListaDoble<T extends Comparable<T>> extends Iterable<T> {
    void agregar(T dato); // Agrega al final por defecto o según lógica de inserción
    boolean buscar(T valorBuscado);
    boolean modificar(T valorOriginal, T nuevoValor);
    boolean eliminar(T valorAEliminar);
    void vaciar();
    int getSize();
    boolean isEmpty();
    void ordenar(EstrategiaOrdenamiento<T> estrategia);
}

// ==========================================
// IMPLEMENTACIONES DEL NÚCLEO (LISTA DOBLE)
// ==========================================

class OrdenamientoBurbujaDoble<T extends Comparable<T>> implements EstrategiaOrdenamiento<T> {
    @Override
    public void ordenar(ListaDobleImpl<T> lista) {
        NodoDoble<T> inicio = lista.getCola(); 
        if (inicio == null || inicio.getSgte() == null) return;
        
        boolean huboIntercambio;
        do {
            huboIntercambio = false;
            NodoDoble<T> actual = inicio;
            
            while (actual.getSgte() != null) {
                if (actual.getDato().compareTo(actual.getSgte().getDato()) > 0) {
                    T temp = actual.getDato();
                    actual.setDato(actual.getSgte().getDato());
                    actual.getSgte().setDato(temp);
                    huboIntercambio = true;
                }
                actual = actual.getSgte();
            }
        } while (huboIntercambio);
    }
}

class NodoDoble<T> {
    private T dato;
    private NodoDoble<T> ant;  // Puntero Anterior (según tu diagrama)
    private NodoDoble<T> sgte; // Puntero Siguiente

    public NodoDoble(T dato) {
        this.dato = dato;
        this.ant = null;
        this.sgte = null;
    }

    public T getDato() { return dato; }
    public void setDato(T dato) { this.dato = dato; }
    public NodoDoble<T> getAnt() { return ant; }
    public void setAnt(NodoDoble<T> ant) { this.ant = ant; }
    public NodoDoble<T> getSgte() { return sgte; }
    public void setSgte(NodoDoble<T> sgte) { this.sgte = sgte; }
}

class ListaDobleImpl<T extends Comparable<T>> implements IListaDoble<T> {
    private NodoDoble<T> cabeza; // Cabeza (derecha en tu diagrama de inserción)
    private NodoDoble<T> cola;   // Cola (izquierda en tu diagrama de inserción)
    private int size;

    public ListaDobleImpl() {
        this.cabeza = null;
        this.cola = null;
        this.size = 0;
    }

    public NodoDoble<T> getCabeza() { return cabeza; }
    public NodoDoble<T> getCola() { return cola; }

    @Override public int getSize() { return size; }
    @Override public boolean isEmpty() { return cabeza == null; }

    @Override
    public void vaciar() {
        this.cabeza = null;
        this.cola = null;
        this.size = 0;
    }

    @Override
    public void agregar(T dato) {
        NodoDoble<T> nuevoNodo = new NodoDoble<>(dato);
        if (isEmpty()) {
            cabeza = nuevoNodo;
            cola = nuevoNodo;
        } else {
            // Siguiendo el esquema de la lógica de tu gráfico (conectar por la cola)
            nuevoNodo.setSgte(cola);
            cola.setAnt(nuevoNodo);
            cola = nuevoNodo;
        }
        size++;
    }

    @Override
    public boolean buscar(T valorBuscado) {
        for (T elemento : this) {
            if (elemento.equals(valorBuscado)) return true;
        }
        return false;
    }

    @Override
    public boolean modificar(T valorOriginal, T nuevoValor) {
        NodoDoble<T> actual = cola; // Recorremos desde la cola a la cabeza
        while (actual != null) {
            if (actual.getDato().equals(valorOriginal)) {
                actual.setDato(nuevoValor);
                return true;
            }
            actual = actual.getSgte();
        }
        return false;
    }

    @Override
    public boolean eliminar(T valorAEliminar) {
        if (isEmpty()) return false;

        NodoDoble<T> actual = cola;
        while (actual != null && !actual.getDato().equals(valorAEliminar)) {
            actual = actual.getSgte();
        }

        if (actual == null) return false; // No encontrado

        if (actual == cola) {
            cola = actual.getSgte();
            if (cola != null) cola.setAnt(null);
            else cabeza = null;
        } else if (actual == cabeza) {
            cabeza = actual.getAnt();
            if (cabeza != null) cabeza.setSgte(null);
            else cola = null;
        } else {
            actual.getAnt().setSgte(actual.getSgte());
            actual.getSgte().setAnt(actual.getAnt());
        }

        size--;
        return true;
    }

    @Override
    public void ordenar(EstrategiaOrdenamiento<T> estrategia) {
        estrategia.ordenar(this);
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            private NodoDoble<T> actual = cola; // Iteramos desde cola para la visualización secuencial
            @Override public boolean hasNext() { return actual != null; }
            @Override
            public T next() {
                if (!hasNext()) throw new NoSuchElementException();
                T dato = actual.getDato();
                actual = actual.getSgte();
                return dato;
            }
        };
    }
}

// ==========================================
// CAPA DE INTERFAZ GRÁFICA DE USUARIO (GUI)
// ==========================================

class VentanaPrincipal extends JFrame {
    private final IListaDoble<Integer> lista;
    private final JTextField txtDatoPrincipal;
    private final JTextField txtDatoSecundario;
    private final JPanel pnlVisualizacion;
    private final JLabel lblInfoSize;

    private static final int ANCHO_NODO = 85;
    private static final int ALTO_NODO = 45;
    private static final int ESPACIADO = 55;

    public VentanaPrincipal() {
        this.lista = new ListaDobleImpl<>();
        
        setTitle("Estructura de Datos - Lista Doblemente Enlazada");
        setSize(950, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- Panel Superior: Formulario ---
        JPanel pnlInputs = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        pnlInputs.setBorder(BorderFactory.createTitledBorder("Panel de Control de Datos"));
        
        pnlInputs.add(new JLabel("Dato / Clave:"));
        txtDatoPrincipal = new JTextField(6);
        pnlInputs.add(txtDatoPrincipal);

        pnlInputs.add(new JLabel("Nuevo Dato (Modificar):"));
        txtDatoSecundario = new JTextField(6);
        pnlInputs.add(txtDatoSecundario);
        
        add(pnlInputs, BorderLayout.NORTH);

        // --- Panel Central: Renderizado ---
        pnlVisualizacion = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                dibujarEstructuraNodosDobles(g);
            }
        };
        pnlVisualizacion.setBackground(new Color(240, 244, 248));
        JScrollPane scrollPane = new JScrollPane(pnlVisualizacion);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Representación Gráfica (Lista Doble)"));
        add(scrollPane, BorderLayout.CENTER);

        // --- Panel Inferior: Menú de Operaciones Requeridas ---
        JPanel pnlBotones = new JPanel(new GridLayout(2, 4, 8, 8));
        pnlBotones.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        JButton btnAgregar = new JButton("AGREGAR");
        JButton btnMostrar = new JButton("MOSTRAR (Refrescar)");
        JButton btnBuscar = new JButton("BUSCAR");
        JButton btnModificar = new JButton("MODIFICAR");
        JButton btnEliminar = new JButton("ELIMINAR");
        JButton btnOrdenar = new JButton("ORDENAR");
        JButton btnLimpiar = new JButton("VACIAR");
        lblInfoSize = new JLabel("Elementos: 0", SwingConstants.CENTER);
        lblInfoSize.setFont(new Font("Segoe UI", Font.BOLD, 12));

        pnlBotones.add(btnAgregar);
        pnlBotones.add(btnMostrar);
        pnlBotones.add(btnBuscar);
        pnlBotones.add(btnModificar);
        pnlBotones.add(btnEliminar);
        pnlBotones.add(btnOrdenar);
        pnlBotones.add(btnLimpiar);
        pnlBotones.add(lblInfoSize);

        add(pnlBotones, BorderLayout.SOUTH);

        // --- Registro de Eventos ---
        btnAgregar.addActionListener(e -> ejecutarAccion(Accion.AGREGAR));
        btnMostrar.addActionListener(e -> refrescarPantalla());
        btnBuscar.addActionListener(e -> ejecutarAccion(Accion.BUSCAR));
        btnModificar.addActionListener(e -> ejecutarAccion(Accion.MODIFICAR));
        btnEliminar.addActionListener(e -> ejecutarAccion(Accion.ELIMINAR));
        btnOrdenar.addActionListener(e -> ejecutarAccion(Accion.ORDENAR));
        btnLimpiar.addActionListener(e -> {
            lista.vaciar();
            refrescarPantalla();
        });
    }

    private enum Accion {
        AGREGAR, BUSCAR, MODIFICAR, ELIMINAR, ORDENAR
    }

    private void ejecutarAccion(Accion accion) {
        try {
            switch (accion) {
                case AGREGAR -> {
                    int val = Integer.parseInt(txtDatoPrincipal.getText().trim());
                    lista.agregar(val);
                    txtDatoPrincipal.setText("");
                }
                case BUSCAR -> {
                    int val = Integer.parseInt(txtDatoPrincipal.getText().trim());
                    if (lista.buscar(val)) {
                        JOptionPane.showMessageDialog(this, "El elemento " + val + " SÍ existe en la lista doble.", "Búsqueda exitosa", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(this, "El valor " + val + " no fue localizado.", "Resultado", JOptionPane.WARNING_MESSAGE);
                    }
                }
                case MODIFICAR -> {
                    int original = Integer.parseInt(txtDatoPrincipal.getText().trim());
                    int nuevo = Integer.parseInt(txtDatoSecundario.getText().trim());
                    if (lista.modificar(original, nuevo)) {
                        txtDatoPrincipal.setText("");
                        txtDatoSecundario.setText("");
                    } else {
                        JOptionPane.showMessageDialog(this, "Elemento original no encontrado.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
                case ELIMINAR -> {
                    int val = Integer.parseInt(txtDatoPrincipal.getText().trim());
                    if (lista.eliminar(val)) {
                        txtDatoPrincipal.setText("");
                    } else {
                        JOptionPane.showMessageDialog(this, "No se encontró el valor para eliminar.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
                case ORDENAR -> lista.ordenar(new OrdenamientoBurbujaDoble<>());
            }
            refrescarPantalla();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Por favor, ingrese valores numéricos válidos.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void refrescarPantalla() {
        lblInfoSize.setText("Elementos: " + lista.getSize());
        int nuevoAncho = lista.getSize() * (ANCHO_NODO + ESPACIADO) + 180;
        pnlVisualizacion.setPreferredSize(new Dimension(nuevoAncho, pnlVisualizacion.getHeight()));
        pnlVisualizacion.revalidate();
        pnlVisualizacion.repaint();
    }

    private void dibujarEstructuraNodosDobles(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int x = 60;
        int y = Math.max(20, pnlVisualizacion.getHeight() / 2 - (ALTO_NODO / 2));

        ListaDobleImpl<Integer> impl = (ListaDobleImpl<Integer>) this.lista;
        NodoDoble<Integer> actual = impl.getCola(); // Empezamos desde la cola hacia adelante

        if (actual == null) {
            g2.setColor(new Color(192, 57, 43));
            g2.setFont(new Font("Segoe UI", Font.BOLD, 14));
            g2.drawString("Lista Vacía (cabeza = null, cola = null)", x, y + 25);
            return;
        }

        while (actual != null) {
            // Dibujar estructura del Nodo Doble (3 secciones visuales internas)
            g2.setColor(new Color(46, 204, 113)); // Verde para diferenciar la doble vía
            g2.fillRoundRect(x, y, ANCHO_NODO, ALTO_NODO, 8, 8);
            g2.setColor(new Color(39, 174, 96));
            g2.setStroke(new BasicStroke(2));
            g2.drawRoundRect(x, y, ANCHO_NODO, ALTO_NODO, 8, 8);

            // Líneas divisorias internas del nodo [ ant | dato | sgte ]
            g2.drawLine(x + 20, y, x + 20, y + ALTO_NODO);
            g2.drawLine(x + ANCHO_NODO - 20, y, x + ANCHO_NODO - 20, y + ALTO_NODO);

            // Textos de punteros técnicos sutiles
            g2.setFont(new Font("Segoe UI", Font.PLAIN, 9));
            g2.setColor(new Color(240, 240, 240));
            g2.drawString("ant", x + 3, y + 12);
            g2.drawString("sgte", x + ANCHO_NODO - 19, y + 12);

            // Imprimir el valor central
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("Segoe UI", Font.BOLD, 14));
            FontMetrics fm = g2.getFontMetrics();
            String txt = String.valueOf(actual.getDato());
            int txtX = x + 20 + ((ANCHO_NODO - 40) - fm.stringWidth(txt)) / 2;
            int txtY = y + ((ALTO_NODO - fm.getHeight()) / 2) + fm.getAscent();
            g2.drawString(txt, txtX, txtY);

            // Dibujar etiquetas de Punteros de Control de la lista (CABEZA y COLA)
            g2.setFont(new Font("Segoe UI", Font.BOLD, 11));
            if (actual == impl.getCola()) {
                g2.setColor(new Color(142, 68, 173));
                g2.drawString("← COLA", x, y - 8);
            }
            if (actual == impl.getCabeza()) {
                g2.setColor(new Color(230, 126, 34));
                g2.drawString("CABEZA →", x + 15, y + ALTO_NODO + 15);
            }

            // Flechas de doble enlace (Siguiente y Anterior)
            if (actual.getSgte() != null) {
                g2.setColor(new Color(44, 62, 80));
                g2.setStroke(new BasicStroke(2.0f));
                
                // Flecha de ida (sgte)
                int lY1 = y + 15;
                g2.drawLine(x + ANCHO_NODO, lY1, x + ANCHO_NODO + ESPACIADO, lY1);
                g2.fillPolygon(new int[]{x + ANCHO_NODO + ESPACIADO, x + ANCHO_NODO + ESPACIADO - 6, x + ANCHO_NODO + ESPACIADO - 6}, new int[]{lY1, lY1 - 4, lY1 + 4}, 3);

                // Flecha de regreso (ant)
                int lY2 = y + 30;
                g2.drawLine(x + ANCHO_NODO + ESPACIADO, lY2, x + ANCHO_NODO, lY2);
                g2.fillPolygon(new int[]{x + ANCHO_NODO, x + ANCHO_NODO + 6, x + ANCHO_NODO + 6}, new int[]{lY2, lY2 - 4, lY2 + 4}, 3);
            }

            x += ANCHO_NODO + ESPACIADO;
            actual = actual.getSgte();
        }
    }
}

// ==========================================
// PUNTO DE ENTRADA AL PROGRAMA
// ==========================================

public class TareaNodos {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {}
            new VentanaPrincipal().setVisible(true);
        });
    }
}