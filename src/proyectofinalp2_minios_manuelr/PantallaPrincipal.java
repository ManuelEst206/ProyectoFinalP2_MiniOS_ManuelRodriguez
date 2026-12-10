/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package proyectofinalp2_minios_manuelr;

import java.awt.Color;
import java.awt.event.MouseEvent;
import java.io.*;
import java.util.ArrayList;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;

/**
 *
 * @author manu_
 */
public class PantallaPrincipal extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PantallaPrincipal.class.getName());
    ArrayList<Usuario> usuario;
    Usuario usuarioActual;
    File archivoActual;
    /**
     * Creates new form PantallaPrincipal
     */
    public PantallaPrincipal() {
        initComponents();
        setLocationRelativeTo(null);
        
        usuario = new ArrayList<Usuario>();
        usuario.add(new Usuario("Manuel", "1234", 0));
        usuarioActual = null;
        setTitle("Mini OS - sin sesion");
    }
    
    //metodos de ayuda o para acciones
    
    //Simple metodo para revisar Usuarias y retorna el usuario buscado
    private Usuario buscarUsuario(String nombre){
        for(Usuario u : usuario){
            if(u.getNombre().equalsIgnoreCase(nombre)){
                return u;
            }
        }
        return null;
    }
    
    //Metodo simple para mostrar el Dialog del login
    private void mostrarLogin(){
        txtUsuarioLogin.setText("");
        pwdLogin.setText("");
        dlgLogin.setSize(520, 320);
        dlgLogin.setLocationRelativeTo(this);
        dlgLogin.setVisible(true);
    }
    
    //Este de aqui revisa si hay una sesion, opara
    private boolean haySesion(){
        if(usuarioActual == null){
            JOptionPane.showMessageDialog(this, "Inicia sesión primero.");
            return false;
        }
        return true;
    }
    
    //Esto es para crear el jfile y que sean solo txt.
    private JFileChooser crearSelectorTxt(){
        JFileChooser fc = new JFileChooser();
        fc.setFileFilter(new FileNameExtensionFilter("Archivos de texto (*.txt)", "txt"));
        return fc;
    }
    
    //Esta es la accion del boton limpiar.
    private void limpiarEditor(){
        txaContenido.setText("");
        archivoActual = null;
        dlgEditorTexto.setTitle("Editor de texto");
    }
    
    
    //Aqui estan las dos acciones de los botones guardar y abrir del editor de texto
    //Usando el Filechooser para hacer esa funciond guardar y abrir archivos del sistema.
    public void guardarArchivo(){
        File destino = archivoActual;
        if(destino == null){
            JFileChooser fc = crearSelectorTxt();
            if(fc.showSaveDialog(dlgEditorTexto) != JFileChooser.APPROVE_OPTION){
                return;
            }
            destino = fc.getSelectedFile();
            if(!destino.getName().toLowerCase().endsWith(".txt")){
                destino = new File(destino.getAbsolutePath() + ".txt");
            }
            if(destino.exists()){
                int r = JOptionPane.showConfirmDialog(dlgEditorTexto, "El archivo ya existe. ¿Reemplazar?", "Confirmar", JOptionPane.YES_NO_OPTION);
                if( r != JOptionPane.YES_OPTION){
                    return;
                }
            }
        }
        try(FileWriter fw = new FileWriter(destino)){
            fw.write(txaContenido.getText());
            archivoActual = destino;
            dlgEditorTexto.setTitle("Editor de texto - " + destino.getName());
            JOptionPane.showMessageDialog(dlgEditorTexto, "Archivo guardado.");
        }catch(IOException ex){
            JOptionPane.showMessageDialog(dlgEditorTexto, "No se pudo guardar el archivo.");
        }
    }
    
    private void abrirArchivo(){
        JFileChooser fc =  crearSelectorTxt();
        if(fc.showOpenDialog(dlgEditorTexto) != JFileChooser.APPROVE_OPTION){
            return;
        }
        File archivo = fc.getSelectedFile();
        try(BufferedReader br = new BufferedReader(new FileReader(archivo))){
            StringBuilder sb = new StringBuilder();
            String linea;
            while((linea = br.readLine()) != null){
                sb.append(linea).append("\n");
            }
            txaContenido.setText(sb.toString());
            archivoActual = archivo;
            dlgEditorTexto.setTitle("Editor de texto - " + archivo.getName());
        }catch(IOException ex){
            JOptionPane.showMessageDialog(dlgEditorTexto, "No se pudo abrir el archivo.");
        }
    }
    
    //Otra metodo que da la accion para aplicar las fuentes con los botones
    private void aplicarFuenteEditor(){
        String nombre = (String) cmbFuenteEditor.getSelectedItem();
        int tamano = Integer.parseInt((String) cmbTamanoEditor.getSelectedItem());
        int estilo = java.awt.Font.PLAIN;
        if(rbNegritaEditor.isSelected()){
            estilo = java.awt.Font.BOLD;
        }
        
        txaContenido.setFont(new java.awt.Font(nombre, estilo, tamano) {
        });
    }
    
    //Aun en proceso para las barras de Ligin y logout
    private void mostrarCarga(String mensaje){
        lblCargando.setText(mensaje);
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
        fuente = new javax.swing.JMenuItem();
        imagenFondo = new javax.swing.JMenuItem();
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
        pnlEscritorio = new javax.swing.JPanel();
        btnArchivos = new javax.swing.JButton();
        btnEditor = new javax.swing.JButton();
        lblFondo = new javax.swing.JLabel();
        mbrPrincipal = new javax.swing.JMenuBar();
        miCuenta = new javax.swing.JMenu();
        miCrearCuenta = new javax.swing.JMenuItem();
        miIniciarCuenta = new javax.swing.JMenuItem();
        miCerrarCuenta = new javax.swing.JMenuItem();

        colorFondo.setText("Color de fondo");
        colorFondo.addActionListener(this::colorFondoActionPerformed);
        popPersonalizar.add(colorFondo);

        colorBarra.setText("Color de barra");
        colorBarra.addActionListener(this::colorBarraActionPerformed);
        popPersonalizar.add(colorBarra);

        fuente.setText("Fuente");
        fuente.addActionListener(this::fuenteActionPerformed);
        popPersonalizar.add(fuente);

        imagenFondo.setText("jMenuItem4");
        popPersonalizar.add(imagenFondo);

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
        dlgEditorTexto.setModal(true);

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

        btnColorFondoEditor.setText("Color fondo");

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
                .addGroup(dlgCargandoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(dlgCargandoLayout.createSequentialGroup()
                        .addGap(418, 418, 418)
                        .addComponent(lblCargando, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(dlgCargandoLayout.createSequentialGroup()
                        .addGap(139, 139, 139)
                        .addComponent(pgbCarga, javax.swing.GroupLayout.PREFERRED_SIZE, 589, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(122, Short.MAX_VALUE))
        );
        dlgCargandoLayout.setVerticalGroup(
            dlgCargandoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dlgCargandoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblCargando)
                .addGap(86, 86, 86)
                .addComponent(pgbCarga, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(62, Short.MAX_VALUE))
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnlEscritorio.setBackground(new java.awt.Color(51, 51, 51));
        pnlEscritorio.setPreferredSize(new java.awt.Dimension(900, 600));
        pnlEscritorio.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnArchivos.setBackground(new java.awt.Color(30, 30, 30));
        btnArchivos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/ArchivoIcon.png"))); // NOI18N
        btnArchivos.setText("Archivos");
        btnArchivos.addActionListener(this::btnArchivosActionPerformed);
        pnlEscritorio.add(btnArchivos, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 130, 70, 70));

        btnEditor.setBackground(new java.awt.Color(255, 255, 255));
        btnEditor.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/papelIcon.png"))); // NOI18N
        btnEditor.setText("Editor");
        btnEditor.addActionListener(this::btnEditorActionPerformed);
        pnlEscritorio.add(btnEditor, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 40, 70, 70));

        lblFondo.setOpaque(true);
        lblFondo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblFondoMouseClicked(evt);
            }
        });
        pnlEscritorio.add(lblFondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 890, 590));

        miCuenta.setText("Cuenta");

        miCrearCuenta.setText("Crear cuenta");
        miCrearCuenta.addActionListener(this::miCrearCuentaActionPerformed);
        miCuenta.add(miCrearCuenta);

        miIniciarCuenta.setText("Iniciar cuenta");
        miIniciarCuenta.addActionListener(this::miIniciarCuentaActionPerformed);
        miCuenta.add(miIniciarCuenta);

        miCerrarCuenta.setText("Cerrar cuenta");
        miCerrarCuenta.addActionListener(this::miCerrarCuentaActionPerformed);
        miCuenta.add(miCerrarCuenta);

        mbrPrincipal.add(miCuenta);

        setJMenuBar(mbrPrincipal);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlEscritorio, javax.swing.GroupLayout.DEFAULT_SIZE, 890, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlEscritorio, javax.swing.GroupLayout.DEFAULT_SIZE, 590, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnArchivosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnArchivosActionPerformed
        if(!haySesion()){
            return;
        }
    }//GEN-LAST:event_btnArchivosActionPerformed
//Esto permite que se pueda cambiar el color del fondo
    private void colorFondoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_colorFondoActionPerformed
        if(!haySesion()){
            return;
        }
        java.awt.Color elegido = javax.swing.JColorChooser.showDialog(this, "Seleccione un color", lblFondo.getBackground());
        if(elegido != null){
            lblFondo.setBackground(elegido);
        }
    }//GEN-LAST:event_colorFondoActionPerformed

    private void miCrearCuentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_miCrearCuentaActionPerformed

        if(usuarioActual == null || usuarioActual.getTipo() != 0){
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
        if(usuarioActual != null){
            JOptionPane.showMessageDialog(this, "Ya hay una sesión iniciada.");
            return;
        }
        txtUsuarioLogin.setText("");
        pwdLogin.setText("");
        dlgLogin.setSize(520, 320);
        dlgLogin.setLocationRelativeTo(this);
        dlgLogin.setVisible(true);
    }//GEN-LAST:event_miIniciarCuentaActionPerformed

    private void miCerrarCuentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_miCerrarCuentaActionPerformed
        if(usuarioActual == null){
            JOptionPane.showMessageDialog(this, "No hay ninguna sesión iniciada.");
            return;
        }
        usuarioActual = null;
        dlgEditorTexto.setVisible(false);
        limpiarEditor();
        setTitle("Mini OS - sin sesión");
        txtUsuarioLogin.setText("");
        pwdLogin.setText("");
        dlgLogin.setSize(520, 320);
        dlgLogin.setLocationRelativeTo(this);
        dlgLogin.setVisible(true);
    }//GEN-LAST:event_miCerrarCuentaActionPerformed
// Este permite personalizar el color de la barra del menu
    private void colorBarraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_colorBarraActionPerformed
        if(!haySesion()){
            return;
        }
        java.awt.Color elegido = javax.swing.JColorChooser.showDialog(this, "Seleccione un color", mbrPrincipal.getBackground());
        if(elegido != null){
            mbrPrincipal.setBackground(elegido);
        }
    }//GEN-LAST:event_colorBarraActionPerformed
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

    private void pwdNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pwdNuevoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_pwdNuevoActionPerformed

    private void btnAceptarLoginMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnAceptarLoginMouseClicked
        String nombre = txtUsuarioLogin.getText().trim();
        String contrasena = new String(pwdLogin.getPassword());
        
        Usuario u = buscarUsuario(nombre);
        if( u != null && u.getContrasena().equals(contrasena)){
            usuarioActual = u;
            setTitle("Mini OS - " + u.getNombre());
            dlgLogin.setVisible(false);
            JOptionPane.showMessageDialog(this, "¡Bienvenido, " + u.getNombre() + "!");
        }else{
            JOptionPane.showMessageDialog(dlgLogin, "Usuario o contraseña incorrectos.");
        }
    }//GEN-LAST:event_btnAceptarLoginMouseClicked

    private void btnCancelarLoginMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnCancelarLoginMouseClicked
        dlgLogin.setVisible(false);
    }//GEN-LAST:event_btnCancelarLoginMouseClicked

    private void btnCrearMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnCrearMouseClicked
        String nombre = txtNuevoUsuario.getText().trim();
        String contrasena = new String(pwdNuevo.getPassword());
        
        if(nombre.isEmpty() || contrasena.isEmpty()){
            JOptionPane.showMessageDialog(dlgCrearUsuario, "Llena el usuario y la contraseña.");
            return;
        }
        if(buscarUsuario(nombre) != null){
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

    private void fuenteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fuenteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_fuenteActionPerformed

    private void btnEditorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditorActionPerformed
        if(!haySesion()){
            return;
        }
        dlgEditorTexto.setSize(700, 500);
        dlgEditorTexto.setLocationRelativeTo(this);
        dlgEditorTexto.setVisible(true);
    }//GEN-LAST:event_btnEditorActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> {PantallaPrincipal pantalla = new PantallaPrincipal(); pantalla.setVisible(true); pantalla.mostrarLogin();});
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAbrirEditor;
    private javax.swing.JButton btnAceptarLogin;
    private javax.swing.JButton btnArchivos;
    private javax.swing.JButton btnCancelarCrear;
    private javax.swing.JButton btnCancelarLogin;
    private javax.swing.JButton btnColorFondoEditor;
    private javax.swing.JButton btnColorLetraEditor;
    private javax.swing.JButton btnCrear;
    private javax.swing.JButton btnEditor;
    private javax.swing.JButton btnGuardarEditor;
    private javax.swing.JButton btnNuevoEditor;
    private javax.swing.JComboBox<String> cmbFuenteEditor;
    private javax.swing.JComboBox<String> cmbTamanoEditor;
    private javax.swing.JComboBox<String> cmbTipo;
    private javax.swing.JMenuItem colorBarra;
    private javax.swing.JMenuItem colorFondo;
    private javax.swing.JDialog dlgCargando;
    private javax.swing.JDialog dlgCrearUsuario;
    private javax.swing.JDialog dlgEditorTexto;
    private javax.swing.JDialog dlgLogin;
    private javax.swing.JMenuItem fuente;
    private javax.swing.ButtonGroup grpEstiloEditor;
    private javax.swing.JMenuItem imagenFondo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCargando;
    private javax.swing.JLabel lblFondo;
    private javax.swing.JMenuBar mbrPrincipal;
    private javax.swing.JMenuItem miCerrarCuenta;
    private javax.swing.JMenuItem miCrearCuenta;
    private javax.swing.JMenu miCuenta;
    private javax.swing.JMenuItem miIniciarCuenta;
    private javax.swing.JProgressBar pgbCarga;
    private javax.swing.JPanel pnlEscritorio;
    private javax.swing.JPanel pnlHerramientas;
    private javax.swing.JPopupMenu popPersonalizar;
    private javax.swing.JPasswordField pwdLogin;
    private javax.swing.JPasswordField pwdNuevo;
    private javax.swing.JRadioButton rbCursivaEditor;
    private javax.swing.JRadioButton rbNegritaEditor;
    private javax.swing.JRadioButton rbNormalEditor;
    private javax.swing.JTextArea txaContenido;
    private javax.swing.JTextField txtNuevoUsuario;
    private javax.swing.JTextField txtUsuarioLogin;
    // End of variables declaration//GEN-END:variables
}
