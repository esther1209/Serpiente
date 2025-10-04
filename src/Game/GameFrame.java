package Game;

import javax.swing.JFrame;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author PC 3
 */
public class GameFrame extends JFrame{
  
    
   GameFrame (){
     
       this.add(new GamePanel());
       this.setTitle("juego de serpiente");
       this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       this.setResizable(false);
       this.pack();
       this.setVisible(true);
       this.setLocationRelativeTo(null);
   }
       
   
       public static void main (String[]args){

       new GameFrame();
       }

}