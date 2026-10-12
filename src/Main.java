public class Main {
    public static void main(String[] args){
       //Terminal 1 envía un documento
        ColaImpresion terminal1 = ColaImpresion.getInstance();
        terminal1.agregarDocumento("Trabajo_Práctico_Diseño.pdf (Autor: Sofia");
        //Terminal 2 envía otro documento después
        ColaImpresion terminal2 = ColaImpresion.getInstance();
        terminal2.agregarDocumento("Informe_2026.pdf (Autor: Marcos");
        //Observamos los docuementos que hay pendientes en la cola
        System.out.println("\nDocumentos esperando en la cola: " +terminal1.obtenerPedientes());
        //La centra de impresión procesa el primer documento que entró
        System.out.println("\nProcesando Impresiones...");
        terminal1.imprimirSiguiente();//Imprime el tp de diseño
        terminal1.imprimirSiguiente();//Imprime el Informne de 2026
        //Intentamos imprimir cuando ya no queda ningún documento
        terminal1.imprimirSiguiente();
    }
}
