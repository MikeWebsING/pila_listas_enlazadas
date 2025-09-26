# 🔗 Implementación de Pila (Stack) con Listas Enlazadas

## Objetivo del Proyecto
El objetivo principal de este proyecto es demostrar la implementación de la estructura de datos **Pila (Stack)** utilizando **listas enlazadas (linked lists)**, lo que permite una gestión de memoria dinámica. Se busca ilustrar cómo las operaciones LIFO (Last-In, First-Out) se manejan sin la limitación de un tamaño fijo.

## Descripción General
Este programa de consola simula un sistema de gestión de herramientas donde los elementos se organizan y acceden siguiendo el principio de una pila. A diferencia de las implementaciones basadas en arreglos, esta versión utiliza nodos enlazados, lo que le confiere flexibilidad en el tamaño. Las operaciones disponibles incluyen:
- **Meter (Push):** Agrega una nueva herramienta a la cima de la pila, creando un nuevo nodo.
- **Sacar (Pop):** Elimina y devuelve la herramienta que se encuentra en la cima de la pila, ajustando los enlaces.
- **Vaciar Pila:** Muestra el contenido actual de la pila, recorriendo los nodos enlazados.
- **Verificar estado:** Comprueba si la pila está vacía o llena (aunque en una lista enlazada, la pila solo estaría "llena" por limitaciones de memoria del sistema).

Este proyecto es un ejemplo clave de cómo las estructuras de datos dinámicas pueden ofrecer mayor flexibilidad en la gestión de colecciones de elementos.

## Estructura de Datos Principal
- **Pila (Stack):** Implementada sobre una lista enlazada simple. Cada elemento de la pila es un nodo que contiene los datos de la herramienta y una referencia al siguiente nodo.
- **Lista Enlazada (Linked List):** Utilizada como el contenedor subyacente, permitiendo que la pila crezca o se encoja dinámicamente según sea necesario, a diferencia de los arreglos de tamaño fijo.

## Tecnologías Utilizadas
- **Lenguaje de Programación:** Java
- **Entorno de Desarrollo:** NetBeans

## Instrucciones Básicas para Ejecutar el Proyecto
1.  Abre el proyecto en NetBeans.
2.  Compila el proyecto.
3.  Ejecuta la clase `Main.java` (que contiene el método `main`).
4.  Sigue las opciones del menú en la consola para interactuar con la implementación de la pila dinámica.