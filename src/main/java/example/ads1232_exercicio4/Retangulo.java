/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package example.ads1232_exercicio4;

/**
 *
 * @author camar
 */
public class Retangulo {
    private double comprimento;
    private double largura;
    
    public Retangulo(double comprimento, double largura) {
        if (comprimento < 0 || largura < 0){
            System.out.println("Invalido! Insira numeros maiores que 0.");
        }
        else{
            this.comprimento = comprimento;
            this.largura = largura;
        }
    }
            
    public double calcularArea() {
        return largura * comprimento;
    }

    public double calcularPerimetro() {
        return (largura + comprimento) * 2;
    }
    
}
