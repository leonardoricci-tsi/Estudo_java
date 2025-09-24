package app;

public class Veiculo{
    private String placa;
    
    private String modelo;

    private int ano;

    private double precoBaseDiaria;

    private String categoria;


    public void setPlaca(String placa){
        this.placa = placa;
    }

    public String getPlaca(){
        return placa;
    }


    public void setModelo(String modelo){
        this.modelo = modelo;
    }

    public String getModelo(){
        return modelo;
    }

    public void setAno(int ano){
        this.ano = ano;
    }

    public int getAno(){
        return ano;
    }

    public void setPrecoBaseDiaria(double precoBaseDiaria){
        this.precoBaseDiaria = precoBaseDiaria;
    }

    public double getPrecoBaseDiaria(){
        return precoBaseDiaria;
    }

    public void setCategoria(String categoria){
        this.categoria = categoria;
    }

    public String getCategoria(){
        return categoria;
    }
}