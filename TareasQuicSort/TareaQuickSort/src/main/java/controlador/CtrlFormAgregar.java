/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import javax.swing.JOptionPane;
import modelo.Persona;
import vista.FormAgregar;

/**
 *
 * @author cdavi
 */
public class CtrlFormAgregar {
    FormAgregar form;
    CtrlMostrar ctrlMostrar;
    Persona dato;

    public CtrlFormAgregar(FormAgregar form, CtrlMostrar ctrlMostrar) {
        this.form = form;
        this.ctrlMostrar = ctrlMostrar;
        
        onClickEnviar();
        onClickCancelar();
    }
    
    
    private void onClickEnviar(){
        this.form.getBtnEnviar().addActionListener((e) -> {
            if(form.getTxtNombre().getText().isEmpty() ||
                    form.getTxtEdad().getText().isEmpty() ||
                    form.getTxtAltura().getText().isEmpty()){
            
                JOptionPane.showMessageDialog(null, "Campos Vacios");
                return;
            } 
            
            this.dato = new Persona(
                    form.getTxtNombre().getText().toUpperCase(),
                    Integer.parseInt(form.getTxtEdad().getText()),
                    Float.parseFloat(form.getTxtAltura().getText())
           );
            
            this.ctrlMostrar.data.add(dato);
            this.ctrlMostrar.mostrar();
            this.form.dispose();
            
        });
    
    }
    
    private void onClickCancelar(){
        this.form.getBtnCancelar().addActionListener((e)->{
            form.dispose();
        });
        
    }        
}
