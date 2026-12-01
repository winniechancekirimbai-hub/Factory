public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("bonjour le monde");
        
        FabriqueProduit fabriqueproduit=new FabriqueProduit();
        Produit produit=null;
        produit=fabriqueproduit.createProduit(fabriqueproduit.typeA);
        produit.methodeproduit();
        produit=fabriqueproduit.createProduit(fabriqueproduit.typeB);
        produit.methodeproduit();
        produit=fabriqueproduit.createProduit(fabriqueproduit.typeC);
        produit.methodeproduit();
        produit=fabriqueproduit.createProduit(fabriqueproduit.typeD);
        produit.methodeproduit();
        String e="E";
        produit=fabriqueproduit.createProduit(e);
        produit.methodeproduit();

    }
}
