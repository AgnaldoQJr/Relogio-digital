package relogio;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.RenderingHints;
import java.awt.Toolkit;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.Timer;


public class Relogio {
	public static void main(String[] args) {
	SwingUtilities.invokeLater(() -> {
		JFrame janela = new JFrame("Relógio");
		janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		janela.setLayout(new BorderLayout());
		JPanel telas = new JPanel(new CardLayout());
		JPanel telaPrincipal = new JPanel(new BorderLayout());
		PainelRelogio painel = new PainelRelogio();
		telaPrincipal.add(painel, BorderLayout.CENTER);
		telas.add(telaPrincipal, "principal");
		JPanel botoes = new JPanel();
		botoes.setBackground(new Color(6, 63, 51));
		JButton btnAlarme = new JButton("Alarme");
		JButton btnMundial = new JButton("Relógio Mundial");
		JButton btnCronometro = new JButton("Cronômetro");
		Font fonteBotao = new Font("SanSerif", Font.BOLD, 16);
		btnAlarme.setFont(fonteBotao);
		btnMundial.setFont(fonteBotao);
		btnCronometro.setFont(fonteBotao);
		btnAlarme.addActionListener(e ->
		((CardLayout) telas.getLayout()).show(telas, "alarme"));
		btnMundial.addActionListener(e ->
		((CardLayout) telas.getLayout()).show(telas, "Mundial"));
		btnCronometro.addActionListener(e ->
		((CardLayout) telas.getLayout()).show(telas, "cronometro"));
		botoes.add(btnAlarme);
		botoes.add(btnMundial);
		botoes.add(btnCronometro);
		telaPrincipal.add(botoes, BorderLayout.SOUTH);
		PainelAlarme painelAlarme = new PainelAlarme(telas);
		telas.add(painelAlarme, "alarme");
		PainelMundial painelMundial = new PainelMundial(telas);
		telas.add(painelMundial, "Mundial");
		PainelCronometro painelCronometro = new PainelCronometro(telas);
		telas.add(painelCronometro, "cronometro");
		janela.add(telas, BorderLayout.CENTER);
		janela.pack();
		janela.setLocationRelativeTo(null);
		janela.setVisible(true); });}}
	class PainelRelogio extends JPanel {
		private static final Color FUNDO = new Color(6, 63, 51);
		private static final Color CAIXA = new Color(10, 92, 72);
		private static final Color BORDA = new Color(127, 231, 196);
		private static final Color DIGITO = new Color(0, 0, 0);
		private static final Color DIGITO_APAGADO = new Color(127, 119, 250);
		private static final boolean[][] SEGMENTOS = {
				{true, true, true, true, true, true, false},
				{false, true, true, false, false, false, false},
				{true, true, false, true, true, false, true},
				{true, true, true, true, false, false, true},
				{false, true, true, false, false, true, true},
				{true, false, true, true, false, true, true},
				{true, false, true, true, true, true, true},
				{true, true, true, false, false, false, false},
				{true, true, true, true, true, true, true},
				{true, true, true, true, false, true, true}, };
		PainelRelogio() {
			setBackground(FUNDO);
			setPreferredSize(new Dimension(820, 430));
			Timer timer = new Timer(10, e -> repaint());
			timer.start(); }
		@Override
		protected void paintComponent(Graphics g) {
			super.paintComponent(g);
			Graphics2D g2 = (Graphics2D) g;
			g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
					RenderingHints.VALUE_ANTIALIAS_ON);
			LocalDateTime agora = LocalDateTime.now();
			desenharCaixa(g2, 30, 30, 170, 180);
			desenharCaixa(g2, 220, 30, 170, 180);
			desenharCaixa(g2, 410, 30, 170, 180);
			desenharNumero(g2, agora.getHour(), 2, 55, 55, 55, 130);
			desenharNumero(g2, agora.getMinute(), 2, 245, 55, 55, 130);
			desenharNumero(g2, agora.getSecond(), 2, 435, 55, 55, 130);
			desenharCaixa(g2, 600, 90, 190, 120);
			int milissegundos = agora.getNano() / 1000000;
			desenharNumero(g2, milissegundos, 3, 620, 112, 42, 76);
			desenharCaixa(g2, 30, 250, 170, 130);
			desenharCaixa(g2, 220, 250, 170, 130);
			desenharCaixa(g2, 410, 250, 380, 130);
			desenharNumero(g2, agora.getDayOfMonth(), 2, 55, 275, 55, 80);
			desenharNumero(g2, agora.getMonthValue(), 2, 245, 275, 55, 80);
			desenharNumero(g2, agora.getYear(), 4, 455, 275, 55, 80); }
		private void desenharCaixa(Graphics2D g2, int x, int y, int largura, int altura) {
			g2.setColor(CAIXA);
			g2.fillRoundRect(x, y, largura, altura, 28, 28);
			g2.setColor(BORDA);
			g2.drawRoundRect(x,  y,  largura,  altura, 28, 28); }
		private void desenharNumero(Graphics2D g2, int valor, int digitos,
				int x, int y, int larguraDigito, int alturaDigito) {
			int divisor = 1;
			for (int i = 1; i < digitos; i++) {
				divisor = divisor * 10; }
		for (int i = 0; i < digitos; i++) {
			int digito = (valor / divisor) % 10;
			int dx = x + i * (larguraDigito + 15);
			desenharDigito(g2, digito, dx, y, larguraDigito, alturaDigito);
			divisor = divisor / 10; }}
		private void desenharDigito(Graphics2D g2, int digito,
				int x, int y, int largura, int altura) {
			int t = 13;
			boolean[] s = SEGMENTOS[digito];
			desenharSegmento(g2, s[0], x + 2, y, largura - 4, t);
			desenharSegmento(g2, s[1], x + largura - t, y + 2, t, altura / 2 - 4);
			desenharSegmento(g2, s[2], x + largura - t, y + altura / 2 + 2, t, altura / 2 - 4);
			desenharSegmento(g2, s[3], x + 2, y + altura - t, largura - 4, t);
			desenharSegmento(g2, s[4], x, y + altura / 2 + 2, t, altura / 2 - 4);
			desenharSegmento(g2, s[5], x, y + 2, t, altura / 2 - 4);
			desenharSegmento(g2, s[6], x + 2, y + altura / 2 - t /2, largura - 4, t); }
		private void desenharSegmento(Graphics2D g2, boolean aceso,
				int x, int y, int largura, int altura) {
			if (aceso) { g2.setColor(DIGITO); }
			else { g2.setColor(DIGITO_APAGADO); }
			g2.fillRoundRect(x, y, largura, altura, 10, 10);}}
	class PainelAlarme extends JPanel {
		private JPanel telas;
		private JCheckBox[] ativar = new JCheckBox[3];
		private JTextField[] hora = new JTextField[3];
		private JComboBox<String>[] modo = new JComboBox[3];
		private JTextField[] data = new JTextField[3];
		private String[] ultimoDisparo = {"", "", ""};
		PainelAlarme(JPanel telas) {
			this.telas = telas;
			setBackground(new Color(6, 63, 51));
			setPreferredSize(new Dimension(820, 480));
			setLayout(new BorderLayout());
			JPanel topo = new JPanel(new FlowLayout(FlowLayout.LEFT));
			topo.setBackground(new Color(6, 63, 51));
			JButton btnInicio = new JButton("Início");
			btnInicio.setFont(new Font("SanSerif", Font.BOLD, 16));
			btnInicio.addActionListener(e ->
			((CardLayout) telas.getLayout()).show(telas, "principal"));
			topo.add(btnInicio);
			JLabel titulo = new JLabel("Alarme");
			titulo.setFont(new Font("SanSerif", Font.BOLD, 28));
			titulo.setForeground(Color.WHITE);
			topo.add(titulo);
			add(topo, BorderLayout.NORTH);
			JPanel linhas = new JPanel(new GridLayout(3, 1, 10, 10));
			linhas.setBackground(new Color(6, 63, 51));
			String[] horasPadrao = {"07:00", "08:00", "09:00"};
			String hoje = LocalDate.now()
					.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
			for (int i =0; i <3; i++) {
				JPanel linha = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 25));
				linha.setBackground(new Color(10, 92, 72));
				ativar[i] = new JCheckBox("Alarme " + (i + 1));
				ativar[i].setFont(new Font("SansSerif", Font.BOLD, 18));
				ativar[i].setBackground(new Color(10, 92, 72));
				ativar[i].setForeground(Color.WHITE);
				hora[i] = new JTextField(horasPadrao[i], 5);
				hora[i].setFont(new Font("SansSerif", Font.BOLD, 22));
				modo[i] = new JComboBox<>(new String[] {"Todo dia", "Numa data"});
				modo[i].setFont(new Font("SansSerif", Font.PLAIN, 16));
				data[i] = new JTextField(hoje, 10);
				data[i].setFont(new Font("SansSerif", Font.PLAIN, 18));
				data[i].setEnabled(false);
				int indice = i;
				modo[i].addActionListener(e ->
				data[indice].setEnabled("Numa data".equals(modo[indice].getSelectedItem())));
				linha.add(ativar[i]);
				linha.add(hora[i]);
				linha.add(modo[i]);
				linha.add(data[i]);
				linhas.add(linha); }
			add(linhas, BorderLayout.CENTER);
			JLabel aviso = new JLabel("Deixe o programa aberto para o alarme tocar. ");
			aviso.setFont(new Font("SansSerif", Font.ITALIC, 15));
			aviso.setForeground(Color.WHITE);
			add(aviso, BorderLayout.SOUTH);
			Timer timer = new Timer(1000, e -> verificar());
			timer.start(); }
		private void verificar() {
			String horaAgora = LocalTime.now()
					.format(DateTimeFormatter.ofPattern("HH:mm"));
			String hoje = LocalDate.now()
					.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
			for (int i =0; i < 3; i++) {
				if (!ativar[i].isSelected()) { continue; }
				if ("Numa data".equals(modo[i].getSelectedItem())
						&& !data[i].getText().trim().equals(hoje)) { continue; }
						if (!hora[i].getText().trim().equals(horaAgora)) { continue; }
						
				String chave = hoje + " " + horaAgora;
				if(chave.equals(ultimoDisparo[i])) { continue; }
				ultimoDisparo[i] = chave;
				new Thread(() -> {
					for (int apito = 0; apito < 15; apito++) {
						Toolkit.getDefaultToolkit().beep();
						try { Thread.sleep(600); }
						catch (InterruptedException erro) { break; }
					}
				}
			).start();
				JOptionPane.showMessageDialog(this,
						"Alarme " + (i + 1) + ": " + horaAgora);
				if ("Numa data".equals(modo[i].getSelectedItem())) { ativar[i].setSelected(false); }
				}
			    }  
		        }
class PainelMundial extends JPanel {
	private JPanel telas;
	private JComboBox<String> pais;
	private JLabel capital;
	private JLabel hora;
	private JLabel data;
	private String[] paises = {
			"Brasil", "Argentina", "Chile", "Estados Unidos", "México",
			"Portugal", "Espanha", "França", "Inglaterra", "Alemanha",
			"Itália", "Egito", "África do Sul", "Índia", "China", "Japão", "Austrália" };
	private String[] capitais = {
			"Brasília", "Buenos Aires", "Santiago", "Washington", "Cidade do México", "Lisboa",
			"Madrid", "Paris", "Londres", "Berlim", "Roma", "Cairo", "Pretória", "Nova Dheli",
			"Pequim", "Tóquio", "Camberra" };
	private String[] fusos = {
			"America/Sao_Paulo", "America/Argentina/Buenos_Aires", "America/Santiago",
			"America/New_York", "America/Mexico_City", "Europe/Lisbon", "Europe/Madrid",
			"Europe/Paris", "Europe/London", "Europe/Berlin", "Europe/Rome", "Africa/Cairo",
			"Africa/Johannesburg", "Asia/Kolkata", "Asia/Shanghai", "Asia/Tokyo", "Australia/Sydney" };
	PainelMundial(JPanel telas) {
		this.telas = telas;
		setBackground(new Color(6, 63, 51));
		setPreferredSize(new Dimension(820,480));
	setLayout(new BorderLayout());
	JPanel topo = new JPanel(new FlowLayout(FlowLayout.LEFT));
	topo.setBackground(new Color(6, 63, 51));
	JButton btnInicio = new JButton("Início");
	btnInicio.setFont(new Font("SansSerif", Font.BOLD, 16));
	btnInicio.addActionListener(e ->
	((CardLayout) telas.getLayout()).show(telas,  "principal"));
	topo.add(btnInicio);
	JLabel titulo = new JLabel("Relógio Mundial");
	titulo.setFont(new Font("SansSerif", Font.BOLD, 28));
	titulo.setForeground(Color.WHITE);
	topo.add(titulo);
	add(topo, BorderLayout.NORTH);
	JPanel centro = new JPanel(new GridLayout(4, 1, 10, 10));
	centro.setBackground(new Color(6, 63, 51));
	pais = new JComboBox<>(paises);
	pais.setFont(new Font("SansSerif", Font.BOLD, 20));
	pais.addActionListener(e -> atualizar());
	capital = new JLabel("", JLabel.CENTER);
	capital.setFont(new Font("SansSerif", Font.BOLD, 30));
	capital.setForeground(Color.WHITE);
	hora = new JLabel("", JLabel.CENTER);
	hora.setFont(new Font("SansSerif", Font.BOLD, 64));
	hora.setForeground(Color.WHITE);
	data = new JLabel("", JLabel.CENTER);
	data.setFont(new Font("SansSerif", Font.PLAIN, 22));
	data.setForeground(Color.WHITE);
	centro.add(pais);
	centro.add(capital);
	centro.add(hora);
	centro.add(data);
	add(centro, BorderLayout.CENTER);
	atualizar();
	Timer timer = new Timer(500, e -> atualizar());
	timer.start(); }
	private void atualizar() {
		int i = pais.getSelectedIndex();
		ZoneId fuso = ZoneId.of(fusos[i]);
		ZonedDateTime agora = ZonedDateTime.now(fuso);
		capital.setText(capitais[i]);
		hora.setText(agora.format(
				DateTimeFormatter.ofPattern("HH:mm:ss")));
		data.setText(agora.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
	} }
	class PainelCronometro extends JPanel {

	    private JLabel tempo;
	    private JTextArea voltas;
	    private JButton btnIniciar;
	    private boolean rodando = false;
	    private long inicio;
	    private long acumulado = 0;
	    private int numeroVolta = 0;

	    PainelCronometro(JPanel telas) {
	        setBackground(new Color(6, 63, 51));
	        setPreferredSize(new Dimension(820, 480));
	        setLayout(new BorderLayout());

	        JPanel topo = new JPanel(new FlowLayout(FlowLayout.LEFT));
	        topo.setBackground(new Color(6, 63, 51));
	        JButton btnInicio = new JButton("Início");
	        btnInicio.setFont(new Font("SansSerif", Font.BOLD, 16));
	        btnInicio.addActionListener(e ->
	            ((CardLayout) telas.getLayout()).show(telas, "principal"));
	        JLabel titulo = new JLabel("Cronômetro");
	        titulo.setFont(new Font("SansSerif", Font.BOLD, 28));
	        titulo.setForeground(Color.WHITE);
	        topo.add(btnInicio);
	        topo.add(titulo);
	        add(topo, BorderLayout.NORTH);

	        JPanel centro = new JPanel();
	        centro.setBackground(new Color(6, 63, 51));
	        centro.setLayout(new BoxLayout(centro, BoxLayout.Y_AXIS));

	        tempo = new JLabel("00:00:00.000", JLabel.CENTER);
	        tempo.setFont(new Font("SansSerif", Font.BOLD, 64));
	        tempo.setForeground(Color.WHITE);
	        tempo.setAlignmentX(CENTER_ALIGNMENT);

	        JPanel botoes = new JPanel();
	        botoes.setBackground(new Color(6, 63, 51));
	        btnIniciar = new JButton("Iniciar");
	        JButton btnVolta = new JButton("Volta");
	        JButton btnZerar = new JButton("Zerar");
	        Font fonteBotao = new Font("SansSerif", Font.BOLD, 18);
	        btnIniciar.setFont(fonteBotao);
	        btnVolta.setFont(fonteBotao);
	        btnZerar.setFont(fonteBotao);
	        botoes.add(btnIniciar);
	        botoes.add(btnVolta);
	        botoes.add(btnZerar);

	        voltas = new JTextArea(6, 30);
	        voltas.setFont(new Font("Monospaced", Font.PLAIN, 16));
	        voltas.setEditable(false);
	        JScrollPane rolagem = new JScrollPane(voltas);

	        centro.add(tempo);
	        centro.add(botoes);
	        centro.add(rolagem);
	        add(centro, BorderLayout.CENTER);

	        btnIniciar.addActionListener(e -> {
	            if (rodando) {
	                acumulado += System.currentTimeMillis() - inicio;
	                rodando = false;
	                btnIniciar.setText("Continuar");
	            } else {
	                inicio = System.currentTimeMillis();
	                rodando = true;
	                btnIniciar.setText("Pausar");
	            }
	        });

	        btnVolta.addActionListener(e -> {
	            if (rodando) {
	                numeroVolta++;
	                voltas.append("Volta " + numeroVolta + ": "
	                    + formatar(decorrido()) + "\n");
	            }
	        });

	        btnZerar.addActionListener(e -> {
	            rodando = false;
	            acumulado = 0;
	            numeroVolta = 0;
	            voltas.setText("");
	            btnIniciar.setText("Iniciar");
	            tempo.setText("00:00:00.000");
	        });

	        Timer timer = new Timer(10, e -> {
	            if (rodando) {
	                tempo.setText(formatar(decorrido()));
	            }
	        });
	        timer.start();
	    }

	    private long decorrido() {
	        return acumulado + (System.currentTimeMillis() - inicio);
	    }

	    private String formatar(long ms) {
	        long horas = ms / 3600000;
	        long minutos = (ms / 60000) % 60;
	        long segundos = (ms / 1000) % 60;
	        long milis = ms % 1000;
	        return String.format("%02d:%02d:%02d.%03d",
	            horas, minutos, segundos, milis);
	    }
	} 
