package relogio;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.time.LocalDateTime;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
public class Relogio {
	public static void main(String[] args) {
	SwingUtilities.invokeLater(() -> {
		JFrame janela = new JFrame("Relógio");
		janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		janela.setLayout(new BorderLayout());
		PainelRelogio painel = new PainelRelogio();
		janela.add(painel, BorderLayout.CENTER);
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
		JOptionPane.showMessageDialog(janela, "Tela do alarme: próxima parte."));
		btnMundial.addActionListener(e ->
		JOptionPane.showMessageDialog(janela, "Tela do relógio mundial: próxima parte."));
		btnCronometro.addActionListener(e ->
		JOptionPane.showMessageDialog(janela, "Tela do cronômetro: próxima parte."));
		botoes.add(btnAlarme);
		botoes.add(btnMundial);
		botoes.add(btnCronometro);
		janela.add(botoes, BorderLayout.SOUTH);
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
	
