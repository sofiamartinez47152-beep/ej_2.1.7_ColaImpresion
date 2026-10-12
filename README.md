# Ejercicio 2.1.7 - Cola de Impresión Centralizada
## Contexto del Problema
- Una oficina comparte una impresora de red de alto volumen. Múltiples terminales de usuario envían documentos a imprimir de manera concurrente. El sistema operativo de la central de impresión debe procesar los trabajos en orden estricto de llegada sin perder documentos ni duplicar tareas.
## Objetivo
-  Implementar un Singleton que coordine una estructura de datos tipo cola bajo un entorno de múltiples peticiones concurrentes.
### Requisitos funcionales:
* Permitir encolar nuevos documentos con metadatos asociados (nombre del archivo y autor).
* Procesar secuencialmente los documentos de la cola simulando la impresión física y eliminándolos conforme se completan.
### Restricciones técnicas:
* La estructura de la cola y los métodos de encolado y desencolado deben residir exclusivamente dentro de la instancia Singleton.
* La implementación debe contemplar mecanismos de seguridad ante concurrencia para evitar condiciones de carrera al manipular la estructura de datos.
# Salida por Consola
<img width="1199" height="417" alt="image" src="https://github.com/user-attachments/assets/08f0b823-ffe8-4d0b-a7bd-2c81a9739f0d" />
