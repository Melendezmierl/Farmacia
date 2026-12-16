/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package farmacia2.TextPrompt;

import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import javax.swing.JTextField;

/**
 *
 * @author PC
 */
public class TextFieldPlaceHolder extends JTextField{
    String placeHolder;
    TextFieldPlaceHolder(){
        super();
    }
    TextFieldPlaceHolder(int size){
        super(size);
    }
    TextFieldPlaceHolder(String texto){
        super(texto);
        this.placeHolder=texto;
    }
    
    public void efecto(){
        this.addFocusListener(new FocusAdapter(){
            @Override
            public void focusGained(FocusEvent e){
//                if(placeHolder)
            }
        });
    }

    
    
}
