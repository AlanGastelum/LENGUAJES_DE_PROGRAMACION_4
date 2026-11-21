/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calculadoraimc;
import javax.swing.JOptionPane;

/**
 *
 * @author Alan_Gastelum
 */
public class Persona {
    private float peso;
    private float altura;
    private float imc;

    public float getPeso() {
        return peso;
    }

    public void setPeso(float peso) {
        this.peso = peso;
    }

    public float getAltura() {
        return altura;
    }

    public void setAltura(float altura) {
        this.altura = altura;
    }

    public float getImc() {
        imc = peso / (altura * altura);
        return imc;
    }

    public void setImc(float imc) {
        this.imc = imc;
    }
    
    public void mostrarCategoria() {
        
    if (imc < 18.5) {
        JOptionPane.showMessageDialog(null, "Bajo peso");
    } else if (imc < 25) {
        JOptionPane.showMessageDialog(null, "Peso normal");
    } else if (imc < 30) {
        JOptionPane.showMessageDialog(null, "Sobrepeso");
    } else if (imc < 35) {
        JOptionPane.showMessageDialog(null, "Obesidad grado I");
    } else if (imc < 40) {
        JOptionPane.showMessageDialog(null, "Obesidad grado II");
    } else {
        JOptionPane.showMessageDialog(null, "Obesidad grado III");
    }
}
}
