/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package OtrasClases;

import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.metal.MetalTextFieldUI;

/**
 *
 * @author alexm
 */
public class TextFieldPersonalizadoUI extends MetalTextFieldUI{
    
    private JTextField textfield;
    private Border border;
    private int round=15;
    
    public int getRound(){
        return round;
    }
    
    public void setRound(int round){
        this.round=round;
        border.setRound(round);
        textfield.repaint();
    }
    
    public TextFieldPersonalizadoUI(JTextField textField){
        this.textfield=textField;
        border= new Border(10);
        border.setRound(round);
        textField.setBorder(border);
        textField.setOpaque(false);
        textField.setSelectedTextColor(Color.WHITE);
        textField.setSelectionColor(new  Color(54,189,248));
        textField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                border.setColor(new Color(128,189,255));
                textField.repaint();
            }

            @Override
            public void focusLost(FocusEvent e) {
                 border.setColor(new Color(206,212,218));
                 textField.repaint();
            }
            
        });
        
    }

    @Override
    protected void paintBackground(Graphics g) {
        if (textfield.isOpaque()) {
            Graphics2D g2 =(Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(textfield.getBackground());
            g2.fillRoundRect(0, 0, textfield.getWidth(), textfield.getHeight(), round, round);
            g2.dispose();
        }
    }

    

    
    
    
    
    private class Border extends EmptyBorder{
        public int getRound(){
            return round;
        }
        public void setRound(int round){
            this.round=round;
        }
         public Color getFocusColor() {
        return focusColor;
        }

    public void setFocusColor(Color focusColor) {
        this.focusColor = focusColor;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }
    private Color focusColor= new Color(128,189,255);
    private Color color = new Color(206,212,218);
    private int round;
    
    public Border(int border){
        super(border,border,border,border);
    }
    public Border(){
        this(5);
    }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 =(Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            if (c.getParent()!=null) {
                Color bc = g2.getColor();g2.setColor(c.getParent().getBackground());
                for (int r = 0; r < round; r++) {
                    g2.drawRoundRect(x, y, width-1, height-1, r, r);
                    
                }
                g.setColor(bc);
                
            }
            g2.drawRoundRect(x, y, width - 1, height - 1, round, round); 
        }
    
    }
    
   
}
