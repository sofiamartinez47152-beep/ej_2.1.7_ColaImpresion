import java.util.LinkedList;
import java.util.Queue;

public class ColaImpresion {
    //Atributo estático privado que almacena la única instancia
    private static ColaImpresion instanciaUnica;
    //Estructura de datos para almacenar los documentos
    private Queue<String> documentosEnCola;
    //Constructor privado para evitar que usen 'new ColaImpresion()' afuera
    private ColaImpresion(){
        this.documentosEnCola = new LinkedList<>();
        System.out.println("\nCentral de Impresión inicializada. Cola lista.");
    }
    //Metodo estático de acceso público
    public static ColaImpresion getInstance(){
        //Si la instancia es nula, quiere decir que nadie la creó todavía
        if(instanciaUnica == null){
            //Se crea por primera vez
            instanciaUnica = new ColaImpresion();
        }
        //Devolvemos la instancia que se creó recientemente o que ya estaba creada antes
        return instanciaUnica;
    }
    //Metodo que permite encolar nuevos documentos
    public void agregarDocumento(String documento){
        documentosEnCola.add(documento);
        System.out.println("Documento agregado a la cola: [" +documento+ "]");
    }
    //Metodo para procesar secuencialmente los documentos de la cola simulando impresión
    public void imprimirSiguiente() {
        if (!documentosEnCola.isEmpty()) {
            String docActual = documentosEnCola.poll();//.poll() saca y devuelve el primer elemento que había entrado
            System.out.println("Imprimiendo: [" + docActual + "]...");
        } else {
            System.out.println("La cola de impresión está vacía. No hay documentos para procesar.");
        }
    }
    //Metodo para ver cuantos documentos quedan esperando
    public int obtenerPedientes(){
        return documentosEnCola.size();
    }
}
