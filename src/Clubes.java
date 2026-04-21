public class Clubes {

    //Atributos
    private String nombre;
    private int cantMiembros;
    private TipoClubes tipoClub;
    private Presidente presidente;
    private Arraylist<Eventos> listEventos;

    //Métodos

    public Clubes (){
        listEventos=new Arraylist<>();
    }

    public void asignarTipoClub(TipoClubes tipoClub){
        this.tipoClub=tipoClub;
    }

    public void asignarPresidente(Presidente presidente){
        this.presidente=presidente;
    }

    public void contabilizarCantMiembros(int cantidad){
        cantMiembros+=cantidad;

    }

    public void agregarEventos(Eventos m){
        listEventos.add(m);
    }





}
