package app;

public class Carro extends Veiculo{
    
    private boolean automatico;

    public void setAutomatico(boolean automatico){
        this.automatico = automatico;
    }

    public boolean isAutomatico(){
        return automatico;
    }

    public double custoDiaria(){
        if (automatico){
            return getPrecoBaseDiaria()*1.1;
        } else{
            return getPrecoBaseDiaria();
        }
    }

    public String descricao() {
        String tipo = automatico ? "Automático" : "Manual";
        return "Carro " + getModelo() + " - " + getPlaca() + " (" + tipo + ")";
    }

}