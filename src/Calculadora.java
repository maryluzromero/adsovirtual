import javax.swing.*;

public class Calculadora
{
    //metodo sumar
    public int sumar (int num1, int num2)
    {
        return num1 + num2;
    }
    //metodo restar
    public int restar (int num1,int num2)
    {
        return num1 - num2;
    }
    //metodo multiplicar
    public int multiplicar (int num1,int num2)
    {
        return num1 * num2;
    }
    //metodo dividir
    public double dividir (double num1,double num2)
    {
        return num1 / num2;
    }
    //psvm
    static void main()
    {//NombreClase nombreObjetos=new NombreClase()
        Calculadora calculadora=new Calculadora ();
        int num1= Integer.parseInt(JOptionPane.showInputDialog("ingrese el valor del nume1"));
        int num2= Integer.parseInt(JOptionPane.showInputDialog("ingrese el valor del nume2"));
         //se muestra el resultado por consola
        System.out.println("El resultado de la suma es: "+calculadora.sumar(num1,num2));
        //se muestra el resultado por pantalla
        JOptionPane.showMessageDialog(null,"El resultado de la suma es: "+calculadora.sumar(num1,num2));




    }
    {


    }
}
