package org.example;

import javax.swing.*;

public class BinaryTree {

    NodeTree root;

    public BinaryTree(){
        this.root = null;
    }

    public void addElementToBinaryTree(){
        int elementToSave = Integer.parseInt(JOptionPane.showInputDialog("Enter the element to save"));
        String nameNode = JOptionPane.showInputDialog("Enter the name for node");
        NodeTree newNode = new NodeTree(elementToSave, nameNode);

        //Caso 1: No hay ningun nodo en mi arbol, por lo tanto, mi raiz es null
        if(this.root == null){
            this.root = newNode;
            //Caso 2: Existen mas nodos en mi arbol
        }else{
            NodeTree nodeFather; //Sera mi posicion anterior a mi nodo actual
            NodeTree nodeAux = this.root; //Sera mi nodo actual

            //Recorremos de forma repetitiva nuestro arbol
            while(true){
                nodeFather = nodeAux;
                //Si mi elemento a guardar es menor al dato actual de mi nodo, nos movemos a la izquierda
                if(elementToSave < nodeAux.getDataNode()){
                    nodeAux = nodeAux.getSonLeft();
                    //Si mi nodeAux es null significa que ya podemos guardar un nuevo nodo
                    if(nodeAux == null){
                        nodeFather.setSonLeft(newNode); //Agregamos el nuevo nodo
                        return; //Este return marcara el fin de mi while para que ya no siga iterando mas
                    }
                    //De lo contrario, mi elemento a guardar es mayor al dato actual de mi nodo, por lo cual nos movemos a la derecha
                }else{
                    nodeAux = nodeAux.getSonRight();
                    //Si mi nodeAux es null significa que ya podemos guardar un nuevo nodo
                    if(nodeAux == null){
                        nodeFather.setSonRight(newNode); //Agregamos el nuevo nodo
                        return; //Este return marcara el fin de mi while para que ya no siga iterando mas
                    }
                }
            }
        }
    }

    //InOrden -> Izquierda, raiz, derecha
    public void inOrden(NodeTree root){
        if(root != null){
            inOrden(root.getSonLeft());
            System.out.print(root.getDataNode() + ", ");
            inOrden(root.getSonRight());
        }
    }

    //PreOrden -> Raiz, Izquierda, Derecha
    public void preOrden(NodeTree root){
        if(root != null){
            System.out.print(root.getDataNode() + ", ");
            preOrden(root.getSonLeft());
            preOrden(root.getSonRight());
        }
    }

    //PostOrden -> Izquierda, Derecha, Raiz
    public void postOrden(NodeTree root){
        if(root != null){
            postOrden(root.getSonLeft());
            postOrden(root.getSonRight());
            System.out.print(root.getDataNode() + ", ");
        }
    }

    public NodeTree nodeSearchWithinTree(NodeTree nodeAux, int elementToSearch){
        //En este caso vamos a utilizar recursividad debido a que ahorras mas lineas de codigo
        if(nodeAux == null){ //Caso base
            return null;
        }else{ //Caso Recursivo

            if(elementToSearch == nodeAux.getDataNode()){
                return nodeAux;
            }else if(elementToSearch < nodeAux.getDataNode()){
                return nodeSearchWithinTree(nodeAux.getSonLeft(), elementToSearch);
            }else{
                return nodeSearchWithinTree(nodeAux.getSonRight(), elementToSearch);
            }
        }
    }

    public boolean deleteNodeSpecific(int elementToDelete){
        NodeTree nodeFather = this.root;
        NodeTree nodeAuxSon = this.root;
        boolean isSonLeft = true;

        //Primer paso: Recorremos nuestro arbol para capturar el nodo a eliminar deseado
        while(nodeAuxSon.getDataNode() != elementToDelete){
            nodeFather = nodeAuxSon;
            if(elementToDelete < nodeAuxSon.getDataNode()){
                nodeAuxSon = nodeAuxSon.getSonLeft();
                isSonLeft = true;
            }else{
                nodeAuxSon = nodeAuxSon.getSonRight();
                isSonLeft = false;
            }

            if(nodeAuxSon == null){
                return false;
            }
        }

        //Segundo paso: Procedemos a hacer la eliminacion

        //Caso 1: Mi nodo no tiene hijos
        if(nodeAuxSon.getSonLeft() == null && nodeAuxSon.getSonRight() == null){

            //Caso 1.1: Mi nodo a eliminar es mi raiz
            if(nodeAuxSon == this.root){
                this.root = null;
                //Caso 1.2: Mi nodo es un hijo izquierdo
            }else if(isSonLeft){
                nodeFather.setSonLeft(null);
                //Caso 1.3: Mi nodo es un hijo derecho
            }else{
                nodeFather.setSonRight(null);
            }

            //Caso 2: Mi nodo no cuenta con hijos derechos
        }else if(nodeAuxSon.getSonRight() == null){

            //Caso 2.1: Mi nodo a eliminar es mi raiz
            if(nodeAuxSon == this.root){
                this.root = nodeAuxSon.getSonLeft();
                //Caso 2.2: Mi nodo se encuentra hacia la izquierda y tiene un hijo izquierdo
            }else if(isSonLeft){
                nodeFather.setSonLeft(nodeAuxSon.getSonLeft());
                //Caso 2.3: Mi nodo se encuentra hacia la derecha y tiene un hijo izquierdo
            }else{
                nodeFather.setSonRight(nodeAuxSon.getSonLeft());
            }

            //Caso 3: Mi nodo no cuenta con hijos izquierdos
        }else if(nodeAuxSon.getSonLeft() == null){

            //Caso 3.1: Mi nodo a elimar es mi raiz
            if(nodeAuxSon == this.root){
                this.root = nodeAuxSon.getSonRight();
                //Caso 3.2: Mi nodo se encuentra hacia la izquierda y tiene un hijo a la derecha
            }else if(isSonLeft){
                nodeFather.setSonLeft(nodeAuxSon.getSonRight());
                //Caso 3.3: Mi nodo se encuentra hacia la derecha y tiene un hijo a la derecha
            }else{
                nodeFather.setSonRight(nodeAuxSon.getSonRight());
            }

            //Caso 4: Mi nodo cuenta con ambos hijos
        }else{

            /*Para eliminar un nodo con dos hijos (izquierdo y derecho) debemos de reordenar los elementos
            de nuestro arbol para determinar que nodo sera el reemplazo y cual se quedara con los hijos que
            tenia el nodo eliminado. Ejemplo:

                    50                                                               55
                   /  \                 Y deseamos eliminar el 55                   /  \
                 30    70             nos quedaria que el reemplazo               30    70
                      / \               en su lugar seria el 55 ya                     /  \
                     60  80           que es el menor del subarbol                   60    80
                    /                           derecho
                  55

                        Para entender esto, nos podemos guiar en base a esta instruccion o regla
                                 Cuando un nodo tiene dos hijos, se reemplaza por su:
                            - Sucesor inorden (el nodo más pequeño del subárbol derecho), o
                            - Predecesor inorden (el nodo más grande del subárbol izquierdo)
            */

            NodeTree nodeReplace = getNodeReplace(nodeAuxSon);
            //Caso 4.1: Mi nodo a eliminar es mi raiz
            if(nodeAuxSon == this.root){
                this.root = nodeReplace;
                //Caso 4.2: Mi nodo a eliminar se encuentra a la izquierda
            }else if(isSonLeft){
                nodeFather.setSonLeft(nodeReplace);
                //Caso 4.3: Mi nodo a eliminar se encuentra a la derecha
            }else{
                nodeFather.setSonRight(nodeReplace);
            }
            //Por ultimo, vamos a asignarle los hijos izquierdos que tenia mi nodo eliminado a mi nuevo reemplazo
            nodeReplace.setSonLeft(nodeAuxSon.getSonLeft());
        }
        return true;
    }

    //Metodo para capturar el nodo reemplazo
    public NodeTree getNodeReplace(NodeTree nodeAux){
        NodeTree replacementFather = nodeAux;
        NodeTree replacement = nodeAux;
        NodeTree aux = nodeAux.getSonRight();

        //Recorremos nuestro arbol desde el nodo que le pasamos por parametro en adelante
        while(aux != null){
            replacementFather = replacement;
            replacement = aux;
            aux = aux.getSonLeft();
        }

        /* Esta condicion servira unicamente por si mi reemplazo NO es sucesor directo del nodo a eliminar
                                como en el ejemplo mostrado anteriormente
         */
        if(replacement != nodeAux.getSonRight()){
            //El hijo izquierdo de mi nodo padre se le asignaran los hijos que tiene mi reemplazo a la derecha
            replacementFather.setSonLeft(replacement.getSonRight());
            //Los hijos derechos de mi reemplazo seran los que tienen mi nodo por parametro (nodo a eliminar)
            replacement.setSonRight(nodeAux.getSonRight());
        }
        JOptionPane.showMessageDialog(null, "El nodo a eliminar fue reemplazado por: " + replacement);
        return replacement;
    }

    public NodeTree getRoot(){
        return this.root;
    }

}
