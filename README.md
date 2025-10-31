# Sistema de Gestión de Equipos Agro-tecnológicos

**Autor:** AlejandroSagastume  
**Fecha:** 2025-10-31 
**Materia:** Programación Orientada a Objetos - Interfaces y Herencia

---

## DESCRIPCIÓN

Sistema integral de administración para controlar, monitorear y gestionar dispositivos agrícolas inteligentes de diferentes fabricantes en una finca o granja. El programa implementa una arquitectura robusta basada en principios SOLID con **20 clases Java** que demuestran dominio de herencia, polimorfismo y patrones de diseño.

---

## PROPÓSITO

Proporcionar una plataforma centralizada que permita:
- Gestionar múltiples tipos de equipos agro-tecnológicos
- Capturar datos de sensores en tiempo real
- Controlar sistemas de riego y bombeo automático
- Registrar histórico de operaciones
- Analizar consumo eléctrico de dispositivos
- Buscar y filtrar equipos de forma eficiente

---

## ¿QUÉ HACE EL PROGRAMA?

### Gestión de Dispositivos
El programa administra **16 dispositivos diferentes**:

| Categoría | Dispositivos | Cantidad |
|-----------|-------------|----------|
| **Sensores** | Suelo, Temperatura, Luz, Genérico | 5 |
| **Estaciones** | Meteorológica, Avanzada | 3 |
| **Drones** | Monitoreo, Aspersor | 2 |
| **Cámaras** | Térmica | 1 |
| **Sistemas de Riego** | Válvulas, Sistema Riego, Bombas | 4 |
| **TOTAL** | | **16** |

### Operaciones Principales
- ✓ **Listar todos** los equipos con consumo eléctrico
- ✓ **Buscar por ID** - Búsqueda exacta de dispositivos
- ✓ **Buscar por nombre** - Búsqueda parcial y flexible
- ✓ **Ordenar por consumo** - Clasificación de menor a mayor consumo eléctrico
- ✓ **Ver detalles** - Información completa de cada dispositivo

### Capacidades de Dispositivos
Los equipos implementan tres capacidades principales:

| Capacidad | Descripción | Dispositivos |
|-----------|-------------|--------------|
| **Medible** | Capturan datos (T°, humedad, etc.) | Sensores, Drones, Estaciones |
| **Accionable** | Ejecutan acciones (riego, bombeo) | Válvulas, Bombas, Sistemas |
| **Registrable** | Guardan histórico de operaciones | Mayoría de dispositivos |

