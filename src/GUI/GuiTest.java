package GUI;

// Class RoundedBorder (ví dụ)
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.geom.RoundRectangle2D;

import javax.swing.border.AbstractBorder;

class RoundedBorder extends AbstractBorder {

	private int radius;

	public RoundedBorder(int radius) {
		this.radius = radius;
	}

	@Override
	public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
		Graphics2D g2d = (Graphics2D) g.create();
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		Shape roundRect = new RoundRectangle2D.Double(x, y, width - 1, height - 1, radius, radius);
		g2d.setColor(c.getForeground()); // Hoặc một màu bạn muốn cho viền
		g2d.draw(roundRect);
		g2d.dispose();
	}

	@Override
	public Insets getBorderInsets(Component c) {
		return new Insets(this.radius + 1, this.radius + 1, this.radius + 2, this.radius + 2);
	}

	@Override
	public Insets getBorderInsets(Component c, Insets insets) {
		insets.left = insets.top = insets.right = insets.bottom = this.radius + 1;
		return insets;
	}
}