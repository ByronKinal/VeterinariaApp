
# Sistema Veterinario Byron - Proyecto Académico

##  Propósito
Sistema de gestión veterinaria desarrollado como proyecto educativo para el curso de programación.

##  Requisitos Académicos
- Asignatura Programación Avanzada  
- Estudiante Byron Steve Pineda Luna  
- Grado Quinto Perito en Informática  
- Tecnologías evaluadas:  
  ✔ JavaFX (GUI)  
  ✔ MySQL (Base de datos)  
  ✔ Patrón MVC  

## ️ Guía de Usuario (Básica)

### 1. Inicio de Sesión

- Ingrese credenciales proporcionadas por el administrador
- Botón *"Aceptar"* para acceder al sistema

### 2. Menú Principal
 3 Secciones principales 
1. Veterinaria: Gestión clínica (mascotas, citas, vacunas, etc)  
2. Recepción: Facturación, consultas, recetas, etc  
3. Administración: Clientes, empleados, proveedores etc 



##   Instalación
 
# Requisitos
- JDK 21
- JavaFX 23.0.2
- mysql-connector-java-5.1.47.jar

# Pasos
1. Clonar base de datos  que se encuentra en database
2. Ejecutar script SQL proporcionado
3. Configurar conexión en `Conexion.java`

org.byronpineda/
├── controller/        
│   ├── MascotaController.java
│   ├── CitaController.java
│   └── ...
├── database/
│   └── Conexion.java  
│   └── Veterinaria 2.sql  
├── model/           
│   ├── Mascota.java
│   ├── Cliente.java
│   └── ...
├── resources/
│   ├── css/           
│   ├── img/          
│   └── view/          
└── system/
    └── Main.java     