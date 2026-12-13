public class HuffmanNode {
    char data;
    double weight;
    int lChild,rChild;
    int parent;

    public HuffmanNode(char data, double weight){
        this.data = data;
        this.weight = weight;
        lChild = rChild = parent = -1;
    }

    public HuffmanNode(double weight){
        this('\0',weight);
    }

    public double getWeight(){
        return weight;
    }
}
