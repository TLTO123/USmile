/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package OtrasClases;

import javax.swing.JTextField;
/**
 *
 * @author alexm
 */
public class JtextFieldPersonalizado extends JTextField{
    private TextFieldPersonalizadoUI textUI;
    
    public JtextFieldPersonalizado(){
        textUI = new TextFieldPersonalizadoUI(this);
        setUI(textUI);
        
    }
}
