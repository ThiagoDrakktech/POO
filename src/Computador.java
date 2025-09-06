public class Computador {
    private String marca;
    private String modelo;
    private double preco;
    private int memoriaRam;
    private int armazenamento;

    public Computador() {}

    public Computador(String marca, String modelo, double preco, int memoriaRam, int armazenamento) {
        this.marca = marca;
        this.modelo = modelo;
        this.preco = preco;
        this.memoriaRam = memoriaRam;
        this.armazenamento = armazenamento;
    }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    public int getMemoriaRam() { return memoriaRam; }
    public void setMemoriaRam(int memoriaRam) { this.memoriaRam = memoriaRam; }

    public int getArmazenamento() { return armazenamento; }
    public void setArmazenamento(int armazenamento) { this.armazenamento = armazenamento; }

    public String exibirInfo() {
        return "Marca: " + marca + ", Modelo: " + modelo + ", Preço: R$" + preco +
               ", RAM: " + memoriaRam + "GB, Armazenamento: " + armazenamento + "GB";
    }
}