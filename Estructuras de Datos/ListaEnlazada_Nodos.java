public class ListaEnlazada_Nodos {

    public static void main(String[] args) {
        ListaEnlazada Lista = new ListaEnlazada();

        Lista.InsertarDespues(10);
        Lista.InsertarDespues(20);
        Lista.InsertarDespues(30);

        Nodo encontrado = Lista.buscarNodo(20);

        if (encontrado != null) {
            // Si la función SÓLO devuelve el nodo, yo decido qué hacer con él:
            int valorExtraido = encontrado.dato;
            System.out.println("¡Éxito! El dato encontrado es: " + valorExtraido);
        } else {
            System.out.println("Error: El dato no existe en la lista.");
        }

        Lista.imprimirNodos("Lista");
    }

//Clase Nodo

    static class Nodo{
        int dato;
        Nodo Puntero;

        Nodo (int dato) {
            this.dato = dato;
            this.Puntero = null;
        }
    }

    static class ListaEnlazada{
        Nodo Cabeza;

        ListaEnlazada(){
            this.Cabeza = null;

        }


    public Nodo buscarNodo(int dato){
        
        if (Cabeza == null){
            return null;
        }

        Nodo nodoActual = Cabeza;

        while(nodoActual != null){

            if(nodoActual.dato == dato){;
                return nodoActual;
            }

            nodoActual = nodoActual.Puntero;
        }
        return null;
    }

    public boolean eliminarNodo(int dato) {
        // Caso 1: Lista vacía
        if (Cabeza == null) {
            return false;
        }

        Nodo nodoActual = Cabeza;
        Nodo nodoPrevio = null; // Siempre se mantiene un paso atrás

        // --- Parte 1: Encontrar el Nodo (Recorrido) ---
        
        // Recorrer: mientras haya nodos Y mientras el dato no coincida.
        while (nodoActual != null && nodoActual.dato != dato) {
            // En cada iteración:
            nodoPrevio = nodoActual;           // 1. nodoPrevio toma el lugar del actual
            nodoActual = nodoActual.Puntero;   // 2. nodoActual avanza un paso
        }

        // --- Parte 2: Evaluación y Eliminación ---

        // Caso 2: El dato NO se encontró (nodoActual es null)
        if (nodoActual == null) {
            return false; 
        }

        // Caso 3: El dato SÍ se encontró (nodoActual tiene el nodo a eliminar)
        
        // Sub-Caso 3a: Eliminar la Cabeza (nodoPrevio es null)
        if (nodoPrevio == null) {
            // La nueva Cabeza es el nodo que estaba después del nodo a eliminar.
            Cabeza = nodoActual.Puntero;
        } 
        
        // Sub-Caso 3b: Eliminar un nodo Intermedio o Final
        else {
            // CONEXIÓN CLAVE: El nodo anterior salta el nodo actual.
            // nodoPrevio.Puntero ahora apunta a donde apuntaba nodoActual.
            nodoPrevio.Puntero = nodoActual.Puntero; 
        }

        return true; // Éxito.
    }


    public void InsertarAntes(int dato){
        Nodo nuevoNodo = new Nodo(dato);
        nuevoNodo.dato = dato;
        nuevoNodo.Puntero = Cabeza;
        
        Cabeza = nuevoNodo;
        }

    public void InsertarDespues(int dato){
        Nodo nuevoNodo = new Nodo(dato);

        if (Cabeza == null) {
        Cabeza = nuevoNodo;
        return;
            }

        Nodo nodoActual = Cabeza;

        while (nodoActual.Puntero != null) {
        nodoActual = nodoActual.Puntero; 
            }

        nodoActual.Puntero = nuevoNodo;
        }

    public void imprimirNodos(String nombre_lista){
        Nodo nodoActual = Cabeza;
        System.out.printf(nombre_lista + ": ");
        while(nodoActual != null){
            System.out.print(nodoActual.dato + " -> ");
            nodoActual = nodoActual.Puntero;
                }
                System.out.println("null");
        }
    }
}
