/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package proyectofinalp2_minios_manuelr;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseEvent;
import java.awt.Image;
import javax.swing.ImageIcon;
import java.io.*;
import java.util.ArrayList;
import javax.swing.JColorChooser;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.event.ActionEvent;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;

/**
 *
 * @author manu_
 */
public class PantallaPrincipal extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PantallaPrincipal.class.getName());
    ArrayList<Usuario> usuario;
    Usuario usuarioActual;
    File archivoActual;
    File carpetaRaiz;
    File carpetaActual;
    String rutaImagenFondo = "";
    String fuenteNombre = "Segoe UI";
    int fuenteEstilo = Font.PLAIN;
    int fuenteTamano = 12;
    Color fuenteColor = Color.BLACK;
    Color colorFondoDefecto;
    Color colorBarraDefecto;

    /**
     * Creates new form PantallaPrincipal
     */
    public PantallaPrincipal() {
        initComponents();
        setLocationRelativeTo(null);
        colorFondoDefecto = new Color(8, 112, 193);
        colorBarraDefecto = new Color(9, 91, 172);

        usuario = new ArrayList<Usuario>();
        usuario.add(new Usuario("Manuel", "1234", 0));
        usuarioActual = null;
        setTitle("Mini OS - sin sesion");
        aplicarFuentePantalla();
    }

    //metodos de ayuda o para acciones
    //Simple metodo para revisar Usuarias y retorna el usuario buscado
    private Usuario buscarUsuario(String nombre) {
        for (Usuario u : usuario) {
            if (u.getNombre().equalsIgnoreCase(nombre)) {
                return u;
            }
        }
        return null;
    }

    //Metodo simple para mostrar el Dialog del login
    private void mostrarLogin() {
        txtUsuarioLogin.setText("");
        pwdLogin.setText("");
        dlgLogin.setSize(520, 320);
        dlgLogin.setLocationRelativeTo(this);
        dlgLogin.setVisible(true);
    }

    //Este de aqui revisa si hay una sesion, opara
    private boolean haySesion() {
        if (usuarioActual == null) {
            JOptionPane.showMessageDialog(this, "Inicia sesión primero.");
            return false;
        }
        return true;
    }

    //Esto es para crear el jfile y que sean solo txt.
    private JFileChooser crearSelectorTxt() {
        JFileChooser fc = new JFileChooser();
        fc.setFileFilter(new FileNameExtensionFilter("Archivos de texto (*.txt)", "txt"));
        return fc;
    }

    //Aqui estan las dos acciones de los botones guardar y abrir del editor de texto
    //Usando el Filechooser para hacer esa funciond guardar y abrir archivos del sistema.
    
    //Esta es la accion del boton limpiar.
    private void limpiarEditor() {
        txaContenido.setText("");
        archivoActual = null;
        dlgEditorTexto.setTitle("Editor de texto");
    }

    
    public void guardarArchivo() {
        File destino = archivoActual;
        if (destino == null) {
            JFileChooser fc = crearSelectorTxt();
            if (fc.showSaveDialog(dlgEditorTexto) != JFileChooser.APPROVE_OPTION) {
                return;
            }
            destino = fc.getSelectedFile();
            if (!destino.getName().toLowerCase().endsWith(".txt")) {
                destino = new File(destino.getAbsolutePath() + ".txt");
            }
            if (destino.exists()) {
                int r = JOptionPane.showConfirmDialog(dlgEditorTexto, "El archivo ya existe. ¿Reemplazar?", "Confirmar", JOptionPane.YES_NO_OPTION);
                if (r != JOptionPane.YES_OPTION) {
                    return;
                }
            }
        }
        try (FileWriter fw = new FileWriter(destino)) {
            fw.write(txaContenido.getText());
            archivoActual = destino;
            dlgEditorTexto.setTitle("Editor de texto - " + destino.getName());
            JOptionPane.showMessageDialog(dlgEditorTexto, "Archivo guardado.");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(dlgEditorTexto, "No se pudo guardar el archivo.");
        }
    }

    private void abrirArchivo() {
        JFileChooser fc = crearSelectorTxt();
        if (fc.showOpenDialog(dlgEditorTexto) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        File archivo = fc.getSelectedFile();
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            StringBuilder sb = new StringBuilder();
            String linea;
            while ((linea = br.readLine()) != null) {
                sb.append(linea).append("\n");
            }
            txaContenido.setText(sb.toString());
            archivoActual = archivo;
            dlgEditorTexto.setTitle("Editor de texto - " + archivo.getName());
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(dlgEditorTexto, "No se pudo abrir el archivo.");
        }
    }

    //Otros metodos que dan la accion para aplicar las fuentes con los botones
    private void aplicarFuenteEditor() {
        String nombre = (String) cmbFuenteEditor.getSelectedItem();
        int tamano = Integer.parseInt((String) cmbTamanoEditor.getSelectedItem());
        int estilo = Font.PLAIN;
        if (rbNegritaEditor.isSelected()) {
            estilo = Font.BOLD;
        } else if (rbCursivaEditor.isSelected()) {
            estilo = Font.ITALIC;
        }

        txaContenido.setFont(new Font(nombre, estilo, tamano) {
        });
    }

    private void aplicarFuentePantalla() {
        Font f = new Font(fuenteNombre, fuenteEstilo, fuenteTamano);

        btnEditor.setFont(f);
        btnArchivos.setFont(f);
        btnSistema.setFont(f);
        miCuenta.setFont(f);
        miCrearCuenta.setFont(f);
        miIniciarCuenta.setFont(f);
        miCerrarCuenta.setFont(f);
        miEditor.setFont(f);
        miArchivos.setFont(f);
        miSistema.setFont(f);
        miSalirOS.setFont(f);
        btnEditor.setForeground(fuenteColor);
        btnArchivos.setForeground(fuenteColor);
        btnSistema.setForeground(fuenteColor);
        miCuenta.setForeground(fuenteColor);
        miCrearCuenta.setForeground(fuenteColor);
        miIniciarCuenta.setForeground(fuenteColor);
        miCerrarCuenta.setForeground(fuenteColor);
        miSalirOS.setForeground(fuenteColor);
    }
    
    //Metodos para las acciones y funciones del explorador de archivos
    
    private void abrirExplorador(){
        carpetaRaiz = carpetaUsuario(usuarioActual.getNombre());
        carpetaRaiz.mkdirs();
        carpetaActual = carpetaRaiz;
        refrescarExplorador();
        dlgArchivos.setSize(900, 603);
        dlgArchivos.setLocationRelativeTo(this);
        dlgArchivos.setVisible(true);
    }
    
    private DefaultMutableTreeNode crearNodo(File carpeta){
        DefaultMutableTreeNode nodo = new DefaultMutableTreeNode(carpeta.getName());
        File[] hijos = carpeta.listFiles();
        if(hijos != null){
            for(File h : hijos){
                if(h.isDirectory()){
                    nodo.add(crearNodo(h));
                }else{
                    nodo.add(new DefaultMutableTreeNode(h.getName()));
                }
            }
        }
        return nodo;
    }
    
    private void cargarArbol(){
        trArchivos.setModel(new DefaultTreeModel(crearNodo(carpetaRaiz)));
        for (int i = 0; i < trArchivos.getRowCount(); i++) {
            trArchivos.expandRow(i);
        }
    }
    
    private File archivoDeRuta(TreePath ruta){
        File f = carpetaRaiz.getParentFile();
        for(Object parte : ruta.getPath()){
            f = new File(f, parte.toString());
        }
        return f;
    }
    
    private void cargarTablaArchivos(File carpeta){
        DefaultTableModel modelo = new DefaultTableModel(new String[]{"Nombre", "Tipo", "Tamaño"},0);
        File[] contenido = carpeta.listFiles();
        if(contenido != null){
            for(File f : contenido){
                if(f.isDirectory()){
                    modelo.addRow(new String[]{f.getName(), "Carpeta", "-"});
                }else{
                    modelo.addRow(new String[]{f.getName(), "Archivo", f.length() + " bytes"});
                }
            }
        }
        tblArchivos.setModel(modelo);
        dlgArchivos.setTitle("Archivos - " + carpeta.getName());
    }
    
    private void refrescarExplorador(){
        if(!carpetaActual.exists()){
            carpetaActual = carpetaRaiz;
        }
        trArchivos.setModel(new DefaultTreeModel(crearNodo(carpetaRaiz)));
        for (int i = 0; i < trArchivos.getRowCount(); i++) {
            trArchivos.expandRow(i);
        }
        cargarTablaArchivos(carpetaActual);
    }
    
    //Metodos para las barras de carga
    private void mostrarCarga(String mensaje) {
        lblCargando.setText(mensaje);
        pgbCarga.setValue(0);

        Thread hilo = new Thread(() -> {
            for (int i = 0; i < 100; i += 2) {
                int valor = i;
                SwingUtilities.invokeLater(() -> {
                    pgbCarga.setValue(valor);
                });
                try {
                    Thread.sleep(30);
                } catch (InterruptedException ex) {
                }
            }
            SwingUtilities.invokeLater(() -> {
                dlgCargando.setVisible(false);
            });
        });

        dlgCargando.setSize(400, 150);
        dlgCargando.setLocationRelativeTo(this);
        hilo.start();
        dlgCargando.setVisible(true);
    }

    private void aplicarImagenFondo(String ruta) {
        rutaImagenFondo = "";
        lblFondo.setIcon(null);
        if (ruta.isEmpty()) {
            return;
        }
        ImageIcon original;
        
        if (ruta.startsWith("/")) {
            java.net.URL recurso = getClass().getResource(ruta);
            if(recurso == null){
                JOptionPane.showMessageDialog(this, "No se encontro la imagen: " + ruta);
                return;
            }
            original = new ImageIcon(recurso);
        }else{
            original = new ImageIcon(ruta);
        }
        if(original.getIconWidth() <= 0){
            JOptionPane.showMessageDialog(this, "No se pudo leer la imagen: " + ruta);
            return;
        }
        Image ajustada = original.getImage().getScaledInstance(lblFondo.getWidth(), lblFondo.getHeight(), Image.SCALE_SMOOTH);
        lblFondo.setIcon(new ImageIcon(ajustada));
        rutaImagenFondo = ruta;
    }

    //Metodos para las configuraciones de las cuentas
    private File archivoConfig(String nombre) {
        File carpeta = new File("configuraciones");
        if (!carpeta.exists()) {
            carpeta.mkdir();
        }
        return new File(carpeta, nombre.toLowerCase() + ".bin");
    }

    private void aplicarConfigPorDefecto() {
        lblFondo.setBackground(colorFondoDefecto);
        mbrPrincipal.setBackground(colorBarraDefecto);
        aplicarImagenFondo("/Imagenes/Fondo default.png");
        fuenteNombre = "Segoe UI";
        fuenteEstilo = Font.PLAIN;
        fuenteTamano = 12;
        fuenteColor = Color.BLACK;
        aplicarFuentePantalla();
    }

    private void guardarConfig(File destino) {
        try (DataOutputStream out = new DataOutputStream(new FileOutputStream(destino))) {
            out.writeInt(lblFondo.getBackground().getRGB());
            out.writeInt(mbrPrincipal.getBackground().getRGB());
            out.writeUTF(rutaImagenFondo);
            out.writeUTF(fuenteNombre);
            out.writeInt(fuenteEstilo);
            out.writeInt(fuenteTamano);
            out.writeInt(fuenteColor.getRGB());
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "No se pudo guardar la configuración.");
        }
    }

    private boolean cargarConfig(File origen) {
        try (DataInputStream in = new DataInputStream(new FileInputStream(origen))) {
            int rgbFondo = in.readInt();
            int rgbBarra = in.readInt();
            String ruta = in.readUTF();
            String nombre = in.readUTF();
            int estilo = in.readInt();
            int tamano = in.readInt();
            int rgbFuente = in.readInt();

            lblFondo.setBackground(new Color(rgbFondo));
            mbrPrincipal.setBackground(new Color(rgbBarra));
            aplicarImagenFondo(ruta);
            fuenteNombre = nombre;
            fuenteEstilo = estilo;
            fuenteTamano = tamano;
            fuenteColor = new Color(rgbFuente);
            aplicarFuentePantalla();
            return true;
        } catch (IOException ex) {
            return false;
        }
    }

    private void guardarConfigUsuario() {
        if (usuarioActual != null) {
            guardarConfig(archivoConfig(usuarioActual.getNombre()));
        }
    }

    private void cargarConfigUsuario() {
        aplicarConfigPorDefecto();
        File f = archivoConfig(usuarioActual.getNombre());
        if (f.exists()) {
            cargarConfig(f);
        }
    }

    //Metodos para el tab de sistemas.
    private String textoTipo(int tipo) {
        if (tipo == 0) {
            return "Administrador";
        }
        return "Invitado";
    }

    private File carpetaUsuario(String nombre) {
        return new File("MiniOS_Archivos", nombre.toLowerCase());
    }

    private void renombrarSiExiste(File viejo, File nuevo) {
        if (viejo.exists() && !viejo.equals(nuevo)) {
            viejo.renameTo(nuevo);
        }
    }

    private void cargarTablaInfo() {
        DefaultTableModel modelo = new DefaultTableModel(new String[]{"Dato", "Valor"}, 0);
        modelo.addRow(new Object[]{"Usuario actual", usuarioActual.getNombre()});
        modelo.addRow(new Object[]{"Tipo de usuario", textoTipo(usuarioActual.getTipo())});
        modelo.addRow(new Object[]{"Fecha", new SimpleDateFormat("dd/MM/yyyy").format(new Date())});
        modelo.addRow(new Object[]{"Hora", new SimpleDateFormat("HH:mm:ss").format(new Date())});
        modelo.addRow(new Object[]{"Usuarios registrados", usuario.size()});
        tblInfo.setModel(modelo);

    }

    private void cargarTablaUsuarios() {
        DefaultTableModel modelo = new DefaultTableModel(new String[]{"Usuario", "Tipo"}, 0);
        for (Usuario u : usuario) {
            modelo.addRow(new Object[]{u.getNombre(), textoTipo(u.getTipo())});
        }
        tblUsuarios.setModel(modelo);
    }

    private void abrirSistema() {
        cargarTablaInfo();
        cargarTablaUsuarios();
        boolean esAdmin = usuarioActual.getTipo() == 0;
        btnEditarUsuario.setEnabled(esAdmin);
        btnEliminarUsuario.setEnabled(esAdmin);
        dlgSistema.setSize(900, 600);
        dlgSistema.setLocationRelativeTo(this);
        dlgSistema.setVisible(true);

    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        popPersonalizar = new javax.swing.JPopupMenu();
        colorFondo = new javax.swing.JMenuItem();
        colorBarra = new javax.swing.JMenuItem();
        imagenFondo = new javax.swing.JMenuItem();
        quitarImagen = new javax.swing.JMenuItem();
        fuente = new javax.swing.JMenuItem();
        nuevaConfig = new javax.swing.JMenuItem();
        guardarConfig = new javax.swing.JMenuItem();
        cargarConfig = new javax.swing.JMenuItem();
        dlgLogin = new javax.swing.JDialog();
        jLabel1 = new javax.swing.JLabel();
        txtUsuarioLogin = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        pwdLogin = new javax.swing.JPasswordField();
        btnAceptarLogin = new javax.swing.JButton();
        btnCancelarLogin = new javax.swing.JButton();
        dlgCrearUsuario = new javax.swing.JDialog();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        btnCrear = new javax.swing.JButton();
        btnCancelarCrear = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        cmbTipo = new javax.swing.JComboBox<>();
        txtNuevoUsuario = new javax.swing.JTextField();
        pwdNuevo = new javax.swing.JPasswordField();
        dlgEditorTexto = new javax.swing.JDialog();
        jScrollPane1 = new javax.swing.JScrollPane();
        txaContenido = new javax.swing.JTextArea();
        pnlHerramientas = new javax.swing.JPanel();
        btnGuardarEditor = new javax.swing.JButton();
        btnAbrirEditor = new javax.swing.JButton();
        btnNuevoEditor = new javax.swing.JButton();
        cmbFuenteEditor = new javax.swing.JComboBox<>();
        cmbTamanoEditor = new javax.swing.JComboBox<>();
        rbNormalEditor = new javax.swing.JRadioButton();
        rbCursivaEditor = new javax.swing.JRadioButton();
        rbNegritaEditor = new javax.swing.JRadioButton();
        btnColorLetraEditor = new javax.swing.JButton();
        btnColorFondoEditor = new javax.swing.JButton();
        grpEstiloEditor = new javax.swing.ButtonGroup();
        dlgCargando = new javax.swing.JDialog();
        lblCargando = new javax.swing.JLabel();
        pgbCarga = new javax.swing.JProgressBar();
        dlgFuente = new javax.swing.JDialog();
        cmbFuentePantalla = new javax.swing.JComboBox<>();
        cmbTamanoPantalla = new javax.swing.JComboBox<>();
        rbNormalPantalla = new javax.swing.JRadioButton();
        rbNegritaPantalla = new javax.swing.JRadioButton();
        rbCursivaPantalla = new javax.swing.JRadioButton();
        btnColorFuente = new javax.swing.JButton();
        btnAplicarFuente = new javax.swing.JButton();
        grpEstiloPantalla = new javax.swing.ButtonGroup();
        dlgSistema = new javax.swing.JDialog();
        tabSistema = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblInfo = new javax.swing.JTable();
        btnActualizarInfo = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblUsuarios = new javax.swing.JTable();
        btnEditarUsuario = new javax.swing.JButton();
        btnEliminarUsuario = new javax.swing.JButton();
        dlgArchivos = new javax.swing.JDialog();
        jScrollPane4 = new javax.swing.JScrollPane();
        trArchivos = new javax.swing.JTree();
        jScrollPane5 = new javax.swing.JScrollPane();
        tblArchivos = new javax.swing.JTable();
        btnNuevaCarpeta = new javax.swing.JButton();
        btnEliminarArchivo = new javax.swing.JButton();
        btnActualizarArchivos = new javax.swing.JButton();
        pnlEscritorio = new javax.swing.JPanel();
        btnArchivos = new javax.swing.JButton();
        btnEditor = new javax.swing.JButton();
        btnSistema = new javax.swing.JButton();
        lblFondo = new javax.swing.JLabel();
        mbrPrincipal = new javax.swing.JMenuBar();
        miCuenta = new javax.swing.JMenu();
        miCrearCuenta = new javax.swing.JMenuItem();
        miIniciarCuenta = new javax.swing.JMenuItem();
        miCerrarCuenta = new javax.swing.JMenuItem();
        miSalirOS = new javax.swing.JMenuItem();
        miEditor = new javax.swing.JMenu();
        miArchivos = new javax.swing.JMenu();
        miSistema = new javax.swing.JMenu();

        colorFondo.setText("Color de fondo");
        colorFondo.addActionListener(this::colorFondoActionPerformed);
        popPersonalizar.add(colorFondo);

        colorBarra.setText("Color de barra");
        colorBarra.addActionListener(this::colorBarraActionPerformed);
        popPersonalizar.add(colorBarra);

        imagenFondo.setText("Imagen de fondo");
        imagenFondo.addActionListener(this::imagenFondoActionPerformed);
        popPersonalizar.add(imagenFondo);

        quitarImagen.setText("Quitar imagen");
        quitarImagen.addActionListener(this::quitarImagenActionPerformed);
        popPersonalizar.add(quitarImagen);

        fuente.setText("Fuente Pantalla");
        fuente.addActionListener(this::fuenteActionPerformed);
        popPersonalizar.add(fuente);

        nuevaConfig.setText("Nueva configuración");
        nuevaConfig.addActionListener(this::nuevaConfigActionPerformed);
        popPersonalizar.add(nuevaConfig);

        guardarConfig.setText("Guardar configuración");
        guardarConfig.addActionListener(this::guardarConfigActionPerformed);
        popPersonalizar.add(guardarConfig);

        cargarConfig.setText("Cargar configuración");
        cargarConfig.addActionListener(this::cargarConfigActionPerformed);
        popPersonalizar.add(cargarConfig);

        dlgLogin.setTitle("Login");
        dlgLogin.setModal(true);

        jLabel1.setText("Usuario:");

        jLabel2.setText("Contraseña:");

        btnAceptarLogin.setText("Aceptar");
        btnAceptarLogin.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnAceptarLoginMouseClicked(evt);
            }
        });

        btnCancelarLogin.setText("Cancelar");
        btnCancelarLogin.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnCancelarLoginMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout dlgLoginLayout = new javax.swing.GroupLayout(dlgLogin.getContentPane());
        dlgLogin.getContentPane().setLayout(dlgLoginLayout);
        dlgLoginLayout.setHorizontalGroup(
            dlgLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dlgLoginLayout.createSequentialGroup()
                .addGroup(dlgLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(dlgLoginLayout.createSequentialGroup()
                        .addGap(236, 236, 236)
                        .addGroup(dlgLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel1))
                        .addGap(18, 18, 18)
                        .addGroup(dlgLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtUsuarioLogin)
                            .addComponent(pwdLogin, javax.swing.GroupLayout.DEFAULT_SIZE, 145, Short.MAX_VALUE)))
                    .addGroup(dlgLoginLayout.createSequentialGroup()
                        .addGap(351, 351, 351)
                        .addGroup(dlgLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnCancelarLogin)
                            .addComponent(btnAceptarLogin))))
                .addContainerGap(439, Short.MAX_VALUE))
        );
        dlgLoginLayout.setVerticalGroup(
            dlgLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dlgLoginLayout.createSequentialGroup()
                .addGap(65, 65, 65)
                .addGroup(dlgLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtUsuarioLogin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(dlgLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(pwdLogin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(btnAceptarLogin)
                .addGap(18, 18, 18)
                .addComponent(btnCancelarLogin)
                .addContainerGap(381, Short.MAX_VALUE))
        );

        dlgCrearUsuario.setTitle("Crear Usuario");
        dlgCrearUsuario.setModal(true);

        jLabel3.setText("Nuevo Usuario:");

        jLabel4.setText("Contraseña:");

        btnCrear.setText("Crear");
        btnCrear.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnCrearMouseClicked(evt);
            }
        });

        btnCancelarCrear.setText("Cancelar");
        btnCancelarCrear.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnCancelarCrearMouseClicked(evt);
            }
        });

        jLabel5.setText("Tipo:");

        cmbTipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Administrador", "Invitado" }));

        pwdNuevo.addActionListener(this::pwdNuevoActionPerformed);

        javax.swing.GroupLayout dlgCrearUsuarioLayout = new javax.swing.GroupLayout(dlgCrearUsuario.getContentPane());
        dlgCrearUsuario.getContentPane().setLayout(dlgCrearUsuarioLayout);
        dlgCrearUsuarioLayout.setHorizontalGroup(
            dlgCrearUsuarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dlgCrearUsuarioLayout.createSequentialGroup()
                .addGap(235, 235, 235)
                .addGroup(dlgCrearUsuarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(58, 58, 58)
                .addGroup(dlgCrearUsuarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnCancelarCrear)
                    .addComponent(btnCrear)
                    .addComponent(pwdNuevo)
                    .addComponent(txtNuevoUsuario)
                    .addComponent(cmbTipo, 0, 144, Short.MAX_VALUE))
                .addContainerGap(383, Short.MAX_VALUE))
        );
        dlgCrearUsuarioLayout.setVerticalGroup(
            dlgCrearUsuarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dlgCrearUsuarioLayout.createSequentialGroup()
                .addGap(60, 60, 60)
                .addGroup(dlgCrearUsuarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtNuevoUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(dlgCrearUsuarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(pwdNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(dlgCrearUsuarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(cmbTipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(33, 33, 33)
                .addComponent(btnCrear)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnCancelarCrear)
                .addContainerGap(327, Short.MAX_VALUE))
        );

        dlgEditorTexto.setTitle("Editor de Texto");

        txaContenido.setColumns(20);
        txaContenido.setLineWrap(true);
        txaContenido.setRows(5);
        txaContenido.setWrapStyleWord(true);
        jScrollPane1.setViewportView(txaContenido);

        btnGuardarEditor.setText("Guardar editor");
        btnGuardarEditor.addActionListener(this::btnGuardarEditorActionPerformed);

        btnAbrirEditor.setText("Abrir editor");
        btnAbrirEditor.addActionListener(this::btnAbrirEditorActionPerformed);

        btnNuevoEditor.setText("Nuevo editor");
        btnNuevoEditor.addActionListener(this::btnNuevoEditorActionPerformed);

        cmbFuenteEditor.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Arial", "Courier New", "Times New Roman", "Verdana" }));
        cmbFuenteEditor.addActionListener(this::cmbFuenteEditorActionPerformed);

        cmbTamanoEditor.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "12", "14", "16", "18", "24" }));
        cmbTamanoEditor.addActionListener(this::cmbTamanoEditorActionPerformed);

        grpEstiloEditor.add(rbNormalEditor);
        rbNormalEditor.setSelected(true);
        rbNormalEditor.setText("Normal Editor");
        rbNormalEditor.addActionListener(this::rbNormalEditorActionPerformed);

        grpEstiloEditor.add(rbCursivaEditor);
        rbCursivaEditor.setText("Cursiva editor");
        rbCursivaEditor.addActionListener(this::rbCursivaEditorActionPerformed);

        grpEstiloEditor.add(rbNegritaEditor);
        rbNegritaEditor.setText("Negrita editor");
        rbNegritaEditor.addActionListener(this::rbNegritaEditorActionPerformed);

        btnColorLetraEditor.setText("Color letra");
        btnColorLetraEditor.addActionListener(this::btnColorLetraEditorActionPerformed);

        btnColorFondoEditor.setText("Color fondo");
        btnColorFondoEditor.addActionListener(this::btnColorFondoEditorActionPerformed);

        javax.swing.GroupLayout pnlHerramientasLayout = new javax.swing.GroupLayout(pnlHerramientas);
        pnlHerramientas.setLayout(pnlHerramientasLayout);
        pnlHerramientasLayout.setHorizontalGroup(
            pnlHerramientasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHerramientasLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlHerramientasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnNuevoEditor)
                    .addComponent(btnAbrirEditor)
                    .addComponent(btnGuardarEditor))
                .addGap(34, 34, 34)
                .addGroup(pnlHerramientasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(pnlHerramientasLayout.createSequentialGroup()
                        .addComponent(cmbFuenteEditor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(174, 174, 174))
                    .addGroup(pnlHerramientasLayout.createSequentialGroup()
                        .addGroup(pnlHerramientasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cmbTamanoEditor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(rbNormalEditor, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(pnlHerramientasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnColorLetraEditor)
                            .addGroup(pnlHerramientasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(rbNegritaEditor, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(rbCursivaEditor, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addGap(39, 39, 39)
                .addComponent(btnColorFondoEditor)
                .addContainerGap(288, Short.MAX_VALUE))
        );
        pnlHerramientasLayout.setVerticalGroup(
            pnlHerramientasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHerramientasLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlHerramientasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlHerramientasLayout.createSequentialGroup()
                        .addGroup(pnlHerramientasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnNuevoEditor)
                            .addComponent(cmbFuenteEditor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnlHerramientasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnAbrirEditor)
                            .addComponent(cmbTamanoEditor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(rbCursivaEditor)))
                    .addGroup(pnlHerramientasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(rbNegritaEditor)
                        .addComponent(btnColorFondoEditor)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 7, Short.MAX_VALUE)
                .addGroup(pnlHerramientasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGuardarEditor)
                    .addComponent(rbNormalEditor)
                    .addComponent(btnColorLetraEditor)))
        );

        javax.swing.GroupLayout dlgEditorTextoLayout = new javax.swing.GroupLayout(dlgEditorTexto.getContentPane());
        dlgEditorTexto.getContentPane().setLayout(dlgEditorTextoLayout);
        dlgEditorTextoLayout.setHorizontalGroup(
            dlgEditorTextoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dlgEditorTextoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(dlgEditorTextoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(pnlHerramientas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        dlgEditorTextoLayout.setVerticalGroup(
            dlgEditorTextoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dlgEditorTextoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlHerramientas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 469, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(45, Short.MAX_VALUE))
        );

        dlgCargando.setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        dlgCargando.setTitle("Cargando");
        dlgCargando.setModal(true);

        lblCargando.setText("jLabel6");

        pgbCarga.setStringPainted(true);

        javax.swing.GroupLayout dlgCargandoLayout = new javax.swing.GroupLayout(dlgCargando.getContentPane());
        dlgCargando.getContentPane().setLayout(dlgCargandoLayout);
        dlgCargandoLayout.setHorizontalGroup(
            dlgCargandoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dlgCargandoLayout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(pgbCarga, javax.swing.GroupLayout.PREFERRED_SIZE, 347, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(26, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, dlgCargandoLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblCargando, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(122, 122, 122))
        );
        dlgCargandoLayout.setVerticalGroup(
            dlgCargandoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dlgCargandoLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(lblCargando)
                .addGap(18, 18, 18)
                .addComponent(pgbCarga, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(48, Short.MAX_VALUE))
        );

        dlgFuente.setTitle("Fuente de la pantalla");
        dlgFuente.setModal(true);

        cmbFuentePantalla.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Arial", "Courier New", "Times New Roman", "Verdana" }));

        cmbTamanoPantalla.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "10", "12", "14", "16" }));

        grpEstiloPantalla.add(rbNormalPantalla);
        rbNormalPantalla.setText("Normal");

        grpEstiloPantalla.add(rbNegritaPantalla);
        rbNegritaPantalla.setText("Negrita");

        grpEstiloPantalla.add(rbCursivaPantalla);
        rbCursivaPantalla.setText("Cursiva");

        btnColorFuente.setText("Color fuente");
        btnColorFuente.addActionListener(this::btnColorFuenteActionPerformed);

        btnAplicarFuente.setText("Aplicar fuente");
        btnAplicarFuente.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnAplicarFuenteMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout dlgFuenteLayout = new javax.swing.GroupLayout(dlgFuente.getContentPane());
        dlgFuente.getContentPane().setLayout(dlgFuenteLayout);
        dlgFuenteLayout.setHorizontalGroup(
            dlgFuenteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dlgFuenteLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(dlgFuenteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnAplicarFuente)
                    .addComponent(btnColorFuente)
                    .addComponent(rbCursivaPantalla, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rbNegritaPantalla, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rbNormalPantalla, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(dlgFuenteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(cmbFuentePantalla, 0, 157, Short.MAX_VALUE)
                        .addComponent(cmbTamanoPantalla, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap(224, Short.MAX_VALUE))
        );
        dlgFuenteLayout.setVerticalGroup(
            dlgFuenteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dlgFuenteLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(cmbFuentePantalla, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(cmbTamanoPantalla, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(rbNormalPantalla)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(rbNegritaPantalla)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(rbCursivaPantalla)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnColorFuente)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnAplicarFuente)
                .addContainerGap(23, Short.MAX_VALUE))
        );

        dlgSistema.setTitle("Información del sistema");
        dlgSistema.setModal(true);

        tblInfo.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(tblInfo);

        btnActualizarInfo.setText("Actualizar");
        btnActualizarInfo.addActionListener(this::btnActualizarInfoActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(373, 373, 373)
                .addComponent(btnActualizarInfo)
                .addContainerGap(428, Short.MAX_VALUE))
            .addComponent(jScrollPane2)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 395, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnActualizarInfo)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        tabSistema.addTab("Mi sesión", jPanel1);

        tblUsuarios.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane3.setViewportView(tblUsuarios);

        btnEditarUsuario.setText("Editar usuario");
        btnEditarUsuario.addActionListener(this::btnEditarUsuarioActionPerformed);

        btnEliminarUsuario.setText("Eliminar usuario");
        btnEliminarUsuario.addActionListener(this::btnEliminarUsuarioActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane3)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(209, 209, 209)
                .addComponent(btnEditarUsuario)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 215, Short.MAX_VALUE)
                .addComponent(btnEliminarUsuario)
                .addGap(238, 238, 238))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 353, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEditarUsuario)
                    .addComponent(btnEliminarUsuario))
                .addContainerGap(69, Short.MAX_VALUE))
        );

        tabSistema.addTab("Usuarios", jPanel2);

        javax.swing.GroupLayout dlgSistemaLayout = new javax.swing.GroupLayout(dlgSistema.getContentPane());
        dlgSistema.getContentPane().setLayout(dlgSistemaLayout);
        dlgSistemaLayout.setHorizontalGroup(
            dlgSistemaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dlgSistemaLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tabSistema)
                .addContainerGap())
        );
        dlgSistemaLayout.setVerticalGroup(
            dlgSistemaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, dlgSistemaLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tabSistema, javax.swing.GroupLayout.DEFAULT_SIZE, 508, Short.MAX_VALUE)
                .addContainerGap())
        );

        dlgArchivos.setModal(true);

        trArchivos.addTreeSelectionListener(this::trArchivosValueChanged);
        jScrollPane4.setViewportView(trArchivos);

        tblArchivos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane5.setViewportView(tblArchivos);

        btnNuevaCarpeta.setText("Nueva carpeta");
        btnNuevaCarpeta.addActionListener(this::btnNuevaCarpetaActionPerformed);

        btnEliminarArchivo.setText("Eliminar archivo");
        btnEliminarArchivo.addActionListener(this::btnEliminarArchivoActionPerformed);

        btnActualizarArchivos.setText("Actualizar archivos");
        btnActualizarArchivos.addActionListener(this::btnActualizarArchivosActionPerformed);

        javax.swing.GroupLayout dlgArchivosLayout = new javax.swing.GroupLayout(dlgArchivos.getContentPane());
        dlgArchivos.getContentPane().setLayout(dlgArchivosLayout);
        dlgArchivosLayout.setHorizontalGroup(
            dlgArchivosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dlgArchivosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(dlgArchivosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(dlgArchivosLayout.createSequentialGroup()
                        .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane5, javax.swing.GroupLayout.DEFAULT_SIZE, 666, Short.MAX_VALUE))
                    .addGroup(dlgArchivosLayout.createSequentialGroup()
                        .addComponent(btnNuevaCarpeta)
                        .addGap(18, 18, 18)
                        .addComponent(btnEliminarArchivo)
                        .addGap(18, 18, 18)
                        .addComponent(btnActualizarArchivos)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        dlgArchivosLayout.setVerticalGroup(
            dlgArchivosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dlgArchivosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(dlgArchivosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane5, javax.swing.GroupLayout.DEFAULT_SIZE, 514, Short.MAX_VALUE)
                    .addComponent(jScrollPane4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(dlgArchivosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnNuevaCarpeta)
                    .addComponent(btnEliminarArchivo)
                    .addComponent(btnActualizarArchivos))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnlEscritorio.setBackground(new java.awt.Color(51, 51, 51));
        pnlEscritorio.setPreferredSize(new java.awt.Dimension(900, 600));
        pnlEscritorio.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnArchivos.setBackground(new java.awt.Color(30, 30, 30));
        btnArchivos.setForeground(new java.awt.Color(255, 255, 255));
        btnArchivos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Icono Archivo -clean.png"))); // NOI18N
        btnArchivos.setText("Archivos");
        btnArchivos.setBorderPainted(false);
        btnArchivos.setContentAreaFilled(false);
        btnArchivos.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnArchivos.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnArchivos.addActionListener(this::btnArchivosActionPerformed);
        pnlEscritorio.add(btnArchivos, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 170, 100, 120));

        btnEditor.setBackground(new java.awt.Color(255, 255, 255));
        btnEditor.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Icono editor 3-clean_1.png"))); // NOI18N
        btnEditor.setText("Editor");
        btnEditor.setBorder(null);
        btnEditor.setBorderPainted(false);
        btnEditor.setContentAreaFilled(false);
        btnEditor.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnEditor.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnEditor.addActionListener(this::btnEditorActionPerformed);
        pnlEscritorio.add(btnEditor, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 100, 150));

        btnSistema.setBackground(new java.awt.Color(30, 30, 30));
        btnSistema.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Icono Sistema -clean.png"))); // NOI18N
        btnSistema.setText("Sistema");
        btnSistema.setBorderPainted(false);
        btnSistema.setContentAreaFilled(false);
        btnSistema.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnSistema.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnSistema.addActionListener(this::btnSistemaActionPerformed);
        pnlEscritorio.add(btnSistema, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 310, 100, 120));

        lblFondo.setOpaque(true);
        lblFondo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblFondoMouseClicked(evt);
            }
        });
        pnlEscritorio.add(lblFondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 900, 600));

        mbrPrincipal.setPreferredSize(new java.awt.Dimension(101, 44));

        miCuenta.setForeground(new java.awt.Color(0, 0, 0));
        miCuenta.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/My_cat_logo_mini.png"))); // NOI18N

        miCrearCuenta.setText("Crear cuenta");
        miCrearCuenta.addActionListener(this::miCrearCuentaActionPerformed);
        miCuenta.add(miCrearCuenta);

        miIniciarCuenta.setText("Iniciar cuenta");
        miIniciarCuenta.addActionListener(this::miIniciarCuentaActionPerformed);
        miCuenta.add(miIniciarCuenta);

        miCerrarCuenta.setText("Cerrar cuenta");
        miCerrarCuenta.addActionListener(this::miCerrarCuentaActionPerformed);
        miCuenta.add(miCerrarCuenta);

        miSalirOS.setText("Salir del OS");
        miSalirOS.addActionListener(this::miSalirOSActionPerformed);
        miCuenta.add(miSalirOS);

        mbrPrincipal.add(miCuenta);

        miEditor.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Icono editor 3-min.png"))); // NOI18N
        miEditor.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                miEditorMouseClicked(evt);
            }
        });
        mbrPrincipal.add(miEditor);

        miArchivos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Icono Archivo -min.png"))); // NOI18N
        miArchivos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                miArchivosMouseClicked(evt);
            }
        });
        mbrPrincipal.add(miArchivos);

        miSistema.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Icono Sistema -min.png"))); // NOI18N
        miSistema.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                miSistemaMouseClicked(evt);
            }
        });
        mbrPrincipal.add(miSistema);

        setJMenuBar(mbrPrincipal);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlEscritorio, javax.swing.GroupLayout.PREFERRED_SIZE, 902, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlEscritorio, javax.swing.GroupLayout.PREFERRED_SIZE, 602, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
//Esto permite que se pueda cambiar el color del fondo
    private void colorFondoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_colorFondoActionPerformed
        if (!haySesion()) {
            return;
        }
        Color elegido = JColorChooser.showDialog(this, "Seleccione un color", lblFondo.getBackground());
        if (elegido != null) {
            lblFondo.setBackground(elegido);
            aplicarImagenFondo("");
            guardarConfigUsuario();
        }
    }//GEN-LAST:event_colorFondoActionPerformed

    private void miCrearCuentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_miCrearCuentaActionPerformed

        if (usuarioActual == null || usuarioActual.getTipo() != 0) {
            JOptionPane.showMessageDialog(this, "Solo un administrador puede crear usuarios.");
            return;
        }
        txtNuevoUsuario.setText("");
        pwdNuevo.setText("");
        cmbTipo.setSelectedIndex(0);
        dlgCrearUsuario.setSize(580, 360);
        dlgCrearUsuario.setLocationRelativeTo(this);
        dlgCrearUsuario.setVisible(true);
    }//GEN-LAST:event_miCrearCuentaActionPerformed

    private void miIniciarCuentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_miIniciarCuentaActionPerformed
        if (usuarioActual != null) {
            JOptionPane.showMessageDialog(this, "Ya hay una sesión iniciada.");
            return;
        }
        mostrarLogin();
    }//GEN-LAST:event_miIniciarCuentaActionPerformed

    private void miCerrarCuentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_miCerrarCuentaActionPerformed
        if (usuarioActual == null) {
            JOptionPane.showMessageDialog(this, "No hay ninguna sesión iniciada.");
            return;
        }
        mostrarCarga("Cerrando sesión...");
        usuarioActual = null;
        aplicarConfigPorDefecto();
        dlgEditorTexto.setVisible(false);
        limpiarEditor();
        setTitle("Mini OS - sin sesión");
        mostrarLogin();
    }//GEN-LAST:event_miCerrarCuentaActionPerformed
// Este permite personalizar el color de la barra del menu
    private void colorBarraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_colorBarraActionPerformed
        if (!haySesion()) {
            return;
        }
        Color elegido = JColorChooser.showDialog(this, "Seleccione un color", mbrPrincipal.getBackground());
        if (elegido != null) {
            mbrPrincipal.setBackground(elegido);
            guardarConfigUsuario();
        }
    }//GEN-LAST:event_colorBarraActionPerformed

    private void pwdNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pwdNuevoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_pwdNuevoActionPerformed

    private void btnAceptarLoginMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnAceptarLoginMouseClicked
        String nombre = txtUsuarioLogin.getText().trim();
        String contrasena = new String(pwdLogin.getPassword());

        Usuario u = buscarUsuario(nombre);
        if (u != null && u.getContrasena().equals(contrasena)) {
            dlgLogin.setVisible(false);
            mostrarCarga("Iniciando sesión...");
            usuarioActual = u;
            cargarConfigUsuario();
            setTitle("Mini OS - " + u.getNombre());
            JOptionPane.showMessageDialog(this, "¡Bienvenido, " + u.getNombre() + "!");
        } else {
            JOptionPane.showMessageDialog(dlgLogin, "Usuario o contraseña incorrectos.");
        }
    }//GEN-LAST:event_btnAceptarLoginMouseClicked

    private void btnCancelarLoginMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnCancelarLoginMouseClicked
        dlgLogin.setVisible(false);
    }//GEN-LAST:event_btnCancelarLoginMouseClicked

    private void btnCrearMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnCrearMouseClicked
        String nombre = txtNuevoUsuario.getText().trim();
        String contrasena = new String(pwdNuevo.getPassword());

        if (nombre.isEmpty() || contrasena.isEmpty()) {
            JOptionPane.showMessageDialog(dlgCrearUsuario, "Llena el usuario y la contraseña.");
            return;
        }
        if (buscarUsuario(nombre) != null) {
            JOptionPane.showMessageDialog(dlgCrearUsuario, "Ese usuario ya existe.");
            return;
        }
        usuario.add(new Usuario(nombre, contrasena, cmbTipo.getSelectedIndex()));
        dlgCrearUsuario.setVisible(false);
        JOptionPane.showMessageDialog(this, "Usuario creado exitosamente.");
    }//GEN-LAST:event_btnCrearMouseClicked

    private void btnCancelarCrearMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnCancelarCrearMouseClicked
        dlgCrearUsuario.setVisible(false);
    }//GEN-LAST:event_btnCancelarCrearMouseClicked

    private void btnNuevoEditorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoEditorActionPerformed
        limpiarEditor();
    }//GEN-LAST:event_btnNuevoEditorActionPerformed

    private void btnAbrirEditorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAbrirEditorActionPerformed
        abrirArchivo();
    }//GEN-LAST:event_btnAbrirEditorActionPerformed

    private void btnGuardarEditorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarEditorActionPerformed
        guardarArchivo();
    }//GEN-LAST:event_btnGuardarEditorActionPerformed

    private void cmbFuenteEditorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbFuenteEditorActionPerformed
        aplicarFuenteEditor();
    }//GEN-LAST:event_cmbFuenteEditorActionPerformed

    private void cmbTamanoEditorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbTamanoEditorActionPerformed
        aplicarFuenteEditor();
    }//GEN-LAST:event_cmbTamanoEditorActionPerformed

    private void rbNormalEditorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbNormalEditorActionPerformed
        aplicarFuenteEditor();
    }//GEN-LAST:event_rbNormalEditorActionPerformed

    private void rbNegritaEditorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbNegritaEditorActionPerformed
        aplicarFuenteEditor();
    }//GEN-LAST:event_rbNegritaEditorActionPerformed

    private void rbCursivaEditorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbCursivaEditorActionPerformed
        aplicarFuenteEditor();
    }//GEN-LAST:event_rbCursivaEditorActionPerformed

    private void btnColorLetraEditorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnColorLetraEditorActionPerformed
        Color elegido = JColorChooser.showDialog(dlgEditorTexto, "Seleccione un color", txaContenido.getForeground());
        if (elegido != null) {
            txaContenido.setForeground(elegido);
        }
    }//GEN-LAST:event_btnColorLetraEditorActionPerformed

    private void btnColorFondoEditorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnColorFondoEditorActionPerformed
        Color elegido = JColorChooser.showDialog(dlgEditorTexto, "Seleccione un color", txaContenido.getBackground());
        if (elegido != null) {
            txaContenido.setBackground(elegido);
        }
    }//GEN-LAST:event_btnColorFondoEditorActionPerformed

    private void imagenFondoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_imagenFondoActionPerformed
        if (!haySesion()) {
            return;
        }
        JFileChooser fc = new JFileChooser();
        fc.setFileFilter(new FileNameExtensionFilter("Imagenes (jpg, png)", "jpg", "jpeg", "png"));
        if (fc.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        aplicarImagenFondo(fc.getSelectedFile().getAbsolutePath());
        if (rutaImagenFondo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No se pudo cargar la imagen.");
        }
        guardarConfigUsuario();
    }//GEN-LAST:event_imagenFondoActionPerformed

    private void quitarImagenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_quitarImagenActionPerformed
        if (!haySesion()) {
            return;
        }
        aplicarImagenFondo("");
        guardarConfigUsuario();
    }//GEN-LAST:event_quitarImagenActionPerformed

    private void fuenteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fuenteActionPerformed
        if (!haySesion()) {
            return;
        }
        cmbFuentePantalla.setSelectedItem(fuenteNombre);
        cmbTamanoPantalla.setSelectedItem("" + fuenteTamano);
        if (fuenteEstilo == Font.BOLD) {
            rbNegritaPantalla.setSelected(true);
        } else if (fuenteEstilo == Font.ITALIC) {
            rbCursivaPantalla.setSelected(true);
        }

        dlgFuente.setSize(420, 320);
        dlgFuente.setLocationRelativeTo(this);
        dlgFuente.setVisible(true);
    }//GEN-LAST:event_fuenteActionPerformed

    private void btnColorFuenteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnColorFuenteActionPerformed
        Color elegido = JColorChooser.showDialog(dlgFuente, "Seleccione un color", fuenteColor);
        if (elegido != null) {
            fuenteColor = elegido;
            aplicarFuentePantalla();
            guardarConfigUsuario();
        }
    }//GEN-LAST:event_btnColorFuenteActionPerformed

    private void btnAplicarFuenteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnAplicarFuenteMouseClicked
        fuenteNombre = (String) cmbFuentePantalla.getSelectedItem();
        fuenteTamano = Integer.parseInt((String) cmbTamanoPantalla.getSelectedItem());
        if (rbNegritaPantalla.isSelected()) {
            fuenteEstilo = Font.BOLD;
        } else if (rbCursivaPantalla.isSelected()) {
            fuenteEstilo = Font.ITALIC;
        } else {
            fuenteEstilo = Font.PLAIN;
        }
        aplicarFuentePantalla();
        guardarConfigUsuario();
        dlgFuente.setVisible(false);
    }//GEN-LAST:event_btnAplicarFuenteMouseClicked

    private void nuevaConfigActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nuevaConfigActionPerformed
        if (!haySesion()) {
            return;
        }
        aplicarConfigPorDefecto();
        guardarConfigUsuario();
    }//GEN-LAST:event_nuevaConfigActionPerformed

    private void guardarConfigActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_guardarConfigActionPerformed
        if (!haySesion()) {
            return;
        }
        JFileChooser fc = new JFileChooser();
        fc.setFileFilter(new FileNameExtensionFilter("Configuración (*.bin)", "bin"));
        if (fc.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        File destino = fc.getSelectedFile();
        if (!destino.getName().toLowerCase().endsWith(".bin")) {
            destino = new File(destino.getAbsolutePath() + ".bin");
        }
        guardarConfig(destino);
    }//GEN-LAST:event_guardarConfigActionPerformed

    private void cargarConfigActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cargarConfigActionPerformed
        if (!haySesion()) {
            return;
        }
        JFileChooser fc = new JFileChooser();
        fc.setFileFilter(new FileNameExtensionFilter("Configuración (*.bin)", "bin"));
        if (fc.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        if (cargarConfig(fc.getSelectedFile())) {
            guardarConfigUsuario();
        } else {
            JOptionPane.showMessageDialog(this, "El archivo no es una configuración válida.");
        }
    }//GEN-LAST:event_cargarConfigActionPerformed

    private void btnActualizarInfoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarInfoActionPerformed
        cargarTablaInfo();
        cargarTablaUsuarios();
    }//GEN-LAST:event_btnActualizarInfoActionPerformed

    private void btnEditarUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarUsuarioActionPerformed
        if (usuarioActual.getTipo() != 0) {
            return;
        }
        
        int fila = tblUsuarios.getSelectedRow();
        if(fila < 0){
            JOptionPane.showMessageDialog(dlgSistema, "Selecciona un usuario de la tabla.");
            return;
        }
        Usuario u = usuario.get(fila);
        String nuevoNombre = JOptionPane.showInputDialog(dlgSistema, "Nuevo nombre de usuario:", u.getNombre());
        if(nuevoNombre == null){
            return;
        }
        String nuevaContrasena = JOptionPane.showInputDialog(dlgSistema, "Nueva contraseña:", u.getContrasena());
        if(nuevaContrasena == null){
            return;
        }
        nuevoNombre = nuevoNombre.trim();
        if(nuevoNombre.isEmpty() || nuevaContrasena.isEmpty()){
            JOptionPane.showMessageDialog(dlgSistema, "El usuario y la contraseña no pueden quedar vacíos.");
            return;
        }
        Usuario otro = buscarUsuario(nuevoNombre);
        if(otro != null && otro != u){
            JOptionPane.showMessageDialog(dlgSistema, "Ese nombre de usuario ya existe.");
            return;
        }
        String nombreViejo = u.getNombre();
        u.setNombre(nuevoNombre);
        u.setContrasena(nuevaContrasena);
        renombrarSiExiste(archivoConfig(nombreViejo), archivoConfig(nuevoNombre));
        renombrarSiExiste(carpetaUsuario(nombreViejo), carpetaUsuario(nuevoNombre));
        setTitle("Mini OS - " + usuarioActual.getNombre());
        cargarTablaInfo();
        cargarTablaUsuarios();
    }//GEN-LAST:event_btnEditarUsuarioActionPerformed

    private void btnEliminarUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarUsuarioActionPerformed
        if(usuarioActual.getTipo() != 0){
            return;
        }
        int fila = tblUsuarios.getSelectedRow();
        if(fila < 0){
            JOptionPane.showMessageDialog(dlgSistema, "Selecciona un usuario de la tabla.");
            return;
        }
        Usuario u = usuario.get(fila);
        if(u == usuarioActual){
            JOptionPane.showMessageDialog(dlgSistema, "No puedes eliminar tu propia cuenta.");
            return;
        }
        int r = JOptionPane.showConfirmDialog(dlgSistema, "¿Eliminar a " + u.getNombre() + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if(r != JOptionPane.YES_OPTION){
            return;
        }
        archivoConfig(u.getNombre()).delete();
        usuario.remove(u);
        cargarTablaUsuarios();
    }//GEN-LAST:event_btnEliminarUsuarioActionPerformed

    private void trArchivosValueChanged(javax.swing.event.TreeSelectionEvent evt) {//GEN-FIRST:event_trArchivosValueChanged
        TreePath ruta = trArchivos.getSelectionPath();
        if(ruta == null){
            return;
        }
        File elegido = archivoDeRuta(ruta);
        if(elegido.isDirectory()){
            carpetaActual = elegido;
        }else{
            carpetaActual = elegido.getParentFile();
        }
        cargarTablaArchivos(carpetaActual);
    }//GEN-LAST:event_trArchivosValueChanged

    private void btnNuevaCarpetaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevaCarpetaActionPerformed
        String nombre = JOptionPane.showInputDialog(dlgArchivos, "Nombre de la nueva carpeta:");
        if(nombre == null){
            return;
        }
        nombre = nombre.trim();
        if(nombre.isEmpty()){
            JOptionPane.showMessageDialog(dlgArchivos, "Escribe un nombre.");
            return;
        }
        File nueva = new File(carpetaActual, nombre);
        if(nueva.exists()){
            JOptionPane.showMessageDialog(dlgArchivos, "Ya existe un elemento con ese nombre.");
            return;
        }
        if(nueva.mkdir()){
            refrescarExplorador();
        }else{
            JOptionPane.showMessageDialog(dlgArchivos, "No se pudo crear la carpeta. Revisa el nombre.");
        }
    }//GEN-LAST:event_btnNuevaCarpetaActionPerformed

    private void btnEliminarArchivoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarArchivoActionPerformed
        int fila = tblArchivos.getSelectedRow();
        if(fila < 0){
            JOptionPane.showMessageDialog(dlgArchivos, "Selecciona un elemento de la tabla.");
            return;
        }
        String nombre = (String) tblArchivos.getValueAt(fila, 0);
        File objetivo = new File(carpetaActual, nombre);
        int r = JOptionPane.showConfirmDialog(dlgArchivos , "¿Eliminar " + nombre + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if(r != JOptionPane.YES_OPTION){
            return;
        }
        if(objetivo.delete()){
            refrescarExplorador();
            JOptionPane.showMessageDialog(dlgArchivos, "Elemento eliminado.");
        }else{
            JOptionPane.showMessageDialog(dlgArchivos, "No se puede eliminar. Las carptetas deben estar vacías.");
        }
    }//GEN-LAST:event_btnEliminarArchivoActionPerformed

    private void btnActualizarArchivosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarArchivosActionPerformed
        refrescarExplorador();
    }//GEN-LAST:event_btnActualizarArchivosActionPerformed

//Abre un popup para personalizar la barra y el fondo.
    private void lblFondoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblFondoMouseClicked
        if (evt.getButton() == MouseEvent.BUTTON1) {
            System.out.println("IZQ");
        } else if (evt.getButton() == MouseEvent.BUTTON2) {
            System.out.println("SCROLL");
        } else if (evt.getButton() == MouseEvent.BUTTON3) {
            System.out.println("DERECHO");
            int x = evt.getX();
            int y = evt.getY();
            popPersonalizar.show(lblFondo, x, y);
        }
    }//GEN-LAST:event_lblFondoMouseClicked

    private void btnSistemaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSistemaActionPerformed
        if (!haySesion()) {
            return;
        }
        abrirSistema();
    }//GEN-LAST:event_btnSistemaActionPerformed

    private void btnEditorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditorActionPerformed
        if (!haySesion()) {
            return;
        }
        dlgEditorTexto.setSize(700, 500);
        dlgEditorTexto.setLocationRelativeTo(this);
        dlgEditorTexto.setVisible(true);
    }//GEN-LAST:event_btnEditorActionPerformed

    private void btnArchivosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnArchivosActionPerformed
        if (!haySesion()) {
            return;
        }
        abrirExplorador();

    }//GEN-LAST:event_btnArchivosActionPerformed

    private void miArchivosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_miArchivosMouseClicked
        if (!haySesion()) {
            return;
        }
        abrirExplorador();
    }//GEN-LAST:event_miArchivosMouseClicked

    private void miSistemaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_miSistemaMouseClicked
        if (!haySesion()) {
            return;
        }
        abrirSistema();
    }//GEN-LAST:event_miSistemaMouseClicked

    private void miSalirOSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_miSalirOSActionPerformed
        System.exit(0);
    }//GEN-LAST:event_miSalirOSActionPerformed

    private void miEditorMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_miEditorMouseClicked
        if (!haySesion()) {
            return;
        }
        dlgEditorTexto.setSize(700, 500);
        dlgEditorTexto.setLocationRelativeTo(this);
        dlgEditorTexto.setVisible(true);
    }//GEN-LAST:event_miEditorMouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
//        try {
//            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
//                if ("Nimbus".equals(info.getName())) {
//                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
//                    break;
//                }
//            }
//        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
//            logger.log(java.util.logging.Level.SEVERE, null, ex);
//        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            PantallaPrincipal pantalla = new PantallaPrincipal();
            pantalla.setVisible(true);
            pantalla.mostrarLogin();
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAbrirEditor;
    private javax.swing.JButton btnAceptarLogin;
    private javax.swing.JButton btnActualizarArchivos;
    private javax.swing.JButton btnActualizarInfo;
    private javax.swing.JButton btnAplicarFuente;
    private javax.swing.JButton btnArchivos;
    private javax.swing.JButton btnCancelarCrear;
    private javax.swing.JButton btnCancelarLogin;
    private javax.swing.JButton btnColorFondoEditor;
    private javax.swing.JButton btnColorFuente;
    private javax.swing.JButton btnColorLetraEditor;
    private javax.swing.JButton btnCrear;
    private javax.swing.JButton btnEditarUsuario;
    private javax.swing.JButton btnEditor;
    private javax.swing.JButton btnEliminarArchivo;
    private javax.swing.JButton btnEliminarUsuario;
    private javax.swing.JButton btnGuardarEditor;
    private javax.swing.JButton btnNuevaCarpeta;
    private javax.swing.JButton btnNuevoEditor;
    private javax.swing.JButton btnSistema;
    private javax.swing.JMenuItem cargarConfig;
    private javax.swing.JComboBox<String> cmbFuenteEditor;
    private javax.swing.JComboBox<String> cmbFuentePantalla;
    private javax.swing.JComboBox<String> cmbTamanoEditor;
    private javax.swing.JComboBox<String> cmbTamanoPantalla;
    private javax.swing.JComboBox<String> cmbTipo;
    private javax.swing.JMenuItem colorBarra;
    private javax.swing.JMenuItem colorFondo;
    private javax.swing.JDialog dlgArchivos;
    private javax.swing.JDialog dlgCargando;
    private javax.swing.JDialog dlgCrearUsuario;
    private javax.swing.JDialog dlgEditorTexto;
    private javax.swing.JDialog dlgFuente;
    private javax.swing.JDialog dlgLogin;
    private javax.swing.JDialog dlgSistema;
    private javax.swing.JMenuItem fuente;
    private javax.swing.ButtonGroup grpEstiloEditor;
    private javax.swing.ButtonGroup grpEstiloPantalla;
    private javax.swing.JMenuItem guardarConfig;
    private javax.swing.JMenuItem imagenFondo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JLabel lblCargando;
    private javax.swing.JLabel lblFondo;
    private javax.swing.JMenuBar mbrPrincipal;
    private javax.swing.JMenu miArchivos;
    private javax.swing.JMenuItem miCerrarCuenta;
    private javax.swing.JMenuItem miCrearCuenta;
    private javax.swing.JMenu miCuenta;
    private javax.swing.JMenu miEditor;
    private javax.swing.JMenuItem miIniciarCuenta;
    private javax.swing.JMenuItem miSalirOS;
    private javax.swing.JMenu miSistema;
    private javax.swing.JMenuItem nuevaConfig;
    private javax.swing.JProgressBar pgbCarga;
    private javax.swing.JPanel pnlEscritorio;
    private javax.swing.JPanel pnlHerramientas;
    private javax.swing.JPopupMenu popPersonalizar;
    private javax.swing.JPasswordField pwdLogin;
    private javax.swing.JPasswordField pwdNuevo;
    private javax.swing.JMenuItem quitarImagen;
    private javax.swing.JRadioButton rbCursivaEditor;
    private javax.swing.JRadioButton rbCursivaPantalla;
    private javax.swing.JRadioButton rbNegritaEditor;
    private javax.swing.JRadioButton rbNegritaPantalla;
    private javax.swing.JRadioButton rbNormalEditor;
    private javax.swing.JRadioButton rbNormalPantalla;
    private javax.swing.JTabbedPane tabSistema;
    private javax.swing.JTable tblArchivos;
    private javax.swing.JTable tblInfo;
    private javax.swing.JTable tblUsuarios;
    private javax.swing.JTree trArchivos;
    private javax.swing.JTextArea txaContenido;
    private javax.swing.JTextField txtNuevoUsuario;
    private javax.swing.JTextField txtUsuarioLogin;
    // End of variables declaration//GEN-END:variables
}
