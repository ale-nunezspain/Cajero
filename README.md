# Actividad: Sistema de Cajero Automático

## Información del estudiante

* Nombre: Alejandro Nuñez
* Curso: 4to medio A
* Colegio: Colegio El Belloto
* Fecha: 03/06/2026

## Lenguaje utilizado

* Java

## Descripción del programa

Este programa simula un cajero automático básico. Permite al usuario consultar su saldo, depositar dinero, retirar dinero y salir del sistema. Además, incluye una contraseña para acceder al menú principal y una validación para evitar retirar más dinero del disponible.

## Análisis del problema

### ¿Qué necesitabas hacer?

Necesitaba desarrollar un programa en Java que funcionara como un cajero automático, permitiendo realizar operaciones bancarias básicas mediante un menú interactivo.

### ¿Cómo pensaste la solución?

Primero identifiqué las funciones necesarias: consultar saldo, depositar dinero, retirar dinero y salir. Luego utilicé variables para almacenar el saldo, un ciclo para repetir el menú y estructuras condicionales para validar las operaciones.

### ¿Qué dificultades tuviste?

Al principio me costó comprender cómo repetir el menú hasta que el usuario eligiera salir y cómo validar que no se pudiera retirar más dinero del saldo disponible.

## Investigación realizada

### ¿Qué buscaste en internet?

* Cómo usar bien Scanner en Java.
* Cómo crear menús con switch.

### ¿Qué conceptos aprendiste?

* Aprendi que buscar una igualdad en un scanner era diferente dependiendo si usaba un Int o un String.

## Uso de Inteligencia Artificial

### ¿Qué le preguntaste a la IA?

1. ¿Cómo crear un menú interactivo en Java utilizando Scanner y switch?
2. ¿Cómo agregar una contraseña a un programa de cajero automático?
3. ¿Cómo validar que no se pueda retirar más dinero del saldo disponible?

### ¿Qué respuesta te sirvió?

Las explicaciones sobre el uso de Scanner, switch, do-while y las validaciones mediante if me ayudaron a desarrollar el programa correctamente.

### ¿Tuviste que modificar el código?

Sí. Adapté el código sugerido a los requisitos de la actividad, agregué la contraseña y ajusté los mensajes mostrados al usuario.

## Explicación del código

### Menú

El programa muestra un menú con las opciones disponibles para que el usuario seleccione una operación.

### Variables

Se utiliza una variable llamada saldo para almacenar el dinero disponible y otras variables para guardar depósitos, retiros y opciones seleccionadas.

### Condiciones

Las estructuras if permiten validar la contraseña y verificar que el usuario tenga suficiente saldo antes de retirar dinero.

### Ciclos

Se utiliza un ciclo do-while para que el menú se repita hasta que el usuario seleccione la opción de salir.

## Mejora implementada

Se agregó una contraseña de acceso al sistema para aumentar la seguridad del cajero automático.

## Evidencia

Al ejecutar el programa, primero se solicita una contraseña. Si es correcta, se muestra el menú principal. El usuario puede consultar saldo, depositar dinero o retirar dinero. El sistema actualiza el saldo después de cada operación y evita retiros superiores al dinero disponible.
