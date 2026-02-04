public class Pruebas {
        
    public static void main(String[] args) {
        LinkList Lista = new LinkList();

        Lista.AgregarFinal(5);
        Lista.AgregarFinal(15);
        Lista.AgregarFinal(8);
        Lista.AgregarFinal(25);
        Lista.AgregarInicio(2);

        Nodo DatoBuscado = Lista.BuscarDato(10);

        if (DatoBuscado != null){
            int valorBuscado = DatoBuscado.dato;
            System.err.println("Felicidades, Haz encontrado la tarea de prioridad " + valorBuscado);
        } else{
            System.err.println("No se ha encontrado la tarea con esta prioridad.");
        }
        
        Lista.MostrarLista();
    }

    static class Nodo{
        int dato;
        Nodo Next;

            Nodo(int dato){
                this.dato = dato;
                this.Next = null;
            }
        }

    static class LinkList{
        Nodo Head;

            LinkList(){
                this.Head = null;
            }

            public void MostrarLista(){
                Nodo nodoActual = Head;
                System.out.printf("Lista: ");
                while(nodoActual != null){
                    System.out.print(nodoActual.dato + " -> ");
                    nodoActual = nodoActual.Next;
                        }
                        System.out.println("null");
        }

            public void AgregarInicio(int dato){
                Nodo nodoAgregado = new Nodo(dato);

                nodoAgregado.Next = Head;
                Head = nodoAgregado;

            }

            public void AgregarFinal(int dato){
                Nodo nodoAgregado = new Nodo(dato);

                if(Head == null){
                    Head = nodoAgregado;
                    return;
                }

                Nodo Indice = Head;

                while(Indice.Next != null){
                    Indice = Indice.Next;
                }

                Indice.Next = nodoAgregado; 
            }

            public Nodo BuscarDato(int dato){
                if(Head == null){
                    return null;
                }

                Nodo busquedaNodo = Head;

                while(busquedaNodo != null){

                    if (busquedaNodo.dato == dato){
                        return busquedaNodo;
                    }

                    busquedaNodo = busquedaNodo.Next;
                }
                return null;
            }
    }
} 