package org.example;

import javax.swing.*;

public class Menu {
    private BinaryTree processTree;

    public Menu(){
        this.processTree = new BinaryTree();
    }

    public int showMenu(){
        return Integer.parseInt(JOptionPane.showInputDialog("Menu:" +'\n'+
                "1.- Add Elements" +'\n'+
                "2.- Show Elements In Orden" +'\n'+
                "3.- Show Elements Pre Orden" +'\n'+
                "4.- Show Elements Post Orden" +'\n'+
                "5.- Search Specific Element" +'\n'+
                "6.- Delete Element"));
    }

    public void menuOperationExecute(){
        int opc = 0;
        while(opc < 7){

            opc = showMenu();

            switch(opc){
                case 1: this.processTree.addElementToBinaryTree();
                    break;

                case 2: this.processTree.inOrden(this.processTree.getRoot());
                    System.out.println();
                    break;

                case 3: this.processTree.preOrden(this.processTree.getRoot());
                    System.out.println();
                    break;

                case 4: this.processTree.postOrden(this.processTree.getRoot());
                    System.out.println();
                    break;

                case 5: int elementToSearch = Integer.parseInt(JOptionPane.showInputDialog("Enter the element to search"));
                    JOptionPane.showMessageDialog(null, this.processTree.nodeSearchWithinTree(this.processTree.getRoot(), elementToSearch));
                    break;

                case 6: int elementToDelete = Integer.parseInt(JOptionPane.showInputDialog("Enter the element to delete"));
                    this.processTree.deleteNodeSpecific(elementToDelete);
                    break;

                default: JOptionPane.showMessageDialog(null, "Option not found!");
            }
        }
    }
}
