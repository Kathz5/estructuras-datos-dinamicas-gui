import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumnModel;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.util.*;
import java.util.List;

public class EstructurasDatosDinamicasApp extends JFrame {

    // Paleta cromática moderna y legible
    private static final Color BG_MAIN = new Color(243, 246, 252);
    private static final Color SIDEBAR_BG = new Color(26, 35, 50);
    private static final Color CARD_BG = Color.WHITE;
    private static final Color BORDER_SOFT = new Color(222, 230, 244);

    private static final Color INDIGO = new Color(79, 70, 229);
    private static final Color INDIGO_SOFT = new Color(238, 242, 255);
    private static final Color EMERALD = new Color(13, 148, 136);
    private static final Color EMERALD_SOFT = new Color(204, 251, 241);
    private static final Color AMBER = new Color(217, 119, 6);
    private static final Color AMBER_SOFT = new Color(254, 243, 199);
    private static final Color ROSE = new Color(225, 29, 72);
    private static final Color ROSE_SOFT = new Color(255, 228, 230);
    private static final Color SKY = new Color(2, 132, 199);
    private static final Color SKY_SOFT = new Color(224, 242, 254);
    private static final Color VIOLET = new Color(124, 58, 237);
    private static final Color VIOLET_SOFT = new Color(243, 232, 255);

    private static final Color TEXT_PRIMARY = new Color(30, 41, 59);
    private static final Color TEXT_SECONDARY = new Color(71, 85, 105);

    // Tipografía redondeada y amigable
    private static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 21);
    private static final Font FONT_SUBTITLE = new Font("Segoe UI", Font.BOLD, 14);
    private static final Font FONT_BODY = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font FONT_BODY_BOLD = new Font("Segoe UI", Font.BOLD, 13);
    private static final Font FONT_SMALL = new Font("Segoe UI", Font.PLAIN, 12);
    private static final Font FONT_SMALL_BOLD = new Font("Segoe UI", Font.BOLD, 12);
    private static final Font FONT_CODE = new Font("Consolas", Font.BOLD, 13);

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel contentArea = new JPanel(cardLayout);
    private final List<NavButton> navButtons = new ArrayList<>();

    public EstructurasDatosDinamicasApp() {
        setTitle("Estructuras de Datos Dinámicas — Presentación Visual e Interactiva");
        setSize(1340, 820);
        setMinimumSize(new Dimension(1150, 720));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(buildSidebar(), BorderLayout.WEST);

        contentArea.setBackground(BG_MAIN);
        contentArea.add(buildInicioPanel(), "INICIO");
        contentArea.add(buildTeoriaPanel(), "TEORIA");
        contentArea.add(buildLinkedListPanel(), "LISTAS");
        contentArea.add(buildStackQueuePanel(), "PILAS_COLAS");
        contentArea.add(buildBinarySearchPanel(), "BUSQUEDA");
        contentArea.add(buildBinaryTreePanel(), "ARBOLES");
        contentArea.add(buildGraphPanel(), "GRAFOS");
        contentArea.add(buildDebateCasePanel(), "DEBATE_CASO");
        contentArea.add(buildClosingPanel(), "CIERRE");

        add(contentArea, BorderLayout.CENTER);
    }

    // ==================== BARRA LATERAL DE NAVEGACIÓN ====================
    private JPanel buildSidebar() {
        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setBackground(SIDEBAR_BG);
        sidebar.setPreferredSize(new Dimension(250, 0));
        sidebar.setBorder(new EmptyBorder(20, 14, 20, 14));

        JPanel brandPanel = new JPanel();
        brandPanel.setOpaque(false);
        brandPanel.setLayout(new BoxLayout(brandPanel, BoxLayout.Y_AXIS));

        JLabel badge = new JLabel("  ESTRUCTURAS DE DATOS  ");
        badge.setOpaque(true);
        badge.setBackground(INDIGO);
        badge.setForeground(Color.WHITE);
        badge.setFont(new Font("Segoe UI", Font.BOLD, 10));
        badge.setBorder(new EmptyBorder(4, 6, 4, 6));

        JLabel title = new JLabel("<html>Estructuras<br>Dinámicas</html>");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 21));
        title.setBorder(new EmptyBorder(10, 0, 4, 0));

        JLabel subtitle = new JLabel("Guía Visual e Interactiva");
        subtitle.setForeground(new Color(148, 163, 184));
        subtitle.setFont(FONT_SMALL);

        brandPanel.add(badge);
        brandPanel.add(title);
        brandPanel.add(subtitle);
        brandPanel.add(Box.createVerticalStrut(16));

        JPanel menu = new JPanel();
        menu.setOpaque(false);
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));

        addNav(menu, "Panorama General", "INICIO", INDIGO, true);
        addNav(menu, "Reflexión Teórica", "TEORIA", SKY, false);
        addNav(menu, "Listas Enlazadas", "LISTAS", EMERALD, false);
        addNav(menu, "Pilas y Colas", "PILAS_COLAS", AMBER, false);
        addNav(menu, "Búsqueda Binaria", "BUSQUEDA", VIOLET, false);
        addNav(menu, "Árboles Binarios", "ARBOLES", EMERALD, false);
        addNav(menu, "Grafos y Redes", "GRAFOS", SKY, false);
        addNav(menu, "Debate y Caso Real", "DEBATE_CASO", ROSE, false);
        addNav(menu, "Conclusión y Bibliografía", "CIERRE", INDIGO, false);

        JLabel footer = new JLabel("<html><div style='color:#94A3B8;font-size:10px;'>"
                + "<b>Sandra Katherin Hernández Ortiz</b><br>"
                + "TecMD • Programación de Software</div></html>");

        sidebar.add(brandPanel, BorderLayout.NORTH);
        sidebar.add(menu, BorderLayout.CENTER);
        sidebar.add(footer, BorderLayout.SOUTH);
        return sidebar;
    }

    private void addNav(JPanel menu, String text, String cardName, Color dotColor, boolean selected) {
        NavButton btn = new NavButton(text, dotColor);
        btn.setSelected(selected);
        btn.addActionListener(e -> {
            for (NavButton b : navButtons) b.setSelected(false);
            btn.setSelected(true);
            cardLayout.show(contentArea, cardName);
        });
        navButtons.add(btn);
        menu.add(btn);
        menu.add(Box.createVerticalStrut(6));
    }

    // ==================== 1. PANORAMA GENERAL ====================
    private JComponent buildInicioPanel() {
        JPanel page = createPageShell(
                "Panorama General: Estructuras de Datos Estáticas vs. Dinámicas",
                "Comprende cómo se organiza la información en la memoria RAM y por qué las estructuras dinámicas permiten construir software escalable.");

        RoundedPanel diagramCard = new RoundedPanel(22, CARD_BG, BORDER_SOFT);
        diagramCard.setLayout(new BorderLayout(8, 8));
        diagramCard.setBorder(new EmptyBorder(14, 18, 14, 18));
        diagramCard.setPreferredSize(new Dimension(0, 345));

        diagramCard.add(createSectionHeader("Clasificación de Estructuras de Datos según su Gestión de Memoria", INDIGO, INDIGO_SOFT), BorderLayout.NORTH);
        diagramCard.add(new TaxonomyCanvas(), BorderLayout.CENTER);

        JPanel cardsRow = new JPanel(new GridLayout(1, 3, 14, 0));
        cardsRow.setOpaque(false);

        cardsRow.add(createSlideCard("1. Asignación Dinámica en el Heap",
                "Mientras los arreglos estáticos exigen reservar un bloque fijo antes de ejecutar, las estructuras dinámicas solicitan y liberan nodos bajo demanda mediante punteros.",
                INDIGO, INDIGO_SOFT));

        cardsRow.add(createSlideCard("2. Organización Lineal y Jerárquica",
                "Las estructuras lineales (listas, pilas y colas) enlazan elementos secuencialmente; las no lineales (árboles y grafos) modelan jerarquías y redes complejas.",
                EMERALD, EMERALD_SOFT));

        cardsRow.add(createSlideCard("3. Rendimiento Algorítmico (Big-O)",
                "Seleccionar la estructura adecuada reduce búsquedas e inserciones de tiempo lineal O(n) a tiempo logarítmico O(log n) o constante O(1).",
                AMBER, AMBER_SOFT));

        JPanel body = new JPanel(new BorderLayout(0, 14));
        body.setOpaque(false);
        body.add(diagramCard, BorderLayout.NORTH);
        body.add(cardsRow, BorderLayout.CENTER);

        page.add(body, BorderLayout.CENTER);
        return page;
    }

    // ==================== 2. REFLEXIÓN TEÓRICA ====================
    private JComponent buildTeoriaPanel() {
        JPanel page = createPageShell(
                "Reflexión Teórica: Fundamentos, Memoria y Complejidad Temporal",
                "Análisis conceptual dividido por ejes temáticos: definición y estructuras básicas, gestión de memoria y eficiencia algorítmica Big-O.");

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(FONT_BODY_BOLD);

        // --- TAB 1: Preguntas 1 y 2 ---
        ScrollablePanel tab1 = new ScrollablePanel();
        tab1.setOpaque(false);
        tab1.setLayout(new BoxLayout(tab1, BoxLayout.Y_AXIS));
        tab1.setBorder(new EmptyBorder(10, 6, 10, 6));

        tab1.add(createSlideCard("1. Definición e importancia de las estructuras de datos en la programación",
                "<b>Definición:</b> Una estructura de datos es un modelo lógico y físico diseñado para almacenar, organizar, interconectar y manipular colecciones de información dentro de la memoria del computador, definiendo tanto la relación entre sus elementos como las operaciones válidas sobre ellos.<br><br>"
                        + "<b>¿Por qué son fundamentales en el desarrollo de software?</b><br>"
                        + "• <b>Optimización de recursos:</b> Evitan el desperdicio de memoria RAM ajustándose al volumen real de datos en ejecución.<br>"
                        + "• <b>Velocidad de procesamiento:</b> Determinan cuántos pasos tarda un algoritmo en buscar, ordenar, insertar o eliminar registros.<br>"
                        + "• <b>Abstracción y modularidad (TAD):</b> Separan la lógica del problema de cómo se guardan los bits en memoria, facilitando el mantenimiento.<br>"
                        + "• <b>Modelado del mundo real:</b> Permiten representar fielmente rutas GPS (grafos), jerarquías de carpetas (árboles) o turnos de atención (colas).",
                INDIGO, INDIGO_SOFT));
        tab1.add(Box.createVerticalStrut(12));

        RoundedPanel q2Card = new RoundedPanel(20, CARD_BG, BORDER_SOFT);
        q2Card.setLayout(new BorderLayout(10, 12));
        q2Card.setBorder(new EmptyBorder(14, 18, 15, 18));
        q2Card.add(createSectionHeader("2. Cinco estructuras de datos básicas y su principio de funcionamiento", EMERALD, EMERALD_SOFT), BorderLayout.NORTH);

        JPanel fiveGrid = new JPanel(new GridLayout(1, 5, 10, 0));
        fiveGrid.setOpaque(false);
        fiveGrid.add(createMiniPillCard("1. Arreglos",
                "Colección homogénea almacenada en celdas contiguas de RAM.<br><br>"
                        + "<b>Principio:</b> Calcula direcciones exactas por desplazamiento de índice en <b>O(1)</b>, aunque su capacidad es rígida y desplazar datos cuesta <b>O(n)</b>.",
                SKY, SKY_SOFT));
        fiveGrid.add(createMiniPillCard("2. Listas Enlazadas",
                "Secuencia dinámica de nodos dispersos en el Heap conectados por referencias (<code>next</code> / <code>prev</code>).<br><br>"
                        + "<b>Principio:</b> Crece o decrece sin límite fijo reasignando punteros en <b>O(1)</b> al inicio, pero requiere recorrido secuencial.",
                INDIGO, INDIGO_SOFT));
        fiveGrid.add(createMiniPillCard("3. Pilas (Stacks)",
                "Estructura lineal regida por la política <b>LIFO</b> (<i>Last-In, First-Out</i>).<br><br>"
                        + "<b>Principio:</b> Todas las inserciones (<code>push</code>), consultas (<code>peek</code>) y extracciones (<code>pop</code>) ocurren exclusivamente por la cima (<b>TOP</b>) en <b>O(1)</b>.",
                AMBER, AMBER_SOFT));
        fiveGrid.add(createMiniPillCard("4. Colas (Queues)",
                "Estructura lineal regida por la política <b>FIFO</b> (<i>First-In, First-Out</i>).<br><br>"
                        + "<b>Principio:</b> Los elementos entran por el extremo final (<code>enqueue</code> en <b>REAR</b>) y salen por el frente (<code>dequeue</code> en <b>FRONT</b>) en <b>O(1)</b>.",
                EMERALD, EMERALD_SOFT));
        fiveGrid.add(createMiniPillCard("5. Árboles",
                "Estructura jerárquica no lineal compuesta por un nodo <b>Raíz</b>, ramas internas y nodos <b>Hoja</b> sin ciclos.<br><br>"
                        + "<b>Principio:</b> Divide el espacio de datos por niveles padre-hijo, logrando búsquedas e inserciones en <b>O(log n)</b>.",
                ROSE, ROSE_SOFT));

        JLabel q2Note = createHtmlLabel(
                "<b>Síntesis estructural:</b> Mientras los <b>arreglos, listas, pilas y colas</b> organizan los datos de forma <i>lineal</i> (un elemento tras otro), "
                        + "los <b>árboles</b> introducen ramificación <i>no lineal</i> para acelerar consultas sobre grandes volúmenes de información.");

        q2Card.add(fiveGrid, BorderLayout.CENTER);
        q2Card.add(q2Note, BorderLayout.SOUTH);
        tab1.add(q2Card);

        // --- TAB 2: Pregunta 3 (Estáticas vs Dinámicas) ---
        ScrollablePanel tab2 = new ScrollablePanel();
        tab2.setOpaque(false);
        tab2.setLayout(new BoxLayout(tab2, BoxLayout.Y_AXIS));
        tab2.setBorder(new EmptyBorder(10, 6, 10, 6));

        RoundedPanel q3Card = new RoundedPanel(20, CARD_BG, BORDER_SOFT);
        q3Card.setLayout(new BorderLayout(12, 12));
        q3Card.setBorder(new EmptyBorder(14, 18, 16, 18));
        q3Card.add(createSectionHeader("3. Diferencia entre estructuras de datos estáticas y dinámicas", SKY, SKY_SOFT), BorderLayout.NORTH);

        JPanel compareCols = new JPanel(new GridLayout(1, 2, 16, 0));
        compareCols.setOpaque(false);
        compareCols.add(createMiniPillCard("Estructuras de Datos Estáticas (Memoria Contigua)",
                "• <b>Reserva fija:</b> Su tamaño se define antes de ejecutar y no puede ampliarse ni reducirse en tiempo de ejecución.<br>"
                        + "• <b>Distribución física:</b> Ocupan celdas adyacentes en RAM (Stack o bloque fijo en Heap), sin sobrecarga de punteros.<br>"
                        + "• <b>Ventaja y límite:</b> Acceso inmediato por índice en <b>O(1)</b>, pero arriesga desbordamiento o memoria ociosa.<br>"
                        + "• <b>Ejemplos:</b> Arreglos unidimensionales (<code>int[]</code>), matrices (<code>double[][]</code>) y registros fijos.",
                SKY, SKY_SOFT));
        compareCols.add(createMiniPillCard("Estructuras de Datos Dinámicas (Heap + Punteros)",
                "• <b>Elasticidad total:</b> Solicitan y liberan nodos bajo demanda en el <b>Heap</b> mientras el programa se ejecuta.<br>"
                        + "• <b>Distribución física:</b> Los nodos residen en direcciones dispersas de RAM y se enlazan mediante referencias.<br>"
                        + "• <b>Ventaja y límite:</b> Inserciones y eliminaciones sin desplazar bloques de datos, a costa de memoria extra por puntero.<br>"
                        + "• <b>Ejemplos:</b> Listas enlazadas, pilas dinámicas, colas, árboles binarios (ABB/AVL) y grafos.",
                EMERALD, EMERALD_SOFT));

        JPanel q3Body = new JPanel(new BorderLayout(0, 12));
        q3Body.setOpaque(false);
        q3Body.add(compareCols, BorderLayout.NORTH);
        q3Body.add(new MemoryLayoutCanvas(), BorderLayout.CENTER);

        q3Card.add(q3Body, BorderLayout.CENTER);
        tab2.add(q3Card);
        tab2.add(Box.createVerticalStrut(12));

        tab2.add(createSlideCard("Criterio práctico de elección en Ingeniería de Software",
                "• <b>Elige estructuras estáticas</b> cuando conozcas de antemano el número exacto de elementos, necesites consultas intensivas por posición <code>arr[i]</code> o busques máximo aprovechamiento de la memoria caché del procesador.<br>"
                        + "• <b>Elige estructuras dinámicas</b> cuando la cantidad de registros sea impredecible (ej. usuarios conectados, historial de navegación o cola de tareas) y requieras insertar o eliminar elementos continuamente.",
                INDIGO, INDIGO_SOFT));

        // --- TAB 3: Preguntas 4 y 5 (Big-O + Pila/Cola práctica) ---
        ScrollablePanel tab3 = new ScrollablePanel();
        tab3.setOpaque(false);
        tab3.setLayout(new BoxLayout(tab3, BoxLayout.Y_AXIS));
        tab3.setBorder(new EmptyBorder(10, 6, 10, 6));

        RoundedPanel q4Card = new RoundedPanel(20, CARD_BG, BORDER_SOFT);
        q4Card.setLayout(new BorderLayout(10, 10));
        q4Card.setBorder(new EmptyBorder(14, 18, 15, 18));

        JPanel q4Top = new JPanel(new BorderLayout(0, 4));
        q4Top.setOpaque(false);
        q4Top.add(createSectionHeader("4. Complejidad temporal (Notación Big-O) y comparativa promedio", AMBER, AMBER_SOFT), BorderLayout.NORTH);
        q4Top.add(createHtmlLabel("La <b>complejidad temporal</b> mide cómo escala el número de operaciones elementales de un algoritmo respecto al volumen de entrada <b>n</b>, "
                + "permitiendo comparar su eficiencia independiente del hardware: <b>O(1) &lt; O(log n) &lt; O(n) &lt; O(n log n) &lt; O(n²)</b>."), BorderLayout.CENTER);

        String[] cols = {"Operación", "Lista Enlazada Simple<br>(Promedio)", "Árbol Binario de Búsqueda<br>ABB (Promedio)"};
        Object[][] rows = {
                {"<b>Inserción</b>",
                        "<b>O(1)</b> al inicio (HEAD) | <b>O(n)</b> en posición intermedia o final",
                        "<b>O(log n)</b> — desciende por niveles comparando claves"},
                {"<b>Búsqueda</b>",
                        "<b>O(n)</b> — recorrido secuencial nodo a nodo desde HEAD",
                        "<b>O(log n)</b> — descarta la mitad del subárbol en cada nivel"},
                {"<b>Eliminación</b>",
                        "<b>O(1)</b> al inicio | <b>O(n)</b> localizando el nodo predecesor",
                        "<b>O(log n)</b> — localiza y reenlaza sucesor o predecesor"}
        };
        JTable table = new JTable(rows, cols);
        applyMultiLineTableStyle(table, INDIGO, INDIGO_SOFT, 52, 42, new int[]{95, 225, 225});

        JPanel tableWrap = new JPanel(new BorderLayout());
        tableWrap.setOpaque(false);
        tableWrap.add(table.getTableHeader(), BorderLayout.NORTH);
        tableWrap.add(table, BorderLayout.CENTER);

        JPanel q4Grid = new JPanel(new GridLayout(1, 2, 14, 0));
        q4Grid.setOpaque(false);
        q4Grid.add(tableWrap);
        q4Grid.add(new BigOChartCanvas());

        q4Card.add(q4Top, BorderLayout.NORTH);
        q4Card.add(q4Grid, BorderLayout.CENTER);
        tab3.add(q4Card);
        tab3.add(Box.createVerticalStrut(12));

        tab3.add(createSlideCard("5. Utilidad de una Pila (LIFO) y una Cola (FIFO) con ejemplos prácticos",
                "• <b>Pila (Last-In, First-Out — Operaciones <code>push</code>, <code>pop</code> y <code>peek</code> en O(1)):</b> Resulta indispensable cuando el sistema necesita recordar estados previos para revertirlos en orden inverso o gestionar llamadas anidadas.<br>"
                        + "&nbsp;&nbsp;<i>Ejemplos prácticos:</i> La función <b>Deshacer (Ctrl + Z)</b> en Visual Studio Code o Word (revierte siempre la última edición), la <b>pila de llamadas (Call Stack)</b> durante la recursión y la validación de paréntesis balanceados en compiladores.<br><br>"
                        + "• <b>Cola (First-In, First-Out — Operaciones <code>enqueue</code>, <code>dequeue</code> y <code>front</code> en O(1)):</b> Garantiza equidad y sincronización cuando múltiples solicitudes compiten por un mismo recurso compartido.<br>"
                        + "&nbsp;&nbsp;<i>Ejemplos prácticos:</i> Una <b>cola de impresión compartida</b>, sistemas de turnos bancarios, el búfer de reproducción en streaming y el algoritmo de recorrido por niveles <b>BFS</b> en grafos.",
                ROSE, ROSE_SOFT));

        tabs.addTab("1. Definición y 5 Estructuras Básicas", wrapVerticalScroll(tab1));
        tabs.addTab("2. Memoria Estática vs. Dinámica", wrapVerticalScroll(tab2));
        tabs.addTab("3. Complejidad Big-O y Pilas/Colas", wrapVerticalScroll(tab3));

        page.add(tabs, BorderLayout.CENTER);
        return page;
    }

    // ==================== 3. LISTAS ENLAZADAS ====================
    private JComponent buildLinkedListPanel() {
        JPanel page = createPageShell(
                "Listas Enlazadas: Simple, Doblemente Enlazada y Circular",
                "Explora cómo los nodos dinámicos se conectan mediante punteros en memoria y manipula cada variante con desplazamiento dinámico.");

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(FONT_BODY_BOLD);

        tabs.addTab("1. Lista Enlazada Simple (4 Nodos)", buildSimpleListTab());
        tabs.addTab("2. Lista Doblemente Enlazada (Bidireccional)", buildDoublyListTab());
        tabs.addTab("3. Lista Enlazada Circular (Ciclo Continuo)", buildCircularListTab());

        page.add(tabs, BorderLayout.CENTER);
        return page;
    }

    private JPanel buildSimpleListTab() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setBackground(BG_MAIN);
        panel.setBorder(new EmptyBorder(10, 6, 6, 6));

        SimpleListCanvas canvas = new SimpleListCanvas();
        JScrollPane hScroll = createHorizontalCanvasScroll(canvas, 205);

        JLabel statusLabel = new JLabel("Estado inicial: 4 nodos conectados desde HEAD -> [10] -> [20] -> [30] -> [40] -> NULL.");
        statusLabel.setFont(FONT_BODY_BOLD);
        statusLabel.setForeground(INDIGO);

        JTextField inputVal = new JTextField("50", 5);
        inputVal.setFont(FONT_BODY_BOLD);
        inputVal.setHorizontalAlignment(JTextField.CENTER);

        RoundedButton btnAddHead = new RoundedButton("Insertar en HEAD", EMERALD);
        RoundedButton btnAddTail = new RoundedButton("Insertar al Final", INDIGO);
        RoundedButton btnDelLast = new RoundedButton("Eliminar Último", ROSE);
        RoundedButton btnSearch = new RoundedButton("Buscar Valor", VIOLET);
        RoundedButton btnTraverse = new RoundedButton("Animar Recorrido", AMBER);
        RoundedButton btnReset = new RoundedButton("Reiniciar 4 Nodos", SIDEBAR_BG);

        btnAddHead.addActionListener(e -> {
            Integer val = parseValidInt(inputVal, "Lista Enlazada Simple");
            if (val == null) return;
            canvas.addFirst(val);
            hScroll.getHorizontalScrollBar().setValue(0);
            statusLabel.setText("Insertado [" + val + "] en HEAD en tiempo O(1): su puntero next apunta al antiguo HEAD.");
        });

        btnAddTail.addActionListener(e -> {
            Integer val = parseValidInt(inputVal, "Lista Enlazada Simple");
            if (val == null) return;
            canvas.addLast(val);
            inputVal.setText(String.valueOf(val + 10));
            SwingUtilities.invokeLater(() -> {
                JScrollBar bar = hScroll.getHorizontalScrollBar();
                bar.setValue(bar.getMaximum());
            });
            statusLabel.setText("Insertado [" + val + "] al final: el nodo previo enlaza su puntero next hacia [" + val + "] -> NULL.");
        });

        btnDelLast.addActionListener(e -> {
            Integer removed = canvas.removeLast();
            statusLabel.setText(removed != null
                    ? "Eliminado nodo [" + removed + "]: el nodo anterior actualiza su puntero next a NULL."
                    : "La lista está vacía (HEAD == NULL).");
        });

        btnSearch.addActionListener(e -> {
            Integer val = parseValidInt(inputVal, "Lista Enlazada Simple");
            if (val == null) return;
            canvas.animateSearch(val, statusLabel);
        });

        btnTraverse.addActionListener(e -> canvas.animateTraversal(statusLabel));

        btnReset.addActionListener(e -> {
            canvas.resetDefault();
            inputVal.setText("50");
            hScroll.getHorizontalScrollBar().setValue(0);
            statusLabel.setText("Lista restaurada con 4 nodos: [10] -> [20] -> [30] -> [40] -> NULL.");
        });

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        controls.setOpaque(false);
        JLabel lblDato = new JLabel("Dato:");
        lblDato.setFont(FONT_BODY_BOLD);
        controls.add(lblDato);
        controls.add(inputVal);
        controls.add(btnAddHead);
        controls.add(btnAddTail);
        controls.add(btnDelLast);
        controls.add(btnSearch);
        controls.add(btnTraverse);
        controls.add(btnReset);

        RoundedPanel visualCard = new RoundedPanel(20, CARD_BG, BORDER_SOFT);
        visualCard.setLayout(new BorderLayout(8, 6));
        visualCard.setBorder(new EmptyBorder(10, 16, 10, 16));
        visualCard.add(controls, BorderLayout.NORTH);
        visualCard.add(hScroll, BorderLayout.CENTER);
        visualCard.add(statusLabel, BorderLayout.SOUTH);

        JPanel infoRow = new JPanel(new GridLayout(1, 2, 14, 0));
        infoRow.setOpaque(false);
        infoRow.setPreferredSize(new Dimension(0, 195));
        infoRow.add(createSlideCard("Anatomía de los Punteros y Rendimiento en Lista Simple",
                "• <b>Puntero HEAD y Nodos:</b> <code>HEAD</code> referencia el primer nodo; cada nodo guarda <code>dato</code> y un único puntero <code>next</code> hasta terminar en <code>NULL</code>.<br>"
                        + "• <b>Eficiencia:</b> Insertar o eliminar en <code>HEAD</code> toma <b>O(1)</b>, mientras que buscar o llegar al final requiere recorrer punteros en <b>O(n)</b>.",
                INDIGO, INDIGO_SOFT));
        infoRow.add(createSlideCard("Ejemplo Cotidiano: Vagones de un Tren",
                "Cada vagón está enganchado únicamente al vagón que lleva detrás, formando una cadena unidireccional desde la locomotora (<b>HEAD</b>). "
                        + "Para llegar al cuarto vagón debes cruzar secuencialmente los tres anteriores (<b>O(n)</b>), aunque puedes acoplar o desacoplar vagones sin reorganizar todo el tren.",
                EMERALD, EMERALD_SOFT));

        panel.add(visualCard, BorderLayout.CENTER);
        panel.add(infoRow, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel buildDoublyListTab() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setBackground(BG_MAIN);
        panel.setBorder(new EmptyBorder(10, 6, 6, 6));

        DoublyListCanvas canvas = new DoublyListCanvas();
        JScrollPane hScroll = createHorizontalCanvasScroll(canvas, 205);

        JLabel statusLabel = new JLabel("Puntero activo en: [Campus] — Puedes navegar hacia adelante (next) o hacia atrás (prev).");
        statusLabel.setFont(FONT_BODY_BOLD);
        statusLabel.setForeground(SKY);

        JTextField inputPage = new JTextField("Foro", 7);
        inputPage.setFont(FONT_BODY_BOLD);

        RoundedButton btnPrev = new RoundedButton("<< Retroceder (prev)", AMBER);
        RoundedButton btnNext = new RoundedButton("Avanzar (next) >>", SKY);
        RoundedButton btnAdd = new RoundedButton("+ Insertar Nodo", EMERALD);
        RoundedButton btnDel = new RoundedButton("Eliminar Actual", ROSE);
        RoundedButton btnReset = new RoundedButton("Reiniciar Lista", SIDEBAR_BG);

        btnPrev.addActionListener(e -> statusLabel.setText(canvas.movePrev()));
        btnNext.addActionListener(e -> statusLabel.setText(canvas.moveNext()));
        btnAdd.addActionListener(e -> {
            String txt = parseValidText(inputPage, "Lista Doblemente Enlazada", 15);
            if (txt == null) return;
            statusLabel.setText(canvas.insertAfterCurrent(txt));
            inputPage.setText("Notas");
            SwingUtilities.invokeLater(() -> {
                JScrollBar bar = hScroll.getHorizontalScrollBar();
                bar.setValue(bar.getMaximum());
            });
        });
        btnDel.addActionListener(e -> statusLabel.setText(canvas.deleteCurrent()));
        btnReset.addActionListener(e -> {
            canvas.resetDefault();
            inputPage.setText("Foro");
            hScroll.getHorizontalScrollBar().setValue(0);
            statusLabel.setText("Lista doblemente enlazada restaurada: [Inicio <-> Campus <-> Biblioteca <-> Aula Virtual].");
        });

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        controls.setOpaque(false);
        JLabel lbl = new JLabel("Nuevo nodo:");
        lbl.setFont(FONT_BODY_BOLD);
        controls.add(btnPrev);
        controls.add(btnNext);
        controls.add(lbl);
        controls.add(inputPage);
        controls.add(btnAdd);
        controls.add(btnDel);
        controls.add(btnReset);

        RoundedPanel visualCard = new RoundedPanel(20, CARD_BG, BORDER_SOFT);
        visualCard.setLayout(new BorderLayout(8, 6));
        visualCard.setBorder(new EmptyBorder(10, 16, 10, 16));
        visualCard.add(controls, BorderLayout.NORTH);
        visualCard.add(hScroll, BorderLayout.CENTER);
        visualCard.add(statusLabel, BorderLayout.SOUTH);

        JPanel infoRow = new JPanel(new GridLayout(1, 2, 14, 0));
        infoRow.setOpaque(false);
        infoRow.setPreferredSize(new Dimension(0, 195));
        infoRow.add(createSlideCard("Doble Enlace: Punteros prev, next y Ventaja Estructural",
                "Cada nodo almacena <b>tres campos</b>: puntero al anterior (<code>prev</code>), el <code>dato</code> y puntero al siguiente (<code>next</code>), con <code>HEAD.prev</code> y <code>TAIL.next</code> en <code>NULL</code>. "
                        + "Permite eliminar o insertar alrededor del nodo activo en <b>O(1)</b> sin buscar su predecesor, a cambio de mayor memoria por puntero.",
                SKY, SKY_SOFT));
        infoRow.add(createSlideCard("Ejemplo Cotidiano: Botones Atrás y Adelante del Navegador",
                "Cuando navegas entre pestañas (Inicio → Campus → Biblioteca → Aula), el navegador administra tu historial mediante una <b>lista doblemente enlazada</b>. "
                        + "Pulsar <i>Atrás</i> sigue el enlace <code>prev</code> y pulsar <i>Adelante</i> sigue <code>next</code> en tiempo constante <b>O(1)</b>.",
                AMBER, AMBER_SOFT));

        panel.add(visualCard, BorderLayout.CENTER);
        panel.add(infoRow, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel buildCircularListTab() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setBackground(BG_MAIN);
        panel.setBorder(new EmptyBorder(10, 6, 6, 6));

        CircularListCanvas canvas = new CircularListCanvas();
        JScrollPane hScroll = createHorizontalCanvasScroll(canvas, 205);

        JLabel statusLabel = new JLabel("Elemento activo: [Diapositiva 1] — El último nodo enlaza de regreso con HEAD (no existe NULL).");
        statusLabel.setFont(FONT_BODY_BOLD);
        statusLabel.setForeground(EMERALD);

        JTextField inputSlide = new JTextField("Diapositiva 5", 10);
        inputSlide.setFont(FONT_BODY_BOLD);

        RoundedButton btnRotate = new RoundedButton("Siguiente en Ciclo (next)", EMERALD);
        RoundedButton btnAdd = new RoundedButton("+ Agregar al Ciclo", INDIGO);
        RoundedButton btnReset = new RoundedButton("Reiniciar Ciclo", SIDEBAR_BG);

        btnRotate.addActionListener(e -> {
            String active = canvas.advanceTurn();
            statusLabel.setText("Puntero actual en: [" + active + "] — Al llegar al final, TAIL.next regresa directamente a HEAD.");
        });

        btnAdd.addActionListener(e -> {
            String txt = parseValidText(inputSlide, "Lista Enlazada Circular", 16);
            if (txt == null) return;
            canvas.addNode(txt);
            statusLabel.setText("Nodo [" + txt + "] añadido al ciclo: ahora [" + txt + "].next apunta a HEAD.");
            inputSlide.setText("Diapositiva " + (canvas.getCount() + 1));
            SwingUtilities.invokeLater(() -> {
                JScrollBar bar = hScroll.getHorizontalScrollBar();
                bar.setValue(bar.getMaximum());
            });
        });

        btnReset.addActionListener(e -> {
            canvas.reset();
            inputSlide.setText("Diapositiva 5");
            hScroll.getHorizontalScrollBar().setValue(0);
            statusLabel.setText("Ciclo restaurado con 4 nodos conectados en anillo.");
        });

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        controls.setOpaque(false);
        JLabel lbl = new JLabel("Nuevo elemento:");
        lbl.setFont(FONT_BODY_BOLD);
        controls.add(btnRotate);
        controls.add(lbl);
        controls.add(inputSlide);
        controls.add(btnAdd);
        controls.add(btnReset);

        RoundedPanel visualCard = new RoundedPanel(20, CARD_BG, BORDER_SOFT);
        visualCard.setLayout(new BorderLayout(8, 6));
        visualCard.setBorder(new EmptyBorder(10, 16, 10, 16));
        visualCard.add(controls, BorderLayout.NORTH);
        visualCard.add(hScroll, BorderLayout.CENTER);
        visualCard.add(statusLabel, BorderLayout.SOUTH);

        JPanel infoRow = new JPanel(new GridLayout(1, 2, 14, 0));
        infoRow.setOpaque(false);
        infoRow.setPreferredSize(new Dimension(0, 195));
        infoRow.add(createSlideCard("Estructura Cerrada en Anillo sin Punteros NULL",
                "En una <b>lista enlazada circular</b>, el puntero <code>next</code> del último nodo (<b>TAIL</b>) apunta directamente a <b>HEAD</b> formando un ciclo cerrado. "
                        + "Permite recorrer toda la colección desde cualquier nodo inicial, exigiendo detener el ciclo al volver a <code>HEAD</code> para evitar bucles infinitos.",
                EMERALD, EMERALD_SOFT));
        infoRow.add(createSlideCard("Ejemplo Cotidiano: Carrusel Web y Turnos de Procesamiento",
                "Se emplea en <b>carruseles de banners</b>, turnos de juegos multijugador y planificación <b>Round-Robin</b> de sistemas operativos, "
                        + "donde al terminar el turno del último proceso o diapositiva el flujo regresa de forma continua e ininterrumpida al primero.",
                VIOLET, VIOLET_SOFT));

        panel.add(visualCard, BorderLayout.CENTER);
        panel.add(infoRow, BorderLayout.SOUTH);
        return panel;
    }

    // ==================== 4. PILAS Y COLAS ====================
    private JComponent buildStackQueuePanel() {
        JPanel page = createPageShell(
                "Pilas (LIFO) y Colas (FIFO): Operaciones y Aplicaciones Cotidianas",
                "Compara paso a paso la inserción y extracción en el arreglo [5, 3, 8, 4, 2] y experimenta con casos reales del día a día.");

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(FONT_BODY_BOLD);
        tabs.addTab("1. Simulación del Taller: Arreglo [5, 3, 8, 4, 2] + Número 7", buildArrayStackQueueTab());
        tabs.addTab("2. Ejemplos Cotidianos: Deshacer (Ctrl+Z) y Cola de Impresión", buildEverydayStackQueueTab());

        page.add(tabs, BorderLayout.CENTER);
        return page;
    }

    private JPanel buildArrayStackQueueTab() {
        JPanel split = new JPanel(new GridLayout(1, 2, 18, 0));
        split.setBackground(BG_MAIN);
        split.setBorder(new EmptyBorder(12, 6, 6, 6));

        List<Integer> stackData = new ArrayList<>(Arrays.asList(5, 3, 8, 4, 2));
        StackCanvas stackCanvas = new StackCanvas(stackData);
        JScrollPane stackScroll = new JScrollPane(stackCanvas);
        stackScroll.setBorder(null);
        stackScroll.getViewport().setBackground(CARD_BG);
        stackScroll.getVerticalScrollBar().setUnitIncrement(16);

        JTextArea stackLog = createLogArea("Pila inicial (base -> cima): [5, 3, 8, 4, 2] | Cima (TOP) = 2.\n"
                + "Paso 1: Pulsa 'Push' para insertar el 7 en la cima.\n"
                + "Paso 2: Pulsa 'Pop' para eliminar el último elemento insertado.");

        JTextField customStackInput = new JTextField("7", 3);
        customStackInput.setFont(FONT_BODY_BOLD);
        customStackInput.setHorizontalAlignment(JTextField.CENTER);

        RoundedButton btnPush = new RoundedButton("Push (Insertar)", INDIGO);
        RoundedButton btnPop = new RoundedButton("Pop (Eliminar Cima)", ROSE);
        RoundedButton btnResetStack = new RoundedButton("Reiniciar", SIDEBAR_BG);

        btnPush.addActionListener(e -> {
            Integer val = parseValidInt(customStackInput, "Pila (LIFO)");
            if (val == null) return;
            stackData.add(val);
            stackCanvas.setHighlightTop(true);
            stackCanvas.revalidate();
            stackCanvas.repaint();
            SwingUtilities.invokeLater(() -> stackScroll.getVerticalScrollBar().setValue(0));
            stackLog.setText("OPERACIÓN Push(" + val + "):\n"
                    + "• El elemento " + val + " ingresa por la cima (TOP).\n"
                    + "• Estado actual de la pila: " + stackData + " (TOP = " + val + ").");
        });

        btnPop.addActionListener(e -> {
            if (!stackData.isEmpty()) {
                int removed = stackData.remove(stackData.size() - 1);
                stackCanvas.setHighlightTop(false);
                stackCanvas.revalidate();
                stackCanvas.repaint();
                stackLog.setText("OPERACIÓN Pop() [Principio LIFO — Last-In, First-Out]:\n"
                        + "• Se extrae el último elemento insertado: " + removed + ".\n"
                        + "• Resultado: " + stackData + " (TOP actual = "
                        + (stackData.isEmpty() ? "VACÍA" : stackData.get(stackData.size() - 1)) + ").");
            } else {
                JOptionPane.showMessageDialog(this,
                        "La pila está vacía (Stack Underflow). Inserta un número entero antes de hacer Pop.",
                        "Pila Vacía", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        btnResetStack.addActionListener(e -> {
            stackData.clear();
            stackData.addAll(Arrays.asList(5, 3, 8, 4, 2));
            customStackInput.setText("7");
            stackCanvas.setHighlightTop(false);
            stackCanvas.revalidate();
            stackCanvas.repaint();
            stackLog.setText("Pila restaurada al arreglo inicial [5, 3, 8, 4, 2] con TOP = 2.");
        });

        RoundedPanel leftCard = new RoundedPanel(20, CARD_BG, BORDER_SOFT);
        leftCard.setLayout(new BorderLayout(10, 10));
        leftCard.setBorder(new EmptyBorder(14, 16, 14, 16));

        JPanel leftBtns = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 4));
        leftBtns.setOpaque(false);
        leftBtns.add(customStackInput);
        leftBtns.add(btnPush);
        leftBtns.add(btnPop);
        leftBtns.add(btnResetStack);

        JPanel leftTop = new JPanel(new BorderLayout(0, 6));
        leftTop.setOpaque(false);
        leftTop.add(createSectionHeader("Pila (LIFO): Último en Entrar, Primero en Salir", INDIGO, INDIGO_SOFT), BorderLayout.NORTH);
        leftTop.add(leftBtns, BorderLayout.CENTER);

        leftCard.add(leftTop, BorderLayout.NORTH);
        leftCard.add(stackScroll, BorderLayout.CENTER);
        leftCard.add(stackLog, BorderLayout.SOUTH);

        List<Integer> queueData = new ArrayList<>(Arrays.asList(5, 3, 8, 4, 2));
        QueueCanvas queueCanvas = new QueueCanvas(queueData);
        JScrollPane queueScroll = new JScrollPane(queueCanvas,
                JScrollPane.VERTICAL_SCROLLBAR_NEVER,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        queueScroll.setBorder(null);
        queueScroll.getViewport().setBackground(CARD_BG);
        queueScroll.getHorizontalScrollBar().setUnitIncrement(16);

        JTextArea queueLog = createLogArea("Cola inicial (FRONT -> REAR): [5, 3, 8, 4, 2] | Frente = 5, Final = 2.\n"
                + "Paso 1: Pulsa 'Enqueue' para encolar el 7 al final.\n"
                + "Paso 2: Pulsa 'Dequeue' para extraer el primer elemento (5).");

        JTextField customQueueInput = new JTextField("7", 3);
        customQueueInput.setFont(FONT_BODY_BOLD);
        customQueueInput.setHorizontalAlignment(JTextField.CENTER);

        RoundedButton btnEnq = new RoundedButton("Enqueue (Encolar)", EMERALD);
        RoundedButton btnDeq = new RoundedButton("Dequeue (Atender)", AMBER);
        RoundedButton btnResetQueue = new RoundedButton("Reiniciar", SIDEBAR_BG);

        btnEnq.addActionListener(e -> {
            Integer val = parseValidInt(customQueueInput, "Cola (FIFO)");
            if (val == null) return;
            queueData.add(val);
            queueCanvas.setHighlightRear(true);
            queueCanvas.revalidate();
            queueCanvas.repaint();
            SwingUtilities.invokeLater(() -> {
                JScrollBar bar = queueScroll.getHorizontalScrollBar();
                bar.setValue(bar.getMaximum());
            });
            queueLog.setText("OPERACIÓN Enqueue(" + val + "):\n"
                    + "• El elemento " + val + " ingresa por el extremo final (REAR).\n"
                    + "• Estado actual de la cola: " + queueData + " (FRONT = " + queueData.get(0) + ", REAR = " + val + ").");
        });

        btnDeq.addActionListener(e -> {
            if (!queueData.isEmpty()) {
                int removed = queueData.remove(0);
                queueCanvas.setHighlightRear(false);
                queueCanvas.revalidate();
                queueCanvas.repaint();
                queueLog.setText("OPERACIÓN Dequeue() [Principio FIFO — First-In, First-Out]:\n"
                        + "• Se extrae el primer elemento en haber entrado (FRONT): " + removed + ".\n"
                        + "• Resultado: " + queueData + " (el 7 permanece en la cola esperando su turno).");
            } else {
                JOptionPane.showMessageDialog(this,
                        "La cola está vacía (Queue Underflow). Encola un número entero antes de hacer Dequeue.",
                        "Cola Vacía", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        btnResetQueue.addActionListener(e -> {
            queueData.clear();
            queueData.addAll(Arrays.asList(5, 3, 8, 4, 2));
            customQueueInput.setText("7");
            queueCanvas.setHighlightRear(false);
            queueCanvas.revalidate();
            queueCanvas.repaint();
            queueScroll.getHorizontalScrollBar().setValue(0);
            queueLog.setText("Cola restaurada al arreglo inicial [5, 3, 8, 4, 2] (FRONT = 5, REAR = 2).");
        });

        RoundedPanel rightCard = new RoundedPanel(20, CARD_BG, BORDER_SOFT);
        rightCard.setLayout(new BorderLayout(10, 10));
        rightCard.setBorder(new EmptyBorder(14, 16, 14, 16));

        JPanel rightBtns = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 4));
        rightBtns.setOpaque(false);
        rightBtns.add(customQueueInput);
        rightBtns.add(btnEnq);
        rightBtns.add(btnDeq);
        rightBtns.add(btnResetQueue);

        JPanel rightTop = new JPanel(new BorderLayout(0, 6));
        rightTop.setOpaque(false);
        rightTop.add(createSectionHeader("Cola (FIFO): Primero en Entrar, Primero en Salir", EMERALD, EMERALD_SOFT), BorderLayout.NORTH);
        rightTop.add(rightBtns, BorderLayout.CENTER);

        rightCard.add(rightTop, BorderLayout.NORTH);
        rightCard.add(queueScroll, BorderLayout.CENTER);
        rightCard.add(queueLog, BorderLayout.SOUTH);

        split.add(leftCard);
        split.add(rightCard);
        return split;
    }

    private JPanel buildEverydayStackQueueTab() {
        JPanel split = new JPanel(new GridLayout(1, 2, 18, 0));
        split.setBackground(BG_MAIN);
        split.setBorder(new EmptyBorder(12, 6, 6, 6));

        String[] allEdits = {
                "1. Crear clase Main.java",
                "2. Declarar variables",
                "3. Escribir ciclo for",
                "4. Agregar validación",
                "5. Formatear código",
                "6. Corregir punto y coma"
        };
        List<String> undoActions = new ArrayList<>(Arrays.asList(allEdits[0], allEdits[1], allEdits[2]));
        final int[] editIdx = {3};

        StringStackCanvas undoCanvas = new StringStackCanvas(undoActions);
        JScrollPane undoScroll = new JScrollPane(undoCanvas);
        undoScroll.setBorder(null);
        undoScroll.getViewport().setBackground(CARD_BG);
        undoScroll.getVerticalScrollBar().setUnitIncrement(16);

        JLabel undoStatus = new JLabel("Cima (TOP): '3. Escribir ciclo for' — Pulsa Deshacer (Ctrl+Z) para revertirla.");
        undoStatus.setFont(FONT_BODY_BOLD);
        undoStatus.setForeground(INDIGO);

        RoundedButton btnNewEdit = new RoundedButton("+ Nueva Edición (Push)", INDIGO);
        RoundedButton btnUndo = new RoundedButton("Deshacer Ctrl+Z (Pop)", ROSE);
        RoundedButton btnResetUndo = new RoundedButton("Reiniciar", SIDEBAR_BG);

        btnNewEdit.addActionListener(e -> {
            String act = allEdits[editIdx[0] % allEdits.length];
            editIdx[0]++;
            undoActions.add(act);
            undoCanvas.revalidate();
            undoCanvas.repaint();
            SwingUtilities.invokeLater(() -> undoScroll.getVerticalScrollBar().setValue(0));
            undoStatus.setText("Acción apilada en TOP: '" + act + "'.");
        });

        btnUndo.addActionListener(e -> {
            if (!undoActions.isEmpty()) {
                String undone = undoActions.remove(undoActions.size() - 1);
                undoCanvas.revalidate();
                undoCanvas.repaint();
                undoStatus.setText("Ctrl+Z ejecutado -> Se revirtió la última acción: '" + undone + "'.");
            } else {
                undoStatus.setText("No hay más acciones por deshacer (Pila vacía).");
            }
        });

        btnResetUndo.addActionListener(e -> {
            undoActions.clear();
            undoActions.addAll(Arrays.asList(allEdits[0], allEdits[1], allEdits[2]));
            editIdx[0] = 3;
            undoCanvas.revalidate();
            undoCanvas.repaint();
            undoStatus.setText("Historial reiniciado con las acciones iniciales (1 al 3).");
        });

        RoundedPanel leftCard = new RoundedPanel(20, CARD_BG, BORDER_SOFT);
        leftCard.setLayout(new BorderLayout(10, 10));
        leftCard.setBorder(new EmptyBorder(14, 16, 14, 16));

        JPanel leftTop = new JPanel(new BorderLayout(0, 6));
        leftTop.setOpaque(false);
        leftTop.add(createSectionHeader("Caso Cotidiano Pila: Historial Deshacer (Ctrl + Z) en VS Code", INDIGO, INDIGO_SOFT), BorderLayout.NORTH);
        JPanel lBtns = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 2));
        lBtns.setOpaque(false);
        lBtns.add(btnNewEdit);
        lBtns.add(btnUndo);
        lBtns.add(btnResetUndo);
        leftTop.add(lBtns, BorderLayout.CENTER);

        leftCard.add(leftTop, BorderLayout.NORTH);
        leftCard.add(undoScroll, BorderLayout.CENTER);
        leftCard.add(undoStatus, BorderLayout.SOUTH);

        String[] allDocs = {
                "1. Factura_Servicios.pdf",
                "2. Boletos_Avion.pdf",
                "3. Receta_Medica.pdf",
                "4. Contrato_Arriendo.docx",
                "5. Foto_Familiar.jpg",
                "6. Garantia_Electrodomestico.pdf"
        };
        List<String> printJobs = new ArrayList<>(Arrays.asList(allDocs[0], allDocs[1], allDocs[2]));
        final int[] docIdx = {3};

        StringQueueCanvas printCanvas = new StringQueueCanvas(printJobs);
        JScrollPane printScroll = new JScrollPane(printCanvas);
        printScroll.setBorder(null);
        printScroll.getViewport().setBackground(CARD_BG);
        printScroll.getVerticalScrollBar().setUnitIncrement(16);

        JLabel printStatus = new JLabel("Siguiente en imprimir (FRONT): '1. Factura_Servicios.pdf'.");
        printStatus.setFont(FONT_BODY_BOLD);
        printStatus.setForeground(EMERALD);

        RoundedButton btnSendDoc = new RoundedButton("+ Enviar Documento (Enqueue)", EMERALD);
        RoundedButton btnPrintNext = new RoundedButton("Imprimir Siguiente (Dequeue)", AMBER);
        RoundedButton btnResetPrint = new RoundedButton("Reiniciar", SIDEBAR_BG);

        btnSendDoc.addActionListener(e -> {
            String doc = allDocs[docIdx[0] % allDocs.length];
            docIdx[0]++;
            printJobs.add(doc);
            printCanvas.revalidate();
            printCanvas.repaint();
            SwingUtilities.invokeLater(() -> {
                JScrollBar bar = printScroll.getVerticalScrollBar();
                bar.setValue(bar.getMaximum());
            });
            printStatus.setText("Documento formado al final (REAR): '" + doc + "'.");
        });

        btnPrintNext.addActionListener(e -> {
            if (!printJobs.isEmpty()) {
                String printed = printJobs.remove(0);
                printCanvas.revalidate();
                printCanvas.repaint();
                printStatus.setText("Impreso y liberado desde FRONT: '" + printed + "'.");
            } else {
                printStatus.setText("Cola de impresión vacía: todos los documentos fueron atendidos.");
            }
        });

        btnResetPrint.addActionListener(e -> {
            printJobs.clear();
            printJobs.addAll(Arrays.asList(allDocs[0], allDocs[1], allDocs[2]));
            docIdx[0] = 3;
            printCanvas.revalidate();
            printCanvas.repaint();
            printScroll.getVerticalScrollBar().setValue(0);
            printStatus.setText("Cola de impresión reiniciada con los primeros 3 documentos.");
        });

        RoundedPanel rightCard = new RoundedPanel(20, CARD_BG, BORDER_SOFT);
        rightCard.setLayout(new BorderLayout(10, 10));
        rightCard.setBorder(new EmptyBorder(14, 16, 14, 16));

        JPanel rightTop = new JPanel(new BorderLayout(0, 6));
        rightTop.setOpaque(false);
        rightTop.add(createSectionHeader("Caso Cotidiano Cola: Cola de Impresión Compartida", EMERALD, EMERALD_SOFT), BorderLayout.NORTH);
        JPanel rBtns = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 2));
        rBtns.setOpaque(false);
        rBtns.add(btnSendDoc);
        rBtns.add(btnPrintNext);
        rBtns.add(btnResetPrint);
        rightTop.add(rBtns, BorderLayout.CENTER);

        rightCard.add(rightTop, BorderLayout.NORTH);
        rightCard.add(printScroll, BorderLayout.CENTER);
        rightCard.add(printStatus, BorderLayout.SOUTH);

        split.add(leftCard);
        split.add(rightCard);
        return split;
    }

    // ==================== 5. BÚSQUEDA BINARIA ====================
    private JComponent buildBinarySearchPanel() {
        JPanel page = createPageShell(
                "Búsqueda Binaria en Arreglo Ordenado y Eficiencia O(log₂ n)",
                "Visualiza cómo el algoritmo divide repetidamente el rango de búsqueda entre INICIO, MEDIO y FIN descartando la mitad de los datos en cada paso.");

        BinarySearchCanvas bsCanvas = new BinarySearchCanvas(new int[]{2, 3, 4, 5, 8, 12, 16, 23, 38});

        String[] presets = {
                "Arreglo Extendido (9 elementos): [2, 3, 4, 5, 8, 12, 16, 23, 38]",
                "Arreglo del Taller Ordenado (5 elementos): [2, 3, 4, 5, 8]",
                "Arreglo de 11 elementos: [4, 7, 10, 14, 19, 25, 31, 42, 56, 68, 90]"
        };
        JComboBox<String> arraySelector = new JComboBox<>(presets);
        arraySelector.setFont(FONT_SMALL_BOLD);

        JTextField targetField = new JTextField("16", 4);
        targetField.setFont(FONT_BODY_BOLD);
        targetField.setHorizontalAlignment(JTextField.CENTER);

        JLabel efficiencyLabel = new JLabel("Eficiencia para n = 9: Búsqueda Binaria máx. 4 comparaciones vs. Búsqueda Lineal hasta 9 comparaciones.");
        efficiencyLabel.setFont(FONT_BODY_BOLD);
        efficiencyLabel.setForeground(VIOLET);

        JTextArea stepLog = createLogArea("1. El arreglo DEBE estar ordenado ascendentemente.\n"
                + "2. Escribe cualquier número objetivo (esté o no en el arreglo) y pulsa 'Siguiente Paso' o 'Ejecutar Automático'.");

        RoundedButton btnStep = new RoundedButton("Siguiente Paso (Dividir)", INDIGO);
        RoundedButton btnAuto = new RoundedButton("Ejecutar Automático", EMERALD);
        RoundedButton btnReset = new RoundedButton("Reiniciar Búsqueda", SIDEBAR_BG);

        final javax.swing.Timer[] autoTimerRef = {null};

        Runnable applyReset = () -> {
            if (autoTimerRef[0] != null && autoTimerRef[0].isRunning()) {
                autoTimerRef[0].stop();
            }
            Integer target = parseValidInt(targetField, "Búsqueda Binaria");
            if (target == null) return;

            int idx = arraySelector.getSelectedIndex();
            int[] arr;
            if (idx == 1) arr = new int[]{2, 3, 4, 5, 8};
            else if (idx == 2) arr = new int[]{4, 7, 10, 14, 19, 25, 31, 42, 56, 68, 90};
            else arr = new int[]{2, 3, 4, 5, 8, 12, 16, 23, 38};

            bsCanvas.setArrayAndTarget(arr, target);
            int maxLog = (int) (Math.floor(Math.log(arr.length) / Math.log(2)) + 1);
            efficiencyLabel.setText("Eficiencia para n = " + arr.length + ": Búsqueda Binaria máx. " + maxLog
                    + " comparaciones vs. Búsqueda Lineal hasta " + arr.length + " comparaciones.");
            stepLog.setText("Búsqueda reiniciada para el número " + target + ". Rango activo: INICIO = Índice 0 hasta FIN = Índice " + (arr.length - 1) + ".");
        };

        arraySelector.addActionListener(e -> {
            if (arraySelector.getSelectedIndex() == 1) targetField.setText("4");
            else if (arraySelector.getSelectedIndex() == 2) targetField.setText("31");
            else targetField.setText("16");
            applyReset.run();
        });

        btnReset.addActionListener(e -> applyReset.run());

        btnStep.addActionListener(e -> {
            if (bsCanvas.isFresh()) {
                Integer target = parseValidInt(targetField, "Búsqueda Binaria");
                if (target == null) return;
                bsCanvas.setTargetOnly(target);
            }
            bsCanvas.nextStep(stepLog);
        });

        btnAuto.addActionListener(e -> {
            Integer target = parseValidInt(targetField, "Búsqueda Binaria");
            if (target == null) return;
            if (autoTimerRef[0] != null && autoTimerRef[0].isRunning()) {
                autoTimerRef[0].stop();
            }
            bsCanvas.setTargetOnly(target);
            javax.swing.Timer t = new javax.swing.Timer(900, null);
            autoTimerRef[0] = t;
            t.addActionListener(ev -> {
                if (!bsCanvas.isFinished()) {
                    bsCanvas.nextStep(stepLog);
                } else {
                    t.stop();
                }
            });
            t.start();
        });

        JPanel topControls = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        topControls.setOpaque(false);
        JLabel lblArr = new JLabel("Conjunto:");
        lblArr.setFont(FONT_BODY_BOLD);
        JLabel lblTarget = new JLabel("Buscar:");
        lblTarget.setFont(FONT_BODY_BOLD);
        topControls.add(lblArr);
        topControls.add(arraySelector);
        topControls.add(lblTarget);
        topControls.add(targetField);
        topControls.add(btnStep);
        topControls.add(btnAuto);
        topControls.add(btnReset);

        RoundedPanel simCard = new RoundedPanel(20, CARD_BG, BORDER_SOFT);
        simCard.setLayout(new BorderLayout(8, 6));
        simCard.setBorder(new EmptyBorder(10, 18, 10, 18));

        JPanel simNorth = new JPanel(new BorderLayout(0, 4));
        simNorth.setOpaque(false);
        simNorth.add(topControls, BorderLayout.NORTH);
        simNorth.add(efficiencyLabel, BorderLayout.SOUTH);

        simCard.add(simNorth, BorderLayout.NORTH);
        simCard.add(bsCanvas, BorderLayout.CENTER);
        simCard.add(stepLog, BorderLayout.SOUTH);

        JPanel bottomCards = new JPanel(new GridLayout(1, 2, 16, 0));
        bottomCards.setOpaque(false);
        bottomCards.setPreferredSize(new Dimension(0, 212));
        bottomCards.add(createSlideCard("¿Cómo funcionan los punteros INICIO, MEDIO y FIN?",
                "• <b>Requisito previo:</b> Exige que los datos estén ordenados (ej. mediante QuickSort o MergeSort en <b>O(n log n)</b>) y soporten acceso indexado <b>O(1)</b>.<br>"
                        + "• <b>MEDIO = (INICIO + FIN) / 2:</b> Usa división entera; si quedan 2 elementos (Índices 6 y 7), <b>MEDIO e INICIO</b> coinciden en 6.<br>"
                        + "• Si queda 1 solo elemento, los tres punteros convergen en él; si no coincide, <code>INICIO</code> cruza a <code>FIN</code> y finaliza.",
                INDIGO, INDIGO_SOFT));
        bottomCards.add(createSlideCard("Complejidad Temporal O(log₂ n) y Máximo de Pasos",
                "Al dividir el rango activo a la mitad en cada paso, el límite de comparaciones es <b>⌊log₂(n)⌋ + 1</b> (espacio auxiliar <b>O(1)</b> en versión iterativa):<br>"
                        + "• Para <b>n = 5</b> son máximo <b>3 pasos</b> (5 → 2 → 1); para <b>n = 9 o 11</b> son máximo <b>4 pasos</b> (11 → 5 → 2 → 1).<br>"
                        + "• En <b>1,000,000 de registros</b> toma como máximo <b>20 comparaciones</b>, frente a 1,000,000 en búsqueda lineal.",
                AMBER, AMBER_SOFT));

        JPanel center = new JPanel(new BorderLayout(0, 10));
        center.setOpaque(false);
        center.add(simCard, BorderLayout.CENTER);
        center.add(bottomCards, BorderLayout.SOUTH);

        page.add(center, BorderLayout.CENTER);
        return page;
    }

    // ==================== 6. ÁRBOLES BINARIOS ====================
    private JComponent buildBinaryTreePanel() {
        JPanel page = createPageShell(
                "Árboles Binarios: Jerarquía, Recorridos y Tipos Especiales",
                "Interactúa con un Árbol Binario de Búsqueda (ABB): inserta claves (incluso negativas), traza rutas y ejecuta recorridos Inorden, Preorden y Postorden.");

        BinaryTreeCanvas treeCanvas = new BinaryTreeCanvas();
        JScrollPane treeScroll = new JScrollPane(treeCanvas);
        treeScroll.setBorder(null);
        treeScroll.getViewport().setBackground(CARD_BG);
        treeScroll.getHorizontalScrollBar().setUnitIncrement(16);
        treeScroll.getVerticalScrollBar().setUnitIncrement(16);

        JTextField nodeInput = new JTextField("7", 4);
        nodeInput.setFont(FONT_BODY_BOLD);
        nodeInput.setHorizontalAlignment(JTextField.CENTER);

        JLabel statusLabel = new JLabel("Árbol Binario de Búsqueda activo: Raíz = 8 | Subárbol izquierdo (< 8) y derecho (> 8).");
        statusLabel.setFont(FONT_BODY_BOLD);
        statusLabel.setForeground(EMERALD);

        RoundedButton btnInsert = new RoundedButton("+ Insertar Nodo", INDIGO);
        RoundedButton btnSearch = new RoundedButton("Buscar Clave", EMERALD);
        RoundedButton btnInorder = new RoundedButton("Inorden", SKY);
        RoundedButton btnPreorder = new RoundedButton("Preorden", AMBER);
        RoundedButton btnPostorder = new RoundedButton("Postorden", VIOLET);
        RoundedButton btnReset = new RoundedButton("Restaurar", SIDEBAR_BG);

        Runnable centerTreeScroll = () -> SwingUtilities.invokeLater(() -> {
            JScrollBar hBar = treeScroll.getHorizontalScrollBar();
            hBar.setValue((hBar.getMaximum() - hBar.getVisibleAmount()) / 2);
        });

        btnInsert.addActionListener(e -> {
            Integer val = parseValidInt(nodeInput, "Árbol Binario de Búsqueda (ABB)");
            if (val == null) return;
            String msg = treeCanvas.insertValue(val);
            treeCanvas.revalidate();
            treeCanvas.repaint();
            statusLabel.setText(msg);
            nodeInput.setText(String.valueOf(val + 2));
        });

        btnSearch.addActionListener(e -> {
            Integer val = parseValidInt(nodeInput, "Árbol Binario de Búsqueda (ABB)");
            if (val == null) return;
            statusLabel.setText(treeCanvas.searchValue(val));
        });

        btnInorder.addActionListener(e -> treeCanvas.animateTraversal("INORDEN", statusLabel));
        btnPreorder.addActionListener(e -> treeCanvas.animateTraversal("PREORDEN", statusLabel));
        btnPostorder.addActionListener(e -> treeCanvas.animateTraversal("POSTORDEN", statusLabel));

        btnReset.addActionListener(e -> {
            treeCanvas.resetDefault();
            treeCanvas.revalidate();
            treeCanvas.repaint();
            nodeInput.setText("7");
            centerTreeScroll.run();
            statusLabel.setText("Árbol restaurado con 7 nodos balanceados: Raíz = 8.");
        });

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 7, 4));
        controls.setOpaque(false);
        JLabel lblVal = new JLabel("Clave:");
        lblVal.setFont(FONT_BODY_BOLD);
        controls.add(lblVal);
        controls.add(nodeInput);
        controls.add(btnInsert);
        controls.add(btnSearch);
        controls.add(btnInorder);
        controls.add(btnPreorder);
        controls.add(btnPostorder);
        controls.add(btnReset);

        RoundedPanel treeCard = new RoundedPanel(20, CARD_BG, BORDER_SOFT);
        treeCard.setLayout(new BorderLayout(6, 6));
        treeCard.setBorder(new EmptyBorder(10, 16, 10, 16));
        treeCard.add(controls, BorderLayout.NORTH);
        treeCard.add(treeScroll, BorderLayout.CENTER);
        treeCard.add(statusLabel, BorderLayout.SOUTH);

        JPanel typesRow = new JPanel(new GridLayout(1, 3, 14, 0));
        typesRow.setOpaque(false);
        typesRow.setPreferredSize(new Dimension(0, 212));

        typesRow.add(createSlideCard("Los Tres Recorridos del Árbol Binario (O(n))",
                "• <b>Preorden (Raíz → Izq → Der):</b> Visita primero el padre; ideal para clonar o serializar la jerarquía.<br>"
                        + "• <b>Inorden (Izq → Raíz → Der):</b> Extrae las claves ordenadas ascendentemente de menor a mayor.<br>"
                        + "• <b>Postorden (Izq → Der → Raíz):</b> Procesa primero los hijos; indispensable para liberar nodos.",
                INDIGO, INDIGO_SOFT));

        typesRow.add(createSlideCard("Tipo Especial 1: Árbol Binario de Búsqueda (ABB)",
                "Aplica una propiedad de orden estricto: todo nodo en el <b>subárbol izquierdo es menor (&lt;)</b> que su padre y todo nodo en el <b>derecho es mayor (&gt;)</b>. "
                        + "Ofrece búsquedas en <b>O(log n)</b> promedio, aunque si se inserta ordenado sin balanceo puede degradarse a <b>O(n)</b>.",
                EMERALD, EMERALD_SOFT));

        typesRow.add(createSlideCard("Tipo Especial 2: Árbol AVL (Autobalanceado)",
                "Es un ABB estricto que supervisa el <b>factor de equilibrio</b> (diferencia de altura entre subárboles dentro de <code>{-1, 0, +1}</code>). "
                        + "Cuando un nodo se desbalancea, ejecuta <b>rotaciones</b> simples o dobles garantindo <b>O(log n)</b> en bases de datos.",
                AMBER, AMBER_SOFT));

        JPanel center = new JPanel(new BorderLayout(0, 10));
        center.setOpaque(false);
        center.add(treeCard, BorderLayout.CENTER);
        center.add(typesRow, BorderLayout.SOUTH);

        page.add(center, BorderLayout.CENTER);
        return page;
    }

    // ==================== 7. GRAFOS Y REDES ====================
    private JComponent buildGraphPanel() {
        JPanel page = createPageShell(
                "Grafos y Redes: Vértices, Aristas y Recorridos BFS / DFS",
                "Modela relaciones complejas mediante vértices y aristas, comprobando cómo cambian las rutas BFS y DFS al alternar entre grafo no dirigido y dirigido.");

        GraphCanvas graphCanvas = new GraphCanvas();
        JLabel statusLabel = new JLabel("Modo No Dirigido activo (6 vértices A–F). Pulsa BFS o DFS y luego alterna a Dirigido para comparar rutas.");
        statusLabel.setFont(FONT_BODY_BOLD);
        statusLabel.setForeground(SKY);

        RoundedButton btnToggleDir = new RoundedButton("Alternar Dirigido / No Dirigido", INDIGO);
        RoundedButton btnBFS = new RoundedButton("Recorrido en Anchura (BFS)", EMERALD);
        RoundedButton btnDFS = new RoundedButton("Recorrido en Profundidad (DFS)", AMBER);
        RoundedButton btnReset = new RoundedButton("Limpiar Selección", SIDEBAR_BG);

        btnToggleDir.addActionListener(e -> {
            boolean dir = graphCanvas.toggleDirected();
            statusLabel.setText(dir
                    ? "Modo Grafo Dirigido (Dígrafo): flechas de sentido único activas. Ejecuta BFS o DFS para ver la nueva ruta."
                    : "Modo Grafo No Dirigido: conexiones bidireccionales activas.");
        });

        btnBFS.addActionListener(e -> graphCanvas.animateTraversal(true, statusLabel));
        btnDFS.addActionListener(e -> graphCanvas.animateTraversal(false, statusLabel));
        btnReset.addActionListener(e -> {
            graphCanvas.clearSelection();
            statusLabel.setText("Selección limpia. Ejecuta BFS (usa Cola) o DFS (usa Pila) desde el vértice inicial A.");
        });

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        controls.setOpaque(false);
        controls.add(btnToggleDir);
        controls.add(btnBFS);
        controls.add(btnDFS);
        controls.add(btnReset);

        RoundedPanel graphCard = new RoundedPanel(20, CARD_BG, BORDER_SOFT);
        graphCard.setLayout(new BorderLayout(6, 6));
        graphCard.setBorder(new EmptyBorder(10, 18, 10, 18));
        graphCard.add(controls, BorderLayout.NORTH);
        graphCard.add(graphCanvas, BorderLayout.CENTER);
        graphCard.add(statusLabel, BorderLayout.SOUTH);

        JPanel infoCards = new JPanel(new GridLayout(1, 3, 14, 0));
        infoCards.setOpaque(false);
        infoCards.setPreferredSize(new Dimension(0, 212));

        infoCards.add(createSlideCard("Componentes y Representación: G = (V, E)",
                "Un grafo se compone de <b>Vértices (V)</b> y <b>Aristas (E)</b> ponderadas o dirigidas. "
                        + "En memoria se implementa mediante una <b>Matriz de Adyacencia</b> en <b>O(V²)</b> o una <b>Lista de Adyacencia</b> en <b>O(V + E)</b>, ideal para redes dispersas.",
                SKY, SKY_SOFT));

        infoCards.add(createSlideCard("BFS vs. DFS en Complejidad O(V + E)",
                "• <b>BFS (Anchura):</b> Explora vecinos por capas usando una <b>Cola (FIFO)</b>; garantiza la ruta con menor número de saltos.<br>"
                        + "• <b>DFS (Profundidad):</b> Avanza hasta el extremo de cada rama usando una <b>Pila (LIFO)</b>; ideal para detectar ciclos.",
                EMERALD, EMERALD_SOFT));

        infoCards.add(createSlideCard("Aplicaciones en Ingeniería de Software",
                "Los grafos impulsan los <b>sistemas de navegación GPS</b> (rutas óptimas con Dijkstra/A*), los <b>motores de recomendación</b> en redes sociales, "
                        + "el enrutamiento de paquetes en Internet y la resolución de dependencias entre módulos.",
                INDIGO, INDIGO_SOFT));

        JPanel center = new JPanel(new BorderLayout(0, 10));
        center.setOpaque(false);
        center.add(graphCard, BorderLayout.CENTER);
        center.add(infoCards, BorderLayout.SOUTH);

        page.add(center, BorderLayout.CENTER);
        return page;
    }

    // ==================== 8. DEBATE Y CASO REAL (SPOTIFY) ====================
    private JComponent buildDebateCasePanel() {
        JPanel page = createPageShell(
                "Debate Técnico y Caso Real: Listas Enlazadas vs. Arreglos",
                "Evaluación comparativa de arquitectura de memoria y aplicación real en una cola de reproducción tipo Spotify basada en Lista Doblemente Enlazada Circular.");

        ScrollablePanel stack = new ScrollablePanel();
        stack.setOpaque(false);
        stack.setLayout(new BoxLayout(stack, BoxLayout.Y_AXIS));
        stack.setBorder(new EmptyBorder(6, 4, 12, 4));

        // EJERCICIO 6: Debate
        RoundedPanel debateCard = new RoundedPanel(20, CARD_BG, BORDER_SOFT);
        debateCard.setLayout(new BorderLayout(10, 10));
        debateCard.setBorder(new EmptyBorder(14, 18, 16, 18));
        debateCard.add(createSectionHeader("Debate Comparativo: Ventajas y Desventajas de Listas Enlazadas frente a Arreglos", ROSE, ROSE_SOFT), BorderLayout.NORTH);

        String[] cols = {"Criterio Técnico", "Arreglos Estáticos", "Listas Enlazadas Dinámicas"};
        Object[][] rows = {
                {"<b>Gestión de Memoria</b>",
                        "Tamaño fijo; puede desperdiciar espacio o desbordarse si se llena.",
                        "100% dinámica; asigna y libera nodos exactos según demanda en el Heap."},
                {"<b>Acceso a Elementos</b>",
                        "Acceso directo instantáneo por índice <code>arr[i]</code> en <b>O(1)</b>.",
                        "Acceso secuencial recorriendo punteros desde HEAD en <b>O(n)</b>."},
                {"<b>Inserción / Eliminación</b>",
                        "Costosa en <b>O(n)</b>: obliga a desplazar elementos contiguos en memoria.",
                        "Eficiente en <b>O(1)</b>: solo reasigna referencias de punteros sin mover datos."},
                {"<b>Consumo por Elemento</b>",
                        "Solo almacena el dato (sin sobrecarga de punteros adicionales).",
                        "Almacena el dato + 1 o 2 punteros (mayor huella de memoria RAM)."},
                {"<b>Rendimiento de Caché</b>",
                        "Alto (excelente localidad espacial al estar en celdas contiguas).",
                        "Menor (nodos dispersos en distintas direcciones del Heap)."}
        };
        JTable debateTable = new JTable(rows, cols);
        applyMultiLineTableStyle(debateTable, ROSE, ROSE_SOFT, 44, 34, new int[]{180, 350, 380});

        JPanel tWrap = new JPanel(new BorderLayout());
        tWrap.setOpaque(false);
        tWrap.add(debateTable.getTableHeader(), BorderLayout.NORTH);
        tWrap.add(debateTable, BorderLayout.CENTER);

        JLabel synthesis = createHtmlLabel(
                "<b>Conclusión del debate:</b> Usa <b>arreglos</b> cuando conozcas el tamaño de los datos y necesites consultas rápidas por índice o búsqueda binaria. "
                        + "Usa <b>listas enlazadas</b> cuando el volumen de datos cambie constantemente y realices frecuentes inserciones o eliminaciones en tiempo real.");

        debateCard.add(tWrap, BorderLayout.CENTER);
        debateCard.add(synthesis, BorderLayout.SOUTH);
        stack.add(debateCard);
        stack.add(Box.createVerticalStrut(14));

        // EJERCICIO 7: Caso Real Spotify (Lista Doblemente Enlazada Circular)
        RoundedPanel caseCard = new RoundedPanel(20, CARD_BG, BORDER_SOFT);
        caseCard.setLayout(new BorderLayout(10, 10));
        caseCard.setBorder(new EmptyBorder(14, 18, 16, 18));

        JPanel caseTop = new JPanel(new BorderLayout(0, 6));
        caseTop.setOpaque(false);
        caseTop.add(createSectionHeader("Caso Real Aplicado: Cola de Reproducción Spotify (Lista Doblemente Enlazada Circular)", INDIGO, INDIGO_SOFT), BorderLayout.NORTH);
        caseTop.add(createHtmlLabel("<b>Contexto real:</b> En plataformas como Spotify, una lista de reproducción en modo repetición combina "
                + "punteros bidireccionales (<b>prev</b> para volver a la canción anterior y <b>next</b> para avanzar a la siguiente) con un enlace circular donde la última canción conecta directamente con la primera."), BorderLayout.CENTER);

        PlaylistCircularCanvas playlistCanvas = new PlaylistCircularCanvas();
        JScrollPane playlistScroll = createHorizontalCanvasScroll(playlistCanvas, 210);

        JLabel playerStatus = new JLabel("Reproduciendo ahora: [Do I Wanna Know? - Arctic Monkeys] | Bucle continuo activo.");
        playerStatus.setFont(FONT_BODY_BOLD);
        playerStatus.setForeground(EMERALD);

        String[] catalogSongs = {
                "Sweater Weather - The Neighbourhood",
                "Birds of a Feather - Billie Eilish",
                "Treat You Better - Shawn Mendes",
                "Shape of You - Ed Sheeran",
                "Levitating - Dua Lipa",
                "La Bilirrubina - Juan Luis Guerra",
                "Vida de Rico - Camilo",
                "Serenata - Mike Bahía",
                "Propuesta Indecente - Romeo Santos",
                "Bailando - Enrique Iglesias",
                "Antología - Shakira"
        };
        JComboBox<String> catalogBox = new JComboBox<>(catalogSongs);
        catalogBox.setFont(FONT_SMALL_BOLD);

        JTextField customSongField = new JTextField("", 12);
        customSongField.setFont(FONT_SMALL_BOLD);
        customSongField.setToolTipText("O escribe el nombre de tu canción favorita");

        RoundedButton btnPrevSong = new RoundedButton("<< Anterior (prev)", AMBER);
        RoundedButton btnNextSong = new RoundedButton("Siguiente (next) >>", INDIGO);
        RoundedButton btnAddSong = new RoundedButton("+ Agregar Canción", EMERALD);
        RoundedButton btnDelSong = new RoundedButton("Eliminar Actual", ROSE);
        RoundedButton btnResetPlaylist = new RoundedButton("Reiniciar Playlist", SIDEBAR_BG);

        btnPrevSong.addActionListener(e -> playerStatus.setText(playlistCanvas.prevSong()));
        btnNextSong.addActionListener(e -> playerStatus.setText(playlistCanvas.nextSong()));
        btnAddSong.addActionListener(e -> {
            String custom = customSongField.getText().trim();
            String selected;
            if (custom.isEmpty()) {
                selected = (String) catalogBox.getSelectedItem();
            } else {
                if (custom.length() > 36) {
                    JOptionPane.showMessageDialog(this,
                            "El título de la canción no debe superar los 36 caracteres para evitar desbordar el nodo visual.",
                            "Título Demasiado Largo", JOptionPane.WARNING_MESSAGE);
                    customSongField.requestFocusInWindow();
                    return;
                }
                if (!custom.matches(".*[\\p{L}\\p{N}].*")) {
                    JOptionPane.showMessageDialog(this,
                            "El título de la canción debe contener al menos una letra o número válido (ej. '505 - Arctic Monkeys').",
                            "Título Inválido", JOptionPane.WARNING_MESSAGE);
                    customSongField.requestFocusInWindow();
                    return;
                }
                selected = custom;
            }
            playerStatus.setText(playlistCanvas.addSong(selected));
            customSongField.setText("");
            if (custom.isEmpty()) {
                catalogBox.setSelectedIndex((catalogBox.getSelectedIndex() + 1) % catalogSongs.length);
            }
            SwingUtilities.invokeLater(() -> {
                JScrollBar bar = playlistScroll.getHorizontalScrollBar();
                bar.setValue(bar.getMaximum());
            });
        });
        btnDelSong.addActionListener(e -> playerStatus.setText(playlistCanvas.removeCurrentSong()));
        btnResetPlaylist.addActionListener(e -> {
            playlistCanvas.resetPlaylist();
            playlistScroll.getHorizontalScrollBar().setValue(0);
            playerStatus.setText("Playlist restaurada con las 4 canciones iniciales en bucle doble.");
        });

        JPanel playerRow1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 2));
        playerRow1.setOpaque(false);
        playerRow1.add(btnPrevSong);
        playerRow1.add(btnNextSong);
        playerRow1.add(btnDelSong);
        playerRow1.add(btnResetPlaylist);

        JPanel playerRow2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 2));
        playerRow2.setOpaque(false);
        JLabel lblCat = new JLabel("Catálogo:");
        lblCat.setFont(FONT_SMALL_BOLD);
        JLabel lblCustom = new JLabel("O escribe canción:");
        lblCustom.setFont(FONT_SMALL_BOLD);
        playerRow2.add(lblCat);
        playerRow2.add(catalogBox);
        playerRow2.add(lblCustom);
        playerRow2.add(customSongField);
        playerRow2.add(btnAddSong);

        JPanel allControls = new JPanel(new GridLayout(2, 1, 0, 2));
        allControls.setOpaque(false);
        allControls.add(playerRow1);
        allControls.add(playerRow2);

        JPanel playerCenter = new JPanel(new BorderLayout(0, 6));
        playerCenter.setOpaque(false);
        playerCenter.add(allControls, BorderLayout.NORTH);
        playerCenter.add(playlistScroll, BorderLayout.CENTER);
        playerCenter.add(playerStatus, BorderLayout.SOUTH);

        caseCard.add(caseTop, BorderLayout.NORTH);
        caseCard.add(playerCenter, BorderLayout.CENTER);
        stack.add(caseCard);

        page.add(wrapVerticalScroll(stack), BorderLayout.CENTER);
        return page;
    }

    // ==================== 9. CONCLUSIÓN Y BIBLIOGRAFÍA ====================
    private JComponent buildClosingPanel() {
        JPanel page = createPageShell(
                "Conclusión General y Referencias Bibliográficas",
                "Síntesis de los aprendizajes clave sobre estructuras dinámicas y respaldo académico bajo normas APA 7.ª edición.");

        ScrollablePanel stack = new ScrollablePanel();
        stack.setOpaque(false);
        stack.setLayout(new BoxLayout(stack, BoxLayout.Y_AXIS));
        stack.setBorder(new EmptyBorder(6, 4, 12, 4));

        JPanel pillarsRow = new JPanel(new GridLayout(1, 4, 12, 0));
        pillarsRow.setOpaque(false);
        pillarsRow.add(createMiniPillCard("1. Elasticidad en Memoria",
                "Las estructuras dinámicas eliminan el límite rígido de los arreglos, adaptando el consumo de RAM al crecimiento real del problema.",
                INDIGO, INDIGO_SOFT));
        pillarsRow.add(createMiniPillCard("2. Control de Flujo (LIFO/FIFO)",
                "Pilas y colas disciplinan el orden de procesamiento en compiladores, sistemas operativos, historiales y atención de solicitudes.",
                EMERALD, EMERALD_SOFT));
        pillarsRow.add(createMiniPillCard("3. Escalabilidad Logarítmica",
                "La búsqueda binaria y los árboles balanceados reducen millones de comparaciones a unas pocas decenas de pasos en O(log n).",
                AMBER, AMBER_SOFT));
        pillarsRow.add(createMiniPillCard("4. Conectividad en Redes",
                "Los grafos permiten modelar y recorrer sistemas interconectados del mundo real como rutas GPS, redes sociales y topologías.",
                SKY, SKY_SOFT));
        stack.add(pillarsRow);
        stack.add(Box.createVerticalStrut(14));

        stack.add(createSlideCard("Conclusión General del Análisis",
                "El dominio de las estructuras de datos dinámicas constituye uno de los pilares de la ingeniería de software moderna. "
                        + "A través de este recorrido teórico y práctico se comprobó que no existe una única estructura perfecta para todos los escenarios: "
                        + "mientras los arreglos ordenados destacan por su acceso directo y eficiencia en búsqueda binaria, las listas enlazadas, pilas, colas, árboles y grafos "
                        + "aportan la flexibilidad estructural necesaria para resolver problemas reales con alta eficiencia temporal y espacial.",
                EMERALD, EMERALD_SOFT));
        stack.add(Box.createVerticalStrut(14));

        RoundedPanel bibCard = new RoundedPanel(20, CARD_BG, BORDER_SOFT);
        bibCard.setLayout(new BorderLayout(10, 12));
        bibCard.setBorder(new EmptyBorder(16, 20, 18, 20));
        bibCard.add(createSectionHeader("Referencias Bibliográficas (Normas APA 7.ª Edición)", INDIGO, INDIGO_SOFT), BorderLayout.NORTH);

        JLabel refsHtml = createHtmlLabel(
                "<div style='line-height:1.6; font-size:13px;'>"
                        + "• Cormen, T. H., Leiserson, C. E., Rivest, R. L., &amp; Stein, C. (2022). <i>Introduction to algorithms</i> (4.ª ed.). MIT Press.<br><br>"
                        + "• Fritelli, V., Guzmán, A., &amp; Tymoschuk, J. (2020). <i>Algoritmos y estructuras de datos</i> (2.ª ed.). Jorge Sarmiento Editor.<br><br>"
                        + "• Joyanes Aguilar, L. (2020). <i>Fundamentos de programación: Algoritmos, estructura de datos y objetos</i> (5.ª ed.). McGraw-Hill Interamericana.<br><br>"
                        + "• Weiss, M. A. (2013). <i>Estructuras de datos en Java</i> (4.ª ed.). Pearson Educación."
                        + "</div>");
        bibCard.add(refsHtml, BorderLayout.CENTER);
        stack.add(bibCard);

        page.add(wrapVerticalScroll(stack), BorderLayout.CENTER);
        return page;
    }

    // ==================== VALIDACIÓN DEFENSIVA DE ENTRADAS ====================
    private Integer parseValidInt(JTextField field, String moduleName) {
        String raw = field.getText().trim();
        if (raw.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "El campo numérico en '" + moduleName + "' está vacío.\nPor favor ingresa un número entero válido (ej. 15, -4, 42).",
                    "Entrada Vacía", JOptionPane.WARNING_MESSAGE);
            field.requestFocusInWindow();
            return null;
        }
        try {
            int value = Integer.parseInt(raw);
            if (value < -99999 || value > 999999) {
                JOptionPane.showMessageDialog(this,
                        "El valor '" + raw + "' excede el rango permitido (-99999 a 999999) para su correcta visualización en los nodos.",
                        "Valor Fuera de Rango", JOptionPane.WARNING_MESSAGE);
                field.selectAll();
                field.requestFocusInWindow();
                return null;
            }
            return value;
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Dato inválido: '" + raw + "'.\nEl módulo '" + moduleName + "' únicamente acepta números enteros (sin letras, espacios ni decimales).",
                    "Error de Tipo de Dato", JOptionPane.ERROR_MESSAGE);
            field.selectAll();
            field.requestFocusInWindow();
            return null;
        }
    }

    private String parseValidText(JTextField field, String moduleName, int maxLength) {
        String raw = field.getText().trim();
        if (raw.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "El campo de texto en '" + moduleName + "' no puede estar vacío.\nEscribe una etiqueta válida antes de insertar el nodo.",
                    "Campo Vacío", JOptionPane.WARNING_MESSAGE);
            field.requestFocusInWindow();
            return null;
        }
        if (raw.length() > maxLength) {
            JOptionPane.showMessageDialog(this,
                    "El texto '" + raw + "' tiene " + raw.length() + " caracteres (máximo permitido: " + maxLength + ")\npara mantener la legibilidad dentro del nodo gráfico.",
                    "Longitud Excedida", JOptionPane.WARNING_MESSAGE);
            field.selectAll();
            field.requestFocusInWindow();
            return null;
        }
        return raw;
    }

    // ==================== UTILIDADES DE DISEÑO, TABLAS MULTILÍNEA Y SCROLL ====================
    private void applyMultiLineTableStyle(JTable table, Color accent, Color headerBg, int rowHeight, int headerHeight, int[] colWidths) {
        table.setRowHeight(rowHeight);
        table.setFont(FONT_SMALL);
        table.setForeground(TEXT_PRIMARY);
        table.setGridColor(BORDER_SOFT);
        table.setShowGrid(true);
        table.setEnabled(false);

        TableCellRenderer bodyRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tbl, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(tbl, value, isSelected, hasFocus, row, column);
                lbl.setText("<html><div style='padding:2px 4px; line-height:1.25;'>" + (value != null ? value : "") + "</div></html>");
                lbl.setVerticalAlignment(SwingConstants.CENTER);
                lbl.setBackground(row % 2 == 0 ? Color.WHITE : new Color(249, 251, 255));
                lbl.setForeground(TEXT_PRIMARY);
                lbl.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 1, BORDER_SOFT));
                return lbl;
            }
        };

        TableCellRenderer headerRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tbl, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(tbl, value, isSelected, hasFocus, row, column);
                lbl.setText("<html><div style='text-align:center; padding:2px 4px; line-height:1.2;'><b>" + (value != null ? value : "") + "</b></div></html>");
                lbl.setHorizontalAlignment(SwingConstants.CENTER);
                lbl.setVerticalAlignment(SwingConstants.CENTER);
                lbl.setBackground(headerBg);
                lbl.setForeground(accent);
                lbl.setOpaque(true);
                lbl.setBorder(BorderFactory.createMatteBorder(1, 0, 1, 1, BORDER_SOFT));
                return lbl;
            }
        };

        TableColumnModel cm = table.getColumnModel();
        for (int i = 0; i < cm.getColumnCount(); i++) {
            cm.getColumn(i).setCellRenderer(bodyRenderer);
            cm.getColumn(i).setHeaderRenderer(headerRenderer);
            if (colWidths != null && i < colWidths.length) {
                cm.getColumn(i).setPreferredWidth(colWidths[i]);
            }
        }
        table.getTableHeader().setPreferredSize(new Dimension(0, headerHeight));
        table.getTableHeader().setReorderingAllowed(false);
    }

    static class ScrollablePanel extends JPanel implements Scrollable {
        @Override
        public Dimension getPreferredScrollableViewportSize() {
            return getPreferredSize();
        }
        @Override
        public int getScrollableUnitIncrement(Rectangle visibleRect, int orientation, int direction) {
            return 16;
        }
        @Override
        public int getScrollableBlockIncrement(Rectangle visibleRect, int orientation, int direction) {
            return 64;
        }
        @Override
        public boolean getScrollableTracksViewportWidth() {
            return true;
        }
        @Override
        public boolean getScrollableTracksViewportHeight() {
            return false;
        }
    }

    private JScrollPane wrapVerticalScroll(JComponent comp) {
        JScrollPane scroll = new JScrollPane(comp,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.setBackground(BG_MAIN);
        scroll.getViewport().setBackground(BG_MAIN);
        return scroll;
    }

    private JScrollPane createHorizontalCanvasScroll(JComponent canvas, int height) {
        JScrollPane scroll = new JScrollPane(canvas,
                JScrollPane.VERTICAL_SCROLLBAR_NEVER,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(CARD_BG);
        scroll.getHorizontalScrollBar().setUnitIncrement(18);
        scroll.setPreferredSize(new Dimension(0, height));
        return scroll;
    }

    private JPanel createPageShell(String titleText, String subtitleText) {
        JPanel shell = new JPanel(new BorderLayout(0, 12));
        shell.setBackground(BG_MAIN);
        shell.setBorder(new EmptyBorder(18, 22, 18, 22));

        RoundedPanel headerBanner = new RoundedPanel(18, CARD_BG, BORDER_SOFT);
        headerBanner.setLayout(new BorderLayout(0, 4));
        headerBanner.setBorder(new EmptyBorder(12, 18, 12, 18));

        JLabel title = new JLabel("<html><b>" + titleText + "</b></html>");
        title.setFont(FONT_TITLE);
        title.setForeground(TEXT_PRIMARY);

        JLabel sub = new JLabel("<html>" + subtitleText + "</html>");
        sub.setFont(FONT_BODY);
        sub.setForeground(TEXT_SECONDARY);

        headerBanner.add(title, BorderLayout.NORTH);
        headerBanner.add(sub, BorderLayout.SOUTH);

        shell.add(headerBanner, BorderLayout.NORTH);
        return shell;
    }

    private JComponent createSectionHeader(String text, Color accent, Color softBg) {
        RoundedPanel bar = new RoundedPanel(12, softBg, null);
        bar.setLayout(new BorderLayout(10, 0));
        bar.setBorder(new EmptyBorder(7, 12, 7, 12));

        VectorIconBadge icon = new VectorIconBadge(accent);
        JLabel lbl = new JLabel("<html><b>" + text + "</b></html>");
        lbl.setFont(FONT_SUBTITLE);
        lbl.setForeground(accent);

        bar.add(icon, BorderLayout.WEST);
        bar.add(lbl, BorderLayout.CENTER);
        return bar;
    }

    private RoundedPanel createSlideCard(String boldTitle, String htmlBody, Color accent, Color softBg) {
        RoundedPanel card = new RoundedPanel(20, CARD_BG, BORDER_SOFT);
        card.setLayout(new BorderLayout(0, 7));
        card.setBorder(new EmptyBorder(12, 16, 13, 16));

        card.add(createSectionHeader(boldTitle, accent, softBg), BorderLayout.NORTH);
        card.add(createHtmlLabel(htmlBody), BorderLayout.CENTER);
        return card;
    }

    private RoundedPanel createMiniPillCard(String boldTitle, String desc, Color accent, Color softBg) {
        RoundedPanel card = new RoundedPanel(16, softBg, accent);
        card.setLayout(new BorderLayout(0, 6));
        card.setBorder(new EmptyBorder(12, 12, 12, 12));

        JLabel t = new JLabel("<html><b>" + boldTitle + "</b></html>");
        t.setFont(FONT_BODY_BOLD);
        t.setForeground(accent);

        JLabel d = createHtmlLabel(desc);
        d.setFont(FONT_SMALL);

        card.add(t, BorderLayout.NORTH);
        card.add(d, BorderLayout.CENTER);
        return card;
    }

    private JLabel createHtmlLabel(String htmlContent) {
        JLabel lbl = new JLabel("<html><div style='line-height:1.35;'>" + htmlContent + "</div></html>");
        lbl.setFont(FONT_BODY);
        lbl.setForeground(TEXT_PRIMARY);
        lbl.setVerticalAlignment(SwingConstants.TOP);
        return lbl;
    }

    private JTextArea createLogArea(String initial) {
        JTextArea area = new JTextArea(initial, 3, 20);
        area.setFont(FONT_CODE);
        area.setForeground(TEXT_PRIMARY);
        area.setBackground(new Color(248, 250, 252));
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_SOFT, 1),
                new EmptyBorder(8, 12, 8, 12)));
        return area;
    }

    // ==================== COMPONENTES VISUALES ====================
    static class VectorIconBadge extends JComponent {
        private final Color color;

        VectorIconBadge(Color color) {
            this.color = color;
            setPreferredSize(new Dimension(16, 16));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.fill(new RoundRectangle2D.Double(1, 2, 12, 12, 5, 5));
            g2.setColor(Color.WHITE);
            g2.fillOval(5, 6, 4, 4);
            g2.dispose();
        }
    }

    static class RoundedPanel extends JPanel {
        private final int radius;
        private final Color bg;
        private final Color border;

        RoundedPanel(int radius, Color bg, Color border) {
            this.radius = radius;
            this.bg = bg;
            this.border = border;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(bg);
            g2.fill(new RoundRectangle2D.Double(0, 0, getWidth() - 1, getHeight() - 1, radius, radius));
            if (border != null) {
                g2.setColor(border);
                g2.setStroke(new BasicStroke(1.3f));
                g2.draw(new RoundRectangle2D.Double(0, 0, getWidth() - 1, getHeight() - 1, radius, radius));
            }
            g2.dispose();
            super.paintComponent(g);
        }
    }

    static class RoundedButton extends JButton {
        private final Color baseColor;
        private boolean hover = false;

        RoundedButton(String text, Color baseColor) {
            super(text);
            this.baseColor = baseColor;
            setFont(FONT_SMALL_BOLD);
            setForeground(Color.WHITE);
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setBorder(new EmptyBorder(7, 13, 7, 13));
            addMouseListener(new MouseAdapter() {
                @Override public void mouseEntered(MouseEvent e) { hover = true; repaint(); }
                @Override public void mouseExited(MouseEvent e) { hover = false; repaint(); }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(hover ? baseColor.darker() : baseColor);
            g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 14, 14));
            g2.dispose();
            super.paintComponent(g);
        }
    }

    static class NavButton extends JButton {
        private final Color dotColor;
        private boolean selected = false;
        private boolean hover = false;

        NavButton(String text, Color dotColor) {
            super("   " + text);
            this.dotColor = dotColor;
            setFont(FONT_BODY_BOLD);
            setHorizontalAlignment(SwingConstants.LEFT);
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
            setBorder(new EmptyBorder(8, 14, 8, 12));
            addMouseListener(new MouseAdapter() {
                @Override public void mouseEntered(MouseEvent e) { hover = true; repaint(); }
                @Override public void mouseExited(MouseEvent e) { hover = false; repaint(); }
            });
        }

        @Override
        public void setSelected(boolean selected) {
            this.selected = selected;
            setForeground(selected ? Color.WHITE : new Color(203, 213, 225));
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            if (selected) {
                g2.setColor(INDIGO);
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 14, 14));
            } else if (hover) {
                g2.setColor(new Color(45, 58, 82));
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 14, 14));
            }
            g2.setColor(selected ? Color.WHITE : dotColor);
            g2.fillOval(12, (getHeight() - 8) / 2, 8, 8);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // ==================== LIENZOS GRÁFICOS DE LOS MÓDULOS ====================

    // 1. Taxonomía General
    static class TaxonomyCanvas extends JPanel {
        TaxonomyCanvas() { setOpaque(false); }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int rootW = 280, rootH = 38;
            int rootX = (w - rootW) / 2, rootY = 6;

            drawNodeBox(g2, rootX, rootY, rootW, rootH, INDIGO, INDIGO, true, "ESTRUCTURAS DE DATOS");

            int leftX = w / 4 - 135, rightX = (3 * w) / 4 - 165, branchY = 72;
            drawLink(g2, rootX + rootW / 2, rootY + rootH, leftX + 135, branchY, SKY);
            drawLink(g2, rootX + rootW / 2, rootY + rootH, rightX + 165, branchY, EMERALD);

            drawNodeBox(g2, leftX, branchY, 270, 38, SKY_SOFT, SKY, false, "ESTÁTICAS (Capacidad Fija)");
            drawNodeBox(g2, rightX, branchY, 330, 38, EMERALD_SOFT, EMERALD, false, "DINÁMICAS (Capacidad Variable)");

            drawLink(g2, leftX + 135, branchY + 38, leftX + 135, 138, SKY);
            drawNodeBox(g2, leftX + 10, 138, 250, 92, Color.WHITE, SKY, false,
                    "Arreglos y Matrices\n• Celdas contiguas en RAM\n• Acceso por índice O(1)");

            int linX = rightX - 55, nonLinX = rightX + 185, subY = 138;
            drawLink(g2, rightX + 165, branchY + 38, linX + 105, subY, EMERALD);
            drawLink(g2, rightX + 165, branchY + 38, nonLinX + 105, subY, AMBER);

            drawNodeBox(g2, linX, subY, 210, 96, Color.WHITE, EMERALD, false,
                    "Lineales (Secuenciales)\n• Listas (Simple, Doble, Circular)\n• Pilas (LIFO) y Colas (FIFO)");
            drawNodeBox(g2, nonLinX, subY, 210, 96, Color.WHITE, AMBER, false,
                    "No Lineales (Jerárquicas)\n• Árboles Binarios (ABB / AVL)\n• Grafos y Redes");

            g2.dispose();
        }

        private void drawNodeBox(Graphics2D g2, int x, int y, int w, int h, Color fill, Color border, boolean whiteTxt, String text) {
            g2.setColor(fill);
            g2.fill(new RoundRectangle2D.Double(x, y, w, h, 16, 16));
            g2.setStroke(new BasicStroke(1.8f));
            g2.setColor(border);
            g2.draw(new RoundRectangle2D.Double(x, y, w, h, 16, 16));

            String[] lines = text.split("\n");
            int lineH = 18;
            int startY = y + (h - lines.length * lineH) / 2 + 13;
            for (int i = 0; i < lines.length; i++) {
                g2.setFont(i == 0 ? FONT_BODY_BOLD : FONT_SMALL);
                g2.setColor(whiteTxt ? Color.WHITE : (i == 0 ? border.darker() : TEXT_PRIMARY));
                FontMetrics fm = g2.getFontMetrics();
                int tx = x + (w - fm.stringWidth(lines[i])) / 2;
                g2.drawString(lines[i], tx, startY + i * lineH);
            }
        }

        private void drawLink(Graphics2D g2, int x1, int y1, int x2, int y2, Color c) {
            g2.setColor(c);
            g2.setStroke(new BasicStroke(2f));
            g2.drawLine(x1, y1, x2, y2);
        }
    }

    // 2. Diagrama Visual Memoria Stack vs Heap
    static class MemoryLayoutCanvas extends JPanel {
        MemoryLayoutCanvas() {
            setOpaque(false);
            setPreferredSize(new Dimension(0, 198));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int half = w / 2 - 10;

            // Bloque Izquierdo: Memoria Estática
            g2.setColor(SKY_SOFT);
            g2.fill(new RoundRectangle2D.Double(0, 4, half, 186, 16, 16));
            g2.setColor(SKY);
            g2.setStroke(new BasicStroke(1.6f));
            g2.draw(new RoundRectangle2D.Double(0, 4, half, 186, 16, 16));
            g2.setFont(FONT_BODY_BOLD);
            g2.drawString("Memoria Estática (Bloque Contiguo en RAM)", 16, 28);

            int cellW = Math.min(88, Math.max(46, (half - 44) / 4));
            String[] addrs = {"0x100", "0x104", "0x108", "0x10C"};
            for (int i = 0; i < 4; i++) {
                int cx = 20 + i * cellW;
                g2.setFont(new Font("Consolas", Font.PLAIN, 11));
                g2.setColor(TEXT_SECONDARY);
                g2.drawString(addrs[i], cx + 10, 56);

                g2.setColor(Color.WHITE);
                g2.fillRect(cx, 62, cellW, 48);
                g2.setColor(SKY);
                g2.drawRect(cx, 62, cellW, 48);
                g2.setFont(FONT_SMALL_BOLD);
                g2.drawString("Pos [" + i + "]", cx + 10, 91);
            }
            g2.setFont(FONT_SMALL);
            g2.setColor(TEXT_SECONDARY);
            g2.drawString("• Direcciones consecutivas (+4 bytes) sin punteros adicionales.", 18, 138);
            g2.drawString("• Capacidad fija: no puede crecer más allá de Pos [3].", 18, 158);

            // Bloque Derecho: Memoria Dinámica
            int rx = half + 16;
            g2.setColor(EMERALD_SOFT);
            g2.fill(new RoundRectangle2D.Double(rx, 4, half, 186, 16, 16));
            g2.setColor(EMERALD);
            g2.draw(new RoundRectangle2D.Double(rx, 4, half, 186, 16, 16));
            g2.setFont(FONT_BODY_BOLD);
            g2.drawString("Memoria Dinámica (Nodos Dispersos en Heap + Punteros)", rx + 16, 28);

            int colSpan = Math.max(95, (half - 120) / 2);
            int[][] pos = {
                    {rx + 22, 54},
                    {rx + 22 + colSpan, 98},
                    {rx + 22 + colSpan * 2, 54}
            };
            String[] heapAddrs = {"0x1A4", "0x7F2", "0x3C8"};
            for (int i = 0; i < pos.length; i++) {
                g2.setFont(new Font("Consolas", Font.PLAIN, 11));
                g2.setColor(TEXT_SECONDARY);
                g2.drawString(heapAddrs[i], pos[i][0] + 18, pos[i][1] - 5);

                g2.setColor(Color.WHITE);
                g2.fill(new RoundRectangle2D.Double(pos[i][0], pos[i][1], 84, 34, 12, 12));
                g2.setColor(EMERALD);
                g2.draw(new RoundRectangle2D.Double(pos[i][0], pos[i][1], 84, 34, 12, 12));
                g2.setFont(FONT_SMALL_BOLD);
                g2.drawString("Nodo " + (i + 1), pos[i][0] + 16, pos[i][1] + 22);

                if (i < pos.length - 1) {
                    drawArrow(g2, pos[i][0] + 84, pos[i][1] + 17, pos[i + 1][0] - 2, pos[i + 1][1] + 17, EMERALD);
                }
            }
            g2.setFont(FONT_SMALL);
            g2.setColor(TEXT_SECONDARY);
            g2.drawString("• Cada nodo guarda su dato + referencia a la siguiente dirección.", rx + 18, 158);

            g2.dispose();
        }

        private void drawArrow(Graphics2D g2, int x1, int y1, int x2, int y2, Color c) {
            g2.setColor(c);
            g2.setStroke(new BasicStroke(2f));
            g2.drawLine(x1, y1, x2, y2);
            double angle = Math.atan2(y2 - y1, x2 - x1);
            int s = 7;
            g2.fillPolygon(
                    new int[]{x2, (int) (x2 - s * Math.cos(angle - Math.PI / 6)), (int) (x2 - s * Math.cos(angle + Math.PI / 6))},
                    new int[]{y2, (int) (y2 - s * Math.sin(angle - Math.PI / 6)), (int) (y2 - s * Math.sin(angle + Math.PI / 6))}, 3);
        }
    }

    // 3. Gráfico Comparativo Big-O
    static class BigOChartCanvas extends JPanel {
        BigOChartCanvas() {
            setOpaque(false);
            setPreferredSize(new Dimension(0, 198));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(new Color(248, 250, 252));
            g2.fill(new RoundRectangle2D.Double(0, 0, getWidth() - 1, getHeight() - 1, 16, 16));
            g2.setColor(BORDER_SOFT);
            g2.draw(new RoundRectangle2D.Double(0, 0, getWidth() - 1, getHeight() - 1, 16, 16));

            g2.setFont(FONT_SMALL_BOLD);
            g2.setColor(TEXT_PRIMARY);
            g2.drawString("Escala Visual de Operaciones (para n = 1,000 elementos)", 14, 24);

            String[] labels = {"O(1) Constante", "O(log n) Logarítmica", "O(n) Lineal", "O(n²) Cuadrática"};
            int[] widths = {28, 65, 190, 310};
            Color[] colors = {EMERALD, SKY, AMBER, ROSE};
            String[] notes = {"1 paso", "~10 pasos", "1,000 pasos", "1,000,000 pasos"};

            int maxAvail = Math.max(80, getWidth() - 270);
            for (int i = 0; i < labels.length; i++) {
                int y = 44 + i * 36;
                g2.setFont(FONT_SMALL_BOLD);
                g2.setColor(TEXT_PRIMARY);
                g2.drawString(labels[i], 14, y + 14);

                int barW = Math.min(maxAvail, (widths[i] * maxAvail) / 310);
                g2.setColor(colors[i]);
                g2.fill(new RoundRectangle2D.Double(148, y, Math.max(16, barW), 18, 9, 9));

                g2.setFont(FONT_SMALL);
                g2.setColor(TEXT_SECONDARY);
                g2.drawString(notes[i], 154 + Math.max(16, barW), y + 14);
            }
            g2.dispose();
        }
    }

    // 4. Lista Enlazada Simple
    static class SimpleListCanvas extends JPanel {
        private final List<Integer> nodes = new ArrayList<>(Arrays.asList(10, 20, 30, 40));
        private int highlighted = -1;

        SimpleListCanvas() {
            setOpaque(false);
        }

        @Override
        public Dimension getPreferredSize() {
            int width = 24 + (nodes.size() + 1) * 152 + 60;
            return new Dimension(Math.max(820, width), 195);
        }

        void addFirst(int v) { nodes.add(0, v); highlighted = 0; revalidate(); repaint(); }
        void addLast(int v) { nodes.add(v); highlighted = nodes.size() - 1; revalidate(); repaint(); }
        Integer removeLast() {
            if (nodes.isEmpty()) return null;
            highlighted = -1;
            Integer r = nodes.remove(nodes.size() - 1);
            revalidate();
            repaint();
            return r;
        }
        void resetDefault() {
            nodes.clear();
            nodes.addAll(Arrays.asList(10, 20, 30, 40));
            highlighted = -1;
            revalidate();
            repaint();
        }

        void animateTraversal(JLabel status) {
            if (nodes.isEmpty()) return;
            javax.swing.Timer timer = new javax.swing.Timer(550, null);
            final int[] idx = {0};
            timer.addActionListener(e -> {
                if (idx[0] < nodes.size()) {
                    highlighted = idx[0];
                    status.setText("Visitando nodo " + (idx[0] + 1) + " -> dato = " + nodes.get(idx[0]) + " | avanzando por puntero next...");
                    repaint();
                    idx[0]++;
                } else {
                    highlighted = -1;
                    status.setText("Recorrido completado: puntero next == NULL.");
                    repaint();
                    timer.stop();
                }
            });
            timer.start();
        }

        void animateSearch(int target, JLabel status) {
            if (nodes.isEmpty()) return;
            javax.swing.Timer timer = new javax.swing.Timer(550, null);
            final int[] idx = {0};
            timer.addActionListener(e -> {
                if (idx[0] < nodes.size()) {
                    highlighted = idx[0];
                    repaint();
                    if (nodes.get(idx[0]) == target) {
                        status.setText("¡Valor " + target + " encontrado en el nodo " + (idx[0] + 1) + " tras " + (idx[0] + 1) + " comparaciones!");
                        timer.stop();
                        return;
                    }
                    status.setText("Buscando " + target + ": nodo " + (idx[0] + 1) + " contiene " + nodes.get(idx[0]) + " (no coincide)...");
                    idx[0]++;
                } else {
                    highlighted = -1;
                    status.setText("El valor " + target + " no existe en la lista (se llegó a NULL).");
                    repaint();
                    timer.stop();
                }
            });
            timer.start();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int startX = 24, y = 80, nodeW = 110, nodeH = 54, gap = 42;

            g2.setColor(EMERALD);
            g2.fill(new RoundRectangle2D.Double(startX, 12, 72, 28, 12, 12));
            g2.setColor(Color.WHITE);
            g2.setFont(FONT_BODY_BOLD);
            g2.drawString("HEAD", startX + 16, 31);
            drawArrow(g2, startX + 36, 40, startX + 36, y - 4, EMERALD);

            for (int i = 0; i < nodes.size(); i++) {
                int x = startX + i * (nodeW + gap);
                boolean active = (i == highlighted);

                g2.setColor(active ? EMERALD_SOFT : INDIGO_SOFT);
                g2.fill(new RoundRectangle2D.Double(x, y, nodeW, nodeH, 16, 16));
                g2.setColor(active ? EMERALD : INDIGO);
                g2.setStroke(new BasicStroke(2f));
                g2.draw(new RoundRectangle2D.Double(x, y, nodeW, nodeH, 16, 16));

                int splitX = x + 62;
                g2.drawLine(splitX, y, splitX, y + nodeH);

                String valStr = String.valueOf(nodes.get(i));
                g2.setFont(new Font("Segoe UI", Font.BOLD, valStr.length() > 4 ? 13 : 16));
                g2.setColor(TEXT_PRIMARY);
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(valStr, x + (62 - fm.stringWidth(valStr)) / 2, y + 33);

                g2.setFont(FONT_SMALL);
                g2.setColor(TEXT_SECONDARY);
                g2.drawString("dato", x + 18, y - 6);
                g2.drawString("next", splitX + 10, y - 6);

                g2.setColor(INDIGO);
                g2.fillOval(splitX + 18, y + 22, 10, 10);
                drawArrow(g2, splitX + 28, y + 27, x + nodeW + gap - 4, y + 27, INDIGO);
            }

            int nullX = startX + nodes.size() * (nodeW + gap);
            g2.setColor(ROSE_SOFT);
            g2.fill(new RoundRectangle2D.Double(nullX, y + 7, 66, 40, 14, 14));
            g2.setColor(ROSE);
            g2.draw(new RoundRectangle2D.Double(nullX, y + 7, 66, 40, 14, 14));
            g2.setFont(FONT_BODY_BOLD);
            g2.drawString("NULL", nullX + 15, y + 32);

            g2.dispose();
        }

        private void drawArrow(Graphics2D g2, int x1, int y1, int x2, int y2, Color c) {
            g2.setColor(c);
            g2.setStroke(new BasicStroke(2f));
            g2.drawLine(x1, y1, x2, y2);
            double angle = Math.atan2(y2 - y1, x2 - x1);
            int s = 8;
            g2.fillPolygon(
                    new int[]{x2, (int) (x2 - s * Math.cos(angle - Math.PI / 6)), (int) (x2 - s * Math.cos(angle + Math.PI / 6))},
                    new int[]{y2, (int) (y2 - s * Math.sin(angle - Math.PI / 6)), (int) (y2 - s * Math.sin(angle + Math.PI / 6))}, 3);
        }
    }

    // 5. Lista Doblemente Enlazada
    static class DoublyListCanvas extends JPanel {
        private final List<String> pages = new ArrayList<>(Arrays.asList("Inicio", "Campus", "Biblioteca", "Aula Virtual"));
        private int current = 1;

        DoublyListCanvas() {
            setOpaque(false);
        }

        @Override
        public Dimension getPreferredSize() {
            int width = pages.size() * 192 + 180;
            return new Dimension(Math.max(880, width), 195);
        }

        void resetDefault() {
            pages.clear();
            pages.addAll(Arrays.asList("Inicio", "Campus", "Biblioteca", "Aula Virtual"));
            current = 1;
            revalidate();
            repaint();
        }

        String movePrev() {
            if (current > 0) {
                current--;
                repaint();
                return "Retrocediendo con puntero prev -> Nodo activo: [" + pages.get(current) + "].";
            }
            return "Ya estás en HEAD ([" + pages.get(0) + "].prev == NULL).";
        }

        String moveNext() {
            if (current < pages.size() - 1) {
                current++;
                repaint();
                return "Avanzando con puntero next -> Nodo activo: [" + pages.get(current) + "].";
            }
            return "Ya estás en TAIL ([" + pages.get(pages.size() - 1) + "].next == NULL).";
        }

        String insertAfterCurrent(String name) {
            pages.add(current + 1, name);
            current++;
            revalidate();
            repaint();
            return "Insertado [" + name + "]: se actualizaron 4 enlaces (prev y next de nodos vecinos).";
        }

        String deleteCurrent() {
            if (pages.size() <= 1) return "Debe permanecer al menos un nodo en la lista.";
            String removed = pages.remove(current);
            current = Math.min(current, pages.size() - 1);
            revalidate();
            repaint();
            return "Eliminado [" + removed + "]: el nodo anterior y el posterior se enlazaron directamente.";
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int nodeW = 146, nodeH = 60, gap = 46;
            int startX = 95;
            int y = 72;

            g2.setColor(ROSE_SOFT);
            g2.fill(new RoundRectangle2D.Double(startX - 74, y + 12, 52, 36, 12, 12));
            g2.setColor(ROSE);
            g2.draw(new RoundRectangle2D.Double(startX - 74, y + 12, 52, 36, 12, 12));
            g2.setFont(FONT_SMALL_BOLD);
            g2.drawString("NULL", startX - 64, y + 34);
            drawArrow(g2, startX, y + 30, startX - 22, y + 30, AMBER);

            for (int i = 0; i < pages.size(); i++) {
                int x = startX + i * (nodeW + gap);
                boolean active = (i == current);

                g2.setColor(active ? SKY_SOFT : INDIGO_SOFT);
                g2.fill(new RoundRectangle2D.Double(x, y, nodeW, nodeH, 16, 16));
                g2.setColor(active ? SKY : INDIGO);
                g2.setStroke(new BasicStroke(2f));
                g2.draw(new RoundRectangle2D.Double(x, y, nodeW, nodeH, 16, 16));

                g2.drawLine(x + 30, y, x + 30, y + nodeH);
                g2.drawLine(x + nodeW - 30, y, x + nodeW - 30, y + nodeH);

                g2.setFont(FONT_SMALL);
                g2.setColor(TEXT_SECONDARY);
                g2.drawString("prev", x + 4, y + 34);
                g2.drawString("next", x + nodeW - 27, y + 34);

                g2.setFont(FONT_SMALL_BOLD);
                g2.setColor(TEXT_PRIMARY);
                FontMetrics fm = g2.getFontMetrics();
                String label = pages.get(i);
                g2.drawString(label, x + 30 + (nodeW - 60 - fm.stringWidth(label)) / 2, y + 34);

                if (active) {
                    g2.setColor(SKY);
                    g2.drawString("PUNTERO ACTUAL", x + 18, y - 10);
                }

                if (i < pages.size() - 1) {
                    int nx = x + nodeW + gap;
                    drawArrow(g2, x + nodeW, y + 20, nx, y + 20, SKY);
                    drawArrow(g2, nx, y + 42, x + nodeW, y + 42, AMBER);
                }
            }

            int endX = startX + (pages.size() - 1) * (nodeW + gap) + nodeW;
            drawArrow(g2, endX, y + 30, endX + 22, y + 30, SKY);
            g2.setColor(ROSE_SOFT);
            g2.fill(new RoundRectangle2D.Double(endX + 22, y + 12, 52, 36, 12, 12));
            g2.setColor(ROSE);
            g2.draw(new RoundRectangle2D.Double(endX + 22, y + 12, 52, 36, 12, 12));
            g2.setFont(FONT_SMALL_BOLD);
            g2.drawString("NULL", endX + 32, y + 34);

            g2.dispose();
        }

        private void drawArrow(Graphics2D g2, int x1, int y1, int x2, int y2, Color c) {
            g2.setColor(c);
            g2.setStroke(new BasicStroke(2f));
            g2.drawLine(x1, y1, x2, y2);
            double a = Math.atan2(y2 - y1, x2 - x1);
            int s = 7;
            g2.fillPolygon(
                    new int[]{x2, (int) (x2 - s * Math.cos(a - Math.PI / 6)), (int) (x2 - s * Math.cos(a + Math.PI / 6))},
                    new int[]{y2, (int) (y2 - s * Math.sin(a - Math.PI / 6)), (int) (y2 - s * Math.sin(a + Math.PI / 6))}, 3);
        }
    }

    // 6. Lista Circular
    static class CircularListCanvas extends JPanel {
        private final List<String> items = new ArrayList<>(Arrays.asList("Diapositiva 1", "Diapositiva 2", "Diapositiva 3", "Diapositiva 4"));
        private int currentIndex = 0;

        CircularListCanvas() {
            setOpaque(false);
        }

        int getCount() { return items.size(); }

        @Override
        public Dimension getPreferredSize() {
            int width = 48 + items.size() * 190;
            return new Dimension(Math.max(840, width), 195);
        }

        String advanceTurn() {
            currentIndex = (currentIndex + 1) % items.size();
            repaint();
            return items.get(currentIndex);
        }

        void addNode(String label) {
            items.add(label);
            revalidate();
            repaint();
        }

        void reset() {
            items.clear();
            items.addAll(Arrays.asList("Diapositiva 1", "Diapositiva 2", "Diapositiva 3", "Diapositiva 4"));
            currentIndex = 0;
            revalidate();
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int boxW = 152, boxH = 52, gap = 38;
            int startX = 28;
            int y = 42;

            for (int i = 0; i < items.size(); i++) {
                int x = startX + i * (boxW + gap);
                boolean active = (i == currentIndex);

                g2.setColor(active ? EMERALD_SOFT : INDIGO_SOFT);
                g2.fill(new RoundRectangle2D.Double(x, y, boxW, boxH, 16, 16));
                g2.setColor(active ? EMERALD : INDIGO);
                g2.setStroke(new BasicStroke(2f));
                g2.draw(new RoundRectangle2D.Double(x, y, boxW, boxH, 16, 16));

                g2.setFont(FONT_BODY_BOLD);
                g2.setColor(TEXT_PRIMARY);
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(items.get(i), x + (boxW - fm.stringWidth(items.get(i))) / 2, y + 31);

                if (i == 0) {
                    g2.setFont(FONT_SMALL_BOLD);
                    g2.setColor(EMERALD);
                    g2.drawString("HEAD", x + 56, y - 8);
                }
                if (i == items.size() - 1) {
                    g2.setFont(FONT_SMALL_BOLD);
                    g2.setColor(AMBER);
                    g2.drawString("TAIL", x + 58, y - 8);
                }

                if (i < items.size() - 1) {
                    g2.setColor(INDIGO);
                    g2.drawLine(x + boxW, y + boxH / 2, x + boxW + gap, y + boxH / 2);
                    g2.fillPolygon(new int[]{x + boxW + gap, x + boxW + gap - 8, x + boxW + gap - 8},
                            new int[]{y + boxH / 2, y + boxH / 2 - 5, y + boxH / 2 + 5}, 3);
                }
            }

            int lastCenterX = startX + (items.size() - 1) * (boxW + gap) + boxW / 2;
            int firstCenterX = startX + boxW / 2;
            int bottomY = y + boxH + 40;

            g2.setColor(AMBER);
            g2.setStroke(new BasicStroke(2.2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.drawLine(lastCenterX, y + boxH, lastCenterX, bottomY);
            g2.drawLine(lastCenterX, bottomY, firstCenterX, bottomY);
            g2.drawLine(firstCenterX, bottomY, firstCenterX, y + boxH);
            g2.fillPolygon(new int[]{firstCenterX, firstCenterX - 6, firstCenterX + 6},
                    new int[]{y + boxH, y + boxH + 9, y + boxH + 9}, 3);

            g2.setFont(FONT_BODY_BOLD);
            g2.drawString("Enlace Circular: TAIL.next apunta directamente a HEAD (sin puntero NULL)", firstCenterX + 24, bottomY + 19);

            g2.dispose();
        }
    }

    // 7. Lienzos Pila y Cola Numérica
    static class StackCanvas extends JPanel {
        private final List<Integer> data;
        private boolean highlightTop = false;

        StackCanvas(List<Integer> data) {
            this.data = data;
            setOpaque(false);
        }

        @Override
        public Dimension getPreferredSize() {
            int h = Math.max(300, data.size() * 44 + 70);
            return new Dimension(360, h);
        }

        void setHighlightTop(boolean h) { this.highlightTop = h; }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int boxW = 148, boxH = 36, gap = 6;
            int centerX = (getWidth() - boxW) / 2 - 20;
            int baseY = getHeight() - 28;

            g2.setColor(TEXT_SECONDARY);
            g2.setStroke(new BasicStroke(3f));
            g2.drawLine(centerX - 24, baseY + 4, centerX + boxW + 24, baseY + 4);
            g2.setFont(FONT_SMALL_BOLD);
            g2.drawString("BASE DE LA PILA", centerX + 24, baseY + 20);

            for (int i = 0; i < data.size(); i++) {
                int y = baseY - (i + 1) * (boxH + gap);
                boolean isTop = (i == data.size() - 1);

                g2.setColor(isTop && highlightTop ? AMBER_SOFT : (isTop ? INDIGO_SOFT : new Color(241, 245, 249)));
                g2.fill(new RoundRectangle2D.Double(centerX, y, boxW, boxH, 14, 14));
                g2.setColor(isTop && highlightTop ? AMBER : (isTop ? INDIGO : BORDER_SOFT));
                g2.setStroke(new BasicStroke(2f));
                g2.draw(new RoundRectangle2D.Double(centerX, y, boxW, boxH, 14, 14));

                String valStr = String.valueOf(data.get(i));
                g2.setFont(new Font("Segoe UI", Font.BOLD, 15));
                g2.setColor(TEXT_PRIMARY);
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(valStr, centerX + (boxW - fm.stringWidth(valStr)) / 2, y + 24);

                if (isTop) {
                    g2.setFont(FONT_BODY_BOLD);
                    g2.setColor(isTop && highlightTop ? AMBER : INDIGO);
                    g2.drawString("<- TOP (Cima)", centerX + boxW + 10, y + 23);
                }
            }
            g2.dispose();
        }
    }

    static class QueueCanvas extends JPanel {
        private final List<Integer> data;
        private boolean highlightRear = false;

        QueueCanvas(List<Integer> data) {
            this.data = data;
            setOpaque(false);
        }

        @Override
        public Dimension getPreferredSize() {
            int w = Math.max(420, data.size() * 74 + 50);
            return new Dimension(w, 290);
        }

        void setHighlightRear(boolean h) { this.highlightRear = h; }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int boxW = 62, boxH = 62, gap = 10;
            int startX = 24;
            int y = (getHeight() - boxH) / 2;

            for (int i = 0; i < data.size(); i++) {
                int x = startX + i * (boxW + gap);
                boolean isFront = (i == 0);
                boolean isRear = (i == data.size() - 1);

                Color fill = isRear && highlightRear ? AMBER_SOFT : (isFront ? EMERALD_SOFT : new Color(241, 245, 249));
                Color stroke = isRear && highlightRear ? AMBER : (isFront ? EMERALD : BORDER_SOFT);

                g2.setColor(fill);
                g2.fill(new RoundRectangle2D.Double(x, y, boxW, boxH, 16, 16));
                g2.setColor(stroke);
                g2.setStroke(new BasicStroke(2f));
                g2.draw(new RoundRectangle2D.Double(x, y, boxW, boxH, 16, 16));

                String valStr = String.valueOf(data.get(i));
                g2.setFont(new Font("Segoe UI", Font.BOLD, valStr.length() > 4 ? 13 : 16));
                g2.setColor(TEXT_PRIMARY);
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(valStr, x + (boxW - fm.stringWidth(valStr)) / 2, y + 37);

                if (isFront) {
                    g2.setFont(FONT_BODY_BOLD);
                    g2.setColor(EMERALD);
                    g2.drawString("FRONT (Sale)", x - 6, y - 10);
                }
                if (isRear) {
                    g2.setFont(FONT_BODY_BOLD);
                    g2.setColor(highlightRear ? AMBER : INDIGO);
                    g2.drawString("REAR (Entra)", x - 6, y + boxH + 20);
                }
            }
            g2.dispose();
        }
    }

    // 8. Lienzos Cotidianos Pila y Cola
    static class StringStackCanvas extends JPanel {
        private final List<String> items;

        StringStackCanvas(List<String> items) {
            this.items = items;
            setOpaque(false);
        }

        @Override
        public Dimension getPreferredSize() {
            int h = Math.max(320, items.size() * 46 + 50);
            return new Dimension(420, h);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int boxW = 240, boxH = 38, gap = 7;
            int centerX = (getWidth() - boxW) / 2 - 35;
            int baseY = getHeight() - 24;

            g2.setColor(TEXT_SECONDARY);
            g2.setStroke(new BasicStroke(3f));
            g2.drawLine(centerX - 16, baseY + 4, centerX + boxW + 16, baseY + 4);

            for (int i = 0; i < items.size(); i++) {
                int y = baseY - (i + 1) * (boxH + gap);
                boolean isTop = (i == items.size() - 1);

                g2.setColor(isTop ? INDIGO_SOFT : new Color(241, 245, 249));
                g2.fill(new RoundRectangle2D.Double(centerX, y, boxW, boxH, 14, 14));
                g2.setColor(isTop ? INDIGO : BORDER_SOFT);
                g2.setStroke(new BasicStroke(2f));
                g2.draw(new RoundRectangle2D.Double(centerX, y, boxW, boxH, 14, 14));

                g2.setFont(FONT_BODY_BOLD);
                g2.setColor(TEXT_PRIMARY);
                g2.drawString(items.get(i), centerX + 14, y + 24);

                if (isTop) {
                    g2.setColor(INDIGO);
                    g2.drawString("<- TOP (Ctrl+Z)", centerX + boxW + 10, y + 24);
                }
            }
            g2.dispose();
        }
    }

    static class StringQueueCanvas extends JPanel {
        private final List<String> items;

        StringQueueCanvas(List<String> items) {
            this.items = items;
            setOpaque(false);
        }

        @Override
        public Dimension getPreferredSize() {
            int h = Math.max(320, items.size() * 52 + 40);
            return new Dimension(430, h);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int boxW = 245, boxH = 42, gap = 10;
            int centerX = (getWidth() - boxW) / 2 - 42;
            int startY = 20;

            for (int i = 0; i < items.size(); i++) {
                int y = startY + i * (boxH + gap);
                boolean isFront = (i == 0);
                boolean isRear = (i == items.size() - 1);

                g2.setColor(isFront ? EMERALD_SOFT : (isRear ? AMBER_SOFT : new Color(241, 245, 249)));
                g2.fill(new RoundRectangle2D.Double(centerX, y, boxW, boxH, 14, 14));
                g2.setColor(isFront ? EMERALD : (isRear ? AMBER : BORDER_SOFT));
                g2.setStroke(new BasicStroke(2f));
                g2.draw(new RoundRectangle2D.Double(centerX, y, boxW, boxH, 14, 14));

                g2.setFont(FONT_SMALL_BOLD);
                g2.setColor(TEXT_PRIMARY);
                g2.drawString(items.get(i), centerX + 14, y + 26);

                if (isFront) {
                    g2.setColor(EMERALD);
                    g2.drawString("<- FRONT (Imprime)", centerX + boxW + 10, y + 26);
                } else if (isRear) {
                    g2.setColor(AMBER);
                    g2.drawString("<- REAR (Último)", centerX + boxW + 10, y + 26);
                }
            }
            g2.dispose();
        }
    }

    // 9. Búsqueda Binaria
    static class BinarySearchCanvas extends JPanel {
        private int[] arr;
        private int target;
        private int low, high, mid = -1;
        private int steps = 0;
        private boolean finished = false;
        private boolean fresh = true;

        BinarySearchCanvas(int[] arr) {
            setOpaque(false);
            setPreferredSize(new Dimension(0, 172));
            setArrayAndTarget(arr, 16);
        }

        void setArrayAndTarget(int[] newArr, int newTarget) {
            this.arr = newArr;
            setTargetOnly(newTarget);
        }

        void setTargetOnly(int newTarget) {
            this.target = newTarget;
            this.low = 0;
            this.high = arr.length - 1;
            this.mid = -1;
            this.steps = 0;
            this.finished = false;
            this.fresh = true;
            repaint();
        }

        boolean isFinished() { return finished; }
        boolean isFresh() { return fresh; }

        void nextStep(JTextArea log) {
            if (finished) return;
            fresh = false;
            if (low > high) {
                finished = true;
                log.setText("Búsqueda finalizada en " + steps + " pasos: el número " + target + " NO existe en el arreglo (INICIO > FIN).");
                repaint();
                return;
            }
            steps++;
            mid = (low + high) / 2;
            repaint();

            if (arr[mid] == target) {
                finished = true;
                log.setText("¡ENCONTRADO en el paso " + steps + "! Índice medio = " + mid + " -> valor [" + arr[mid] + "] == " + target + ".");
            } else if (target < arr[mid]) {
                log.setText("Paso " + steps + ": medio = Índice " + mid + " (valor " + arr[mid] + "). Como " + target + " < " + arr[mid]
                        + ", descartamos la mitad derecha -> nuevo FIN = Índice " + (mid - 1) + ".");
                high = mid - 1;
            } else {
                log.setText("Paso " + steps + ": medio = Índice " + mid + " (valor " + arr[mid] + "). Como " + target + " > " + arr[mid]
                        + ", descartamos la mitad izquierda -> nuevo INICIO = Índice " + (mid + 1) + ".");
                low = mid + 1;
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int boxW = 78, boxH = 50, gap = 10;
            int totalW = arr.length * boxW + (arr.length - 1) * gap;
            int startX = Math.max(16, (getWidth() - totalW) / 2);
            int y = 32;

            for (int i = 0; i < arr.length; i++) {
                int x = startX + i * (boxW + gap);
                boolean inRange = (i >= low && i <= high);
                boolean isMid = (i == mid);

                Color fill = isMid ? AMBER_SOFT : (inRange ? INDIGO_SOFT : new Color(241, 245, 249));
                Color border = isMid ? AMBER : (inRange ? INDIGO : BORDER_SOFT);

                g2.setColor(fill);
                g2.fill(new RoundRectangle2D.Double(x, y, boxW, boxH, 16, 16));
                g2.setColor(border);
                g2.setStroke(new BasicStroke(2f));
                g2.draw(new RoundRectangle2D.Double(x, y, boxW, boxH, 16, 16));

                g2.setFont(FONT_SMALL_BOLD);
                g2.setColor(TEXT_SECONDARY);
                g2.drawString("Índice " + i, x + 16, y - 8);

                g2.setFont(new Font("Segoe UI", Font.BOLD, 17));
                g2.setColor(inRange || isMid ? TEXT_PRIMARY : new Color(148, 163, 184));
                String valStr = String.valueOf(arr[i]);
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(valStr, x + (boxW - fm.stringWidth(valStr)) / 2, y + 31);

                if (!inRange && !isMid) {
                    g2.setColor(new Color(203, 213, 225));
                    g2.drawLine(x + 12, y + 12, x + boxW - 12, y + boxH - 12);
                }

                int tagY = y + boxH + 15;
                g2.setFont(FONT_SMALL_BOLD);
                if (isMid) {
                    g2.setColor(AMBER);
                    g2.drawString("MEDIO", x + 19, tagY);
                    tagY += 14;
                }
                if (i == low && low <= high) {
                    g2.setColor(EMERALD);
                    g2.drawString("INICIO", x + 19, tagY);
                    tagY += 14;
                }
                if (i == high && low <= high) {
                    g2.setColor(ROSE);
                    g2.drawString("FIN", x + 29, tagY);
                }
            }
            g2.dispose();
        }
    }

    // 10. Árbol Binario de Búsqueda
    static class BinaryTreeCanvas extends JPanel {
        static class Node {
            int val;
            Node left, right;
            Node(int v) { this.val = v; }
        }

        private Node root;
        private Set<Integer> highlighted = new HashSet<>();
        private int activeSingle = -1;

        BinaryTreeCanvas() {
            setOpaque(false);
            resetDefault();
        }

        private int getDepth(Node n) {
            if (n == null) return 0;
            return 1 + Math.max(getDepth(n.left), getDepth(n.right));
        }

        @Override
        public Dimension getPreferredSize() {
            int d = Math.max(3, getDepth(root));
            int w = Math.max(960, (1 << Math.min(d, 6)) * 56 + 140);
            int h = Math.max(265, d * 72 + 56);
            return new Dimension(w, h);
        }

        void resetDefault() {
            root = null;
            int[] init = {8, 4, 12, 2, 6, 10, 14};
            for (int v : init) root = insertRec(root, v);
            highlighted.clear();
            activeSingle = -1;
            revalidate();
            repaint();
        }

        private Node insertRec(Node curr, int val) {
            if (curr == null) return new Node(val);
            if (val < curr.val) curr.left = insertRec(curr.left, val);
            else if (val > curr.val) curr.right = insertRec(curr.right, val);
            return curr;
        }

        String insertValue(int val) {
            if (exists(root, val)) return "La clave " + val + " ya existe en el ABB (no se duplican claves).";
            root = insertRec(root, val);
            activeSingle = val;
            highlighted.clear();
            revalidate();
            repaint();
            return "Nodo [" + val + "] insertado respetando la regla ABB (< izquierda, > derecha).";
        }

        private boolean exists(Node curr, int val) {
            if (curr == null) return false;
            if (curr.val == val) return true;
            return val < curr.val ? exists(curr.left, val) : exists(curr.right, val);
        }

        String searchValue(int target) {
            List<Integer> path = new ArrayList<>();
            Node curr = root;
            while (curr != null) {
                path.add(curr.val);
                if (curr.val == target) {
                    highlighted = new HashSet<>(path);
                    activeSingle = target;
                    repaint();
                    return "¡Clave " + target + " encontrada! Ruta desde la Raíz: " + path + " (" + path.size() + " nodos evaluados).";
                }
                curr = target < curr.val ? curr.left : curr.right;
            }
            highlighted = new HashSet<>(path);
            activeSingle = -1;
            repaint();
            return "Clave " + target + " no encontrada tras evaluar la ruta: " + path + ".";
        }

        void animateTraversal(String type, JLabel status) {
            List<Integer> order = new ArrayList<>();
            if ("INORDEN".equals(type)) inOrder(root, order);
            else if ("PREORDEN".equals(type)) preOrder(root, order);
            else postOrder(root, order);

            highlighted.clear();
            javax.swing.Timer timer = new javax.swing.Timer(600, null);
            final int[] idx = {0};
            List<Integer> visitedSoFar = new ArrayList<>();
            timer.addActionListener(e -> {
                if (idx[0] < order.size()) {
                    int val = order.get(idx[0]);
                    activeSingle = val;
                    highlighted.add(val);
                    visitedSoFar.add(val);
                    status.setText("Recorrido " + type + " en curso: " + visitedSoFar);
                    repaint();
                    idx[0]++;
                } else {
                    activeSingle = -1;
                    status.setText("Recorrido " + type + " completado: " + order
                            + ("INORDEN".equals(type) ? " (orden ascendente)" : ""));
                    repaint();
                    timer.stop();
                }
            });
            timer.start();
        }

        private void inOrder(Node n, List<Integer> res) {
            if (n == null) return;
            inOrder(n.left, res);
            res.add(n.val);
            inOrder(n.right, res);
        }

        private void preOrder(Node n, List<Integer> res) {
            if (n == null) return;
            res.add(n.val);
            preOrder(n.left, res);
            preOrder(n.right, res);
        }

        private void postOrder(Node n, List<Integer> res) {
            if (n == null) return;
            postOrder(n.left, res);
            postOrder(n.right, res);
            res.add(n.val);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            if (root != null) {
                int initialSpan = Math.max(180, getWidth() / 4);
                drawTree(g2, root, getWidth() / 2, 36, initialSpan, 1);
            }

            g2.setFont(FONT_SMALL_BOLD);
            g2.setColor(INDIGO);
            g2.drawString("RAÍZ en nivel superior", 18, 22);
            g2.setColor(TEXT_SECONDARY);
            g2.drawString("Izquierda (< Padre) | Derecha (> Padre)", 18, 40);
            g2.dispose();
        }

        private void drawTree(Graphics2D g2, Node node, int x, int y, int offsetX, int level) {
            int nextY = y + 68;
            int nextOffset = Math.max(36, offsetX / 2);

            if (node.left != null) {
                boolean activeEdge = highlighted.contains(node.val) && highlighted.contains(node.left.val);
                g2.setColor(activeEdge ? EMERALD : BORDER_SOFT);
                g2.setStroke(new BasicStroke(activeEdge ? 3f : 2f));
                g2.drawLine(x, y, x - offsetX, nextY);
                drawTree(g2, node.left, x - offsetX, nextY, nextOffset, level + 1);
            }
            if (node.right != null) {
                boolean activeEdge = highlighted.contains(node.val) && highlighted.contains(node.right.val);
                g2.setColor(activeEdge ? EMERALD : BORDER_SOFT);
                g2.setStroke(new BasicStroke(activeEdge ? 3f : 2f));
                g2.drawLine(x, y, x + offsetX, nextY);
                drawTree(g2, node.right, x + offsetX, nextY, nextOffset, level + 1);
            }

            int r = 22;
            boolean isCurrent = (node.val == activeSingle);
            boolean isVisited = highlighted.contains(node.val);

            g2.setColor(isCurrent ? AMBER_SOFT : (isVisited ? EMERALD_SOFT : INDIGO_SOFT));
            g2.fillOval(x - r, y - r, r * 2, r * 2);
            g2.setColor(isCurrent ? AMBER : (isVisited ? EMERALD : INDIGO));
            g2.setStroke(new BasicStroke(2.2f));
            g2.drawOval(x - r, y - r, r * 2, r * 2);

            String s = String.valueOf(node.val);
            g2.setFont(new Font("Segoe UI", Font.BOLD, s.length() > 4 ? 11 : 14));
            g2.setColor(TEXT_PRIMARY);
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(s, x - fm.stringWidth(s) / 2, y + 5);

            if (level == 1) {
                g2.setFont(FONT_SMALL_BOLD);
                g2.setColor(INDIGO);
                g2.drawString("RAÍZ", x + r + 8, y + 4);
            } else if (node.left == null && node.right == null) {
                g2.setFont(FONT_SMALL);
                g2.setColor(TEXT_SECONDARY);
                g2.drawString("Hoja", x - 12, y + r + 14);
            }
        }
    }

    // 11. Grafo Interactivo con BFS y DFS reales según dirección
    static class GraphCanvas extends JPanel {
        private boolean directed = false;
        private final Set<Integer> visited = new HashSet<>();
        private int currentVertex = -1;

        private final String[] labels = {"A", "B", "C", "D", "E", "F"};
        private final int[][] edges = {
                {0, 1, 4}, {0, 4, 7}, {1, 3, 5}, {3, 2, 8},
                {4, 2, 6}, {3, 5, 6}, {4, 5, 3}, {2, 0, 2}
        };

        GraphCanvas() {
            setOpaque(false);
            setPreferredSize(new Dimension(0, 220));
        }

        boolean toggleDirected() {
            directed = !directed;
            clearSelection();
            return directed;
        }

        void clearSelection() {
            visited.clear();
            currentVertex = -1;
            repaint();
        }

        private List<Integer> computeTraversalOrder(boolean isBFS) {
            List<List<Integer>> adj = new ArrayList<>();
            for (int i = 0; i < labels.length; i++) adj.add(new ArrayList<>());
            for (int[] e : edges) {
                adj.get(e[0]).add(e[1]);
                if (!directed) {
                    adj.get(e[1]).add(e[0]);
                }
            }
            for (List<Integer> list : adj) Collections.sort(list);

            List<Integer> order = new ArrayList<>();
            boolean[] seen = new boolean[labels.length];

            if (isBFS) {
                Queue<Integer> q = new LinkedList<>();
                q.add(0);
                seen[0] = true;
                while (!q.isEmpty()) {
                    int u = q.poll();
                    order.add(u);
                    for (int v : adj.get(u)) {
                        if (!seen[v]) {
                            seen[v] = true;
                            q.add(v);
                        }
                    }
                }
            } else {
                Deque<Integer> stack = new ArrayDeque<>();
                stack.push(0);
                while (!stack.isEmpty()) {
                    int u = stack.pop();
                    if (!seen[u]) {
                        seen[u] = true;
                        order.add(u);
                        List<Integer> neighbors = adj.get(u);
                        for (int i = neighbors.size() - 1; i >= 0; i--) {
                            int v = neighbors.get(i);
                            if (!seen[v]) stack.push(v);
                        }
                    }
                }
            }
            return order;
        }

        void animateTraversal(boolean isBFS, JLabel status) {
            List<Integer> order = computeTraversalOrder(isBFS);
            visited.clear();
            javax.swing.Timer timer = new javax.swing.Timer(650, null);
            final int[] idx = {0};
            List<String> names = new ArrayList<>();
            String modeTag = directed ? "[Dirigido]" : "[No Dirigido]";
            timer.addActionListener(e -> {
                if (idx[0] < order.size()) {
                    int v = order.get(idx[0]);
                    currentVertex = v;
                    visited.add(v);
                    names.add(labels[v]);
                    status.setText((isBFS ? "BFS " : "DFS ") + modeTag + " en curso: " + names);
                    repaint();
                    idx[0]++;
                } else {
                    currentVertex = -1;
                    status.setText((isBFS ? "BFS " : "DFS ") + modeTag + " finalizado: " + names);
                    repaint();
                    timer.stop();
                }
            });
            timer.start();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int cx = getWidth() / 2;
            int[][] pts = {
                    {cx - 240, 108}, // A (0)
                    {cx - 85, 34},   // B (1)
                    {cx - 85, 182},  // C (2)
                    {cx + 85, 34},   // D (3)
                    {cx + 85, 182},  // E (4)
                    {cx + 240, 108}  // F (5)
            };

            for (int[] e : edges) {
                int x1 = pts[e[0]][0], y1 = pts[e[0]][1];
                int x2 = pts[e[1]][0], y2 = pts[e[1]][1];
                boolean active = visited.contains(e[0]) && visited.contains(e[1]);

                g2.setColor(active ? EMERALD : new Color(180, 194, 218));
                g2.setStroke(new BasicStroke(active ? 2.6f : 2f));
                g2.drawLine(x1, y1, x2, y2);

                if (directed) {
                    double angle = Math.atan2(y2 - y1, x2 - x1);
                    int tx = (int) (x2 - 24 * Math.cos(angle));
                    int ty = (int) (y2 - 24 * Math.sin(angle));
                    int s = 9;
                    g2.fillPolygon(
                            new int[]{tx, (int) (tx - s * Math.cos(angle - Math.PI / 6)), (int) (tx - s * Math.cos(angle + Math.PI / 6))},
                            new int[]{ty, (int) (ty - s * Math.sin(angle - Math.PI / 6)), (int) (ty - s * Math.sin(angle + Math.PI / 6))}, 3);
                }

                int mx = (int) (x1 * 0.55 + x2 * 0.45);
                int my = (int) (y1 * 0.55 + y2 * 0.45);
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(mx - 11, my - 9, 22, 18, 8, 8);
                g2.setFont(FONT_SMALL_BOLD);
                g2.setColor(TEXT_SECONDARY);
                g2.drawString(String.valueOf(e[2]), mx - 4, my + 4);
            }

            int r = 22;
            for (int i = 0; i < pts.length; i++) {
                int x = pts[i][0] - r, y = pts[i][1] - r;
                boolean isCurr = (i == currentVertex);
                boolean isVis = visited.contains(i);

                g2.setColor(isCurr ? AMBER_SOFT : (isVis ? EMERALD_SOFT : SKY_SOFT));
                g2.fillOval(x, y, r * 2, r * 2);
                g2.setColor(isCurr ? AMBER : (isVis ? EMERALD : SKY));
                g2.setStroke(new BasicStroke(2.2f));
                g2.drawOval(x, y, r * 2, r * 2);

                g2.setFont(new Font("Segoe UI", Font.BOLD, 16));
                g2.setColor(TEXT_PRIMARY);
                g2.drawString(labels[i], pts[i][0] - 6, pts[i][1] + 6);
            }
            g2.dispose();
        }
    }

    // 12. Reproductor Spotify
    static class PlaylistCircularCanvas extends JPanel {
        private final List<String> tracks = new ArrayList<>();
        private int current = 0;

        PlaylistCircularCanvas() {
            setOpaque(false);
            resetPlaylist();
        }

        void resetPlaylist() {
            tracks.clear();
            tracks.add("Do I Wanna Know? - Arctic Monkeys");
            tracks.add("Sweater Weather - The Neighbourhood");
            tracks.add("Birds of a Feather - Billie Eilish");
            tracks.add("Antología - Shakira");
            current = 0;
            revalidate();
            repaint();
        }

        @Override
        public Dimension getPreferredSize() {
            int w = 40 + tracks.size() * 265;
            return new Dimension(Math.max(920, w), 198);
        }

        String nextSong() {
            current = (current + 1) % tracks.size();
            repaint();
            int prev = (current - 1 + tracks.size()) % tracks.size();
            int next = (current + 1) % tracks.size();
            return "Siguiente (next) -> [" + tracks.get(current) + "] | prev: " + shortName(tracks.get(prev)) + " | next: " + shortName(tracks.get(next));
        }

        String prevSong() {
            current = (current - 1 + tracks.size()) % tracks.size();
            repaint();
            int prev = (current - 1 + tracks.size()) % tracks.size();
            int next = (current + 1) % tracks.size();
            return "Anterior (prev) -> [" + tracks.get(current) + "] | prev: " + shortName(tracks.get(prev)) + " | next: " + shortName(tracks.get(next));
        }

        String addSong(String songTitle) {
            tracks.add(songTitle);
            revalidate();
            repaint();
            return "Canción agregada al anillo: [" + songTitle + "] ahora enlaza con [" + shortName(tracks.get(0)) + "].";
        }

        String removeCurrentSong() {
            if (tracks.size() <= 2) return "Se requieren al menos 2 canciones para mantener el ciclo doble.";
            String removed = tracks.remove(current);
            current = current % tracks.size();
            revalidate();
            repaint();
            return "Canción eliminada: [" + removed + "]. Los punteros prev y next se reajustaron en O(1).";
        }

        private String shortName(String full) {
            int idx = full.indexOf(" - ");
            return idx > 0 ? full.substring(0, idx) : full;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int boxW = 230, boxH = 58, gap = 34;
            int startX = 24;
            int y = 40;

            for (int i = 0; i < tracks.size(); i++) {
                int x = startX + i * (boxW + gap);
                boolean active = (i == current);

                g2.setColor(active ? EMERALD_SOFT : INDIGO_SOFT);
                g2.fill(new RoundRectangle2D.Double(x, y, boxW, boxH, 16, 16));
                g2.setColor(active ? EMERALD : INDIGO);
                g2.setStroke(new BasicStroke(2f));
                g2.draw(new RoundRectangle2D.Double(x, y, boxW, boxH, 16, 16));

                g2.drawLine(x + 28, y, x + 28, y + boxH);
                g2.drawLine(x + boxW - 28, y, x + boxW - 28, y + boxH);

                g2.setFont(FONT_SMALL_BOLD);
                g2.setColor(AMBER);
                g2.drawString("<<", x + 7, y + 33);
                g2.setColor(INDIGO);
                g2.drawString(">>", x + boxW - 21, y + 33);

                String full = tracks.get(i);
                String[] parts = full.split(" - ", 2);
                g2.setFont(FONT_SMALL_BOLD);
                g2.setColor(TEXT_PRIMARY);
                FontMetrics fm = g2.getFontMetrics();
                String line1 = parts[0];
                int y1 = parts.length > 1 ? y + 25 : y + 34;
                g2.drawString(line1, x + 28 + (boxW - 56 - fm.stringWidth(line1)) / 2, y1);

                if (parts.length > 1) {
                    g2.setFont(new Font("Segoe UI", Font.PLAIN, 11));
                    g2.setColor(TEXT_SECONDARY);
                    FontMetrics fm2 = g2.getFontMetrics();
                    g2.drawString(parts[1], x + 28 + (boxW - 56 - fm2.stringWidth(parts[1])) / 2, y + 43);
                }

                if (active) {
                    g2.setFont(FONT_SMALL_BOLD);
                    g2.setColor(EMERALD);
                    g2.drawString(">> REPRODUCIENDO", x + 52, y - 10);
                }

                if (i < tracks.size() - 1) {
                    int nx = x + boxW + gap;
                    g2.setColor(INDIGO);
                    g2.drawLine(x + boxW, y + 20, nx, y + 20);
                    g2.fillPolygon(new int[]{nx, nx - 7, nx - 7}, new int[]{y + 20, y + 16, y + 24}, 3);

                    g2.setColor(AMBER);
                    g2.drawLine(nx, y + 40, x + boxW, y + 40);
                    g2.fillPolygon(new int[]{x + boxW, x + boxW + 7, x + boxW + 7}, new int[]{y + 40, y + 36, y + 44}, 3);
                }
            }

            int lastX = startX + (tracks.size() - 1) * (boxW + gap) + boxW / 2;
            int firstX = startX + boxW / 2;
            int bottomY = y + boxH + 40;

            g2.setColor(EMERALD);
            g2.setStroke(new BasicStroke(2.1f));
            g2.drawLine(lastX, y + boxH, lastX, bottomY);
            g2.drawLine(lastX, bottomY, firstX, bottomY);
            g2.drawLine(firstX, bottomY, firstX, y + boxH);
            g2.fillPolygon(new int[]{firstX, firstX - 6, firstX + 6}, new int[]{y + boxH, y + boxH + 8, y + boxH + 8}, 3);

            g2.setFont(FONT_SMALL_BOLD);
            g2.drawString("Ciclo Doble Continuo: Última Canción (next) <-> Primera Canción (prev) [Modo Repetir]",
                    firstX + 24, bottomY + 19);

            g2.dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            EstructurasDatosDinamicasApp app = new EstructurasDatosDinamicasApp();
            app.setVisible(true);
        });
    }
}