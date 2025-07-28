package org.example;

public class NodeTree {

    private int dataNode;
    private String nameNode;
    private NodeTree sonLeft;
    private NodeTree sonRight;

    public NodeTree(int element, String nameNode){
        this.dataNode = element;
        this.nameNode = nameNode;
        this.sonLeft = null;
        this.sonRight = null;
    }

    public String toString(){
        return "Nombre: " + this.nameNode +  ", datos: " + this.dataNode;
    }

    public int getDataNode(){
        return this.dataNode;
    }

    public NodeTree getSonLeft(){
        return this.sonLeft;
    }

    public NodeTree getSonRight(){
        return this.sonRight;
    }

    public void setSonLeft(NodeTree sonLeft){
        this.sonLeft = sonLeft;
    }

    public void setSonRight(NodeTree sonRight){
        this.sonRight = sonRight;
    }

}
