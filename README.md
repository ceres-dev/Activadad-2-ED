# Informe
# Lista (doble enlace)
## Cómo funciona
Una lista doblemente enlazada está formada por nodos que contienen:
- Un valor (dato)
- Un puntero al siguiente nodo
- Un puntero al anterior nodo

```java
protected class Node{
    public T data;
    public Node next;
    public Node prev;
    public Node(Node prev, T data, Node next) {
        this.data = data;
        this.next = next;
        this.prev = prev;
    }

    @Contract(value = " -> new", pure = true)
    public @NonNull Node copy() {
        return new Node(this.prev, this.data, this.next);
    }

    @Override
    public String toString() {
        return "Node@[" + (prev == null ? null : prev.data) + "<-" + data + "->" + (next == null ? null : next.data) + "]";
    }
}
```
```mermaid
flowchart LR
    Node1-- next -->Node2
    Node2-- prev -->Node1

    Node2-- next -->Node3
    Node3-- prev -->Node2

    Node3-- next -->Node4
    Node4-- prev -->Node3

    Node4-- next -->End[null]
    Node1-- prev -->Start[null]
```
Esto permite recorrer la lista en ambos sentidos (adelante y atrás).
## Cómo se agregan elementos

Al inicio: se crea un nuevo nodo, su siguiente apunta al antiguo primer nodo, el anterior del antiguo primero apunta al nuevo, y la cabeza se actualiza.

Al final: se recorre hasta el último nodo, se enlaza el nuevo nodo como siguiente y se ajusta el anterior.

En medio: se cambian los punteros de los nodos adyacentes para insertar el nuevo.

## Cómo se recorren

Hacia adelante: desde cabeza hasta None usando el puntero siguiente.

Hacia atrás: desde cola (último nodo) hasta None usando el puntero anterior.

## Qué métodos implementó (típicos)
En este caso casi todos los métodos de `java.util.List`. pero normalmente son
- `add(E)`
- `get(int)`
- `remove(int)`
- `remove(E)`
- `contains(E)`
- `isEmpty()`
- `indexOf(E)`

## Requerimientos del sistema que resolvió usando listas
- Navegación bidireccional (ej. historial de páginas web: adelante/atrás).
- Inserción/eliminación eficiente en cualquier posición (sin desplazar elementos como en arreglos).
- Implementación de otras estructuras como colas y pilas (con listas dobles se evita el redimensionamiento).
- Gestión de memoria dinámica cuando no se conoce el tamaño máximo de antemano.

# Cola (Queue)
## Cómo funciona el principio FIFO
`FIFO = First In, First Out` (primero en entrar, primero en salir).
El primer elemento que se agrega es el primero en ser removido. Similar a una fila de personas.

## Cómo se implementó la atención en orden de llegada
Se usa una estructura donde los elementos se añaden por un extremo (final o rear) y se retiran por el otro (frente o front). Así se respeta estrictamente el orden de llegada.
Cómo se realizan operaciones de encolar y desencolar
- Encolar (enqueue): agregar un elemento al final de la cola.
- Desencolar (dequeue): remover el elemento del frente de la cola.
- Frente (front): consultar el primer elemento sin removerlo.
- Vacía (isEmpty): verificar si no hay elementos.
```java
public class QueueListMine<T> extends LinkedListMine<T> implements Queue<T> {
    @Override
    public boolean offer(T t) {
        return add(t);
    }

    @Override
    public T remove() {
        return removeFirst();
    }

    @Override
    public T poll() {
        if (firstNode == null) {
            return null;
        }
        T t = firstNode.data;
        firstNode = firstNode.next;
        return t;
    }

    @Override
    public T element() {
        return getFirst();
    }

    @Override
    public T peek() {
        if (firstNode == null) {
            return null;
        }else {
            return firstNode.data;
        }
    }
} 
```
# Requerimientos del sistema que resolvió usando colas

- Impresión en red o local: los documentos se encolan y se imprimen en orden.
- Atención al cliente en sistemas de turnos.
- Buffer de entrada de teclado (las teclas se procesan en el orden pulsado).
- Planificación de procesos en SO (cola de procesos listos o de E/S).
- Manejo de tareas asíncronas (ej. colas de mensajes en servidores). 

# Pila (Stack)
## Cómo funciona el principio LIFO
`LIFO = Last In, First Out` (último en entrar, primero en salir).
El elemento agregado más recientemente es el primero en ser retirado. Similar a una pila de platos.

## Cómo se implementó el historial o deshacer operaciones
Cada acción del usuario (escribir, borrar, formatear) se apila (`push`). Al presionar "Deshacer" (`undo`), se desapila (`pop`)
la última acción y se revierte. El historial de navegación (atrás) también usa pilas: cada página nueva se apila; al ir atrás se desapila.

## Cómo funcionan apilar y desapilar
- Apilar (push): agregar un elemento en el tope (top) de la pila.
- Desapilar (pop): remover el elemento del tope y devolverlo.
- Tope (top/peek): consultar el último elemento sin remover.
- Vacía (isEmpty): verificar si no hay elementos.

```java
public class StackListMine<T> extends LinkedListMine<T> implements Stack<T> {

    @Override
    public void push(T object) {
        addFirst(object);
    }

    @Override
    public T peek() {
        return getFirst();
    }

    @Override
    public T pop() {
        return remove(0);
    }
}
```

## Requerimientos del sistema que resolvió usando pilas
- Deshacer/Rehacer en editores de texto, gráficos, IDE.
- Evaluación de expresiones aritméticas (notación polaca, paréntesis).
- Llamadas a funciones y recursividad (pila de ejecución en la mayoría de lenguajes).
- Navegación entre pantallas en aplicaciones móviles o web (pila de vistas).
- Validación de sintaxis (balanceo de llaves, corchetes, paréntesis).
