<img width="100%" src="https://capsule-render.vercel.app/api?type=waving&color=0:ED8B00,100:ED8B00&height=260&section=header&text=Asociaci%C3%B3n%20Deportiva&desc=Bienvenidos%20usuarios%20a%20mi%20proyecto&fontSize=43&fontColor=ffffff&descSize=18&fontAlignY=38&descAlignY=58&animation=fadeIn"/>

<p align="justify">Este proyecto, llamado <b>asociación deportiva</b>, fue desarrollado en <b>java</b> como un ejercicio práctico para fortalecer la lógica de programación mediante la creación de un sistema de gestión de miembros y equipos deportivos desde la consola. El programa cuenta con un menú principal de siete opciones que permite <b>registrar, editar, eliminar, buscar, listar y consultar resúmenes estadísticos</b> de los registros deportivos. Cada registro almacena datos como el nombre del miembro o equipo, el tipo de registro, el deporte, la categoría, el entrenador, la edad o cantidad de integrantes, la fecha de inscripción, el teléfono, los logros y el estado, utilizando diez arreglos paralelos con una capacidad máxima de <b>10 registros durante la ejecución</b>. Durante su desarrollo se aplicaron conceptos fundamentales de programación, como variables, arreglos, estructuras condicionales, ciclos repetitivos y estructuras de selección, además de procesos para buscar, modificar, eliminar, reorganizar registros y analizar frecuencias. Este proyecto permite poner en práctica los conocimientos adquiridos en java y sirve como base para desarrollar sistemas de gestión más avanzados utilizando otros lenguajes y tecnologías.</p>

<h2 align="center">⚙️ Funcionamiento del menú principal</h2>

### ➕ Registrar miembro o equipo

<p align="justify">La opción <b>1) registrar miembro o equipo</b> permite almacenar un nuevo miembro o equipo deportivo en el sistema. Antes de realizar el registro, el programa comprueba que la cantidad de registros almacenados sea menor que la capacidad de los arreglos, utilizando la condición <b>total >= nombres.length</b> para determinar si se ha alcanzado el límite máximo de <b>10 registros</b>. Si existe espacio disponible, genera el identificador mediante la variable <b>id</b>, utilizando la operación <b>total + 1</b>, y solicita el <b>nombre del miembro o equipo, tipo de registro, deporte, categoría, entrenador, edad o cantidad de integrantes, fecha de inscripción, teléfono, logros y estado</b>. Los datos se almacenan en la posición correspondiente de sus respectivos arreglos. Finalmente, muestra el mensaje <b>"registro realizado correctamente."</b> e incrementa la variable <b>total</b> en uno. Si los arreglos alcanzan su capacidad máxima, presenta el mensaje <b>"no hay espacio para registrar mas miembros o equipos."</b>, impidiendo agregar otro registro.</p>

### ✏️ Editar registro

<p align="justify">La opción <b>2) editar registro</b> permite modificar la información de un miembro o equipo deportivo registrado. Primero, el programa comprueba si existen registros almacenados mediante la variable <b>total</b>. Si no hay registros, muestra el mensaje <b>"no existen registros."</b>. En caso contrario, utiliza un ciclo <b>for</b> para recorrer los registros y presentar el ID, nombre, tipo de registro, deporte, categoría, entrenador, edad o cantidad de integrantes, fecha de inscripción, teléfono, logros y estado de cada uno. Después, solicita el identificador del registro que se desea editar y comprueba que esté dentro del rango permitido mediante la condición <b>idEditar >= 1 && idEditar <= total</b>. Si la selección es válida, obtiene la posición correspondiente mediante <b>posicion = idEditar - 1</b> y solicita nuevamente los diez datos del registro, actualizando directamente los valores de los arreglos correspondientes. Finalmente, presenta el mensaje <b>"registro actualizado correctamente."</b>. Si el identificador no corresponde a un registro existente, muestra el mensaje <b>"id no encontrada."</b>.</p>

### 📋 Listar registros

<p align="justify">La opción <b>3) listar registros</b> permite visualizar todos los miembros y equipos deportivos registrados actualmente en el sistema. Antes de mostrar la información, el programa comprueba si la variable <b>total</b> es igual a cero. Si no existen registros, presenta el mensaje <b>"no existen registros."</b>. Si hay registros disponibles, muestra el encabezado <b>"lista de registros deportivos"</b> y utiliza un ciclo <b>for</b> para recorrer los diez arreglos desde la primera posición hasta el número total de registros almacenados. Durante el recorrido, muestra el identificador y los diez datos correspondientes a cada miembro o equipo. Esta función facilita consultar la información de todos los registros sin necesidad de buscar cada uno individualmente.</p>

### 🔎 Buscar registro

<p align="justify">La opción <b>4) buscar registro</b> permite localizar un miembro o equipo deportivo mediante su identificador. Primero, el programa comprueba si existen registros almacenados. Si no hay registros, muestra el mensaje <b>"no existen registros."</b>. En caso contrario, solicita el identificador mediante la variable <b>idBusqueda</b> y comprueba que esté dentro del rango permitido utilizando la condición <b>idBusqueda >= 1 && idBusqueda <= total</b>. Si el identificador es válido, calcula la posición mediante <b>posicion = idBusqueda - 1</b> y muestra los datos completos del registro encontrado: nombre, tipo de registro, deporte, categoría, entrenador, edad o cantidad de integrantes, fecha de inscripción, teléfono, logros y estado. Si el identificador introducido no corresponde a un registro existente, presenta el mensaje <b>"id no encontrada."</b>. La búsqueda se realiza directamente mediante el ID, sin recorrer los arreglos para comparar nombres.</p>

### 🗑️ Eliminar registro

<p align="justify">La opción <b>5) eliminar registro</b> permite eliminar un miembro o equipo deportivo mediante su identificador. Antes de comenzar, el programa comprueba que existan registros almacenados. Si no hay registros, muestra el mensaje <b>"no existen registros."</b>. Si existen registros, utiliza un ciclo <b>for</b> para presentar la información disponible. Después, solicita el ID que se desea eliminar mediante la variable <b>idEliminar</b> y verifica que esté dentro del rango válido utilizando la condición <b>idEliminar >= 1 && idEliminar <= total</b>. Si el registro existe, calcula su posición mediante <b>posicion = idEliminar - 1</b> y comienza el proceso de reorganización. Para mantener los registros ordenados, utiliza un ciclo <b>for</b> controlado por la variable <b>i</b>, que desplaza una posición hacia atrás los datos de los registros posteriores en los diez arreglos: <b>nombres, tiposRegistro, deportes, categorias, entrenadores, edadesIntegrantes, fechasInscripcion, telefonos, logros y estados</b>. Posteriormente, disminuye la variable <b>total</b> en uno y muestra el mensaje <b>"registro eliminado correctamente."</b>. Si el identificador no corresponde a un registro existente, presenta el mensaje <b>"id no encontrada."</b>.</p>

### 📊 Mostrar resumen

<p align="justify">La opción <b>6) mostrar resumen</b> permite consultar información estadística sobre los miembros y equipos deportivos registrados. Primero, el programa comprueba si existen registros mediante la variable <b>total</b>. Si no hay registros, muestra el mensaje <b>"no existen registros."</b>. En caso contrario, inicializa cinco contadores para clasificar los estados: <b>activos, inactivos, suspendidos, retirados y otrosEstados</b>. Después, utiliza un ciclo <b>for</b> para recorrer el arreglo <b>estados</b> y comparar cada valor mediante <b>equalsIgnoreCase()</b>, contabilizando los registros activos, inactivos, suspendidos, retirados y aquellos que pertenecen a otros estados. Posteriormente, realiza cinco análisis de frecuencia mediante ciclos <b>for</b> anidados, utilizando comparaciones con <b>equalsIgnoreCase()</b> para identificar el deporte más frecuente, la categoría más utilizada, el entrenador con más registros, el tipo de registro más frecuente y el estado más frecuente. Finalmente, muestra el total de registros, los cinco resultados de frecuencia y los cinco contadores de estados. Esta función permite obtener una visión general de la información almacenada en el sistema.</p>

### 🚪 Salir del menú principal

<p align="justify">La opción <b>7) salir</b> está destinada a finalizar la ejecución del programa y muestra el mensaje <b>"gracias por utilizar asociacion deportiva."</b>. El menú principal se encuentra dentro de una estructura repetitiva <b>do-while</b>, que mantiene el programa en funcionamiento mientras la opción seleccionada sea diferente de <b>7</b>. Cuando el usuario selecciona esta opción, el ciclo finaliza y posteriormente se ejecuta la instrucción <b>entrada.close()</b>, que cierra el objeto <b>Scanner</b> utilizado para capturar los datos desde la consola.</p>

<h2 align="center">🧠 Temas aplicados en el proyecto</h2>

### 📦 Variables

<p align="justify">En este proyecto se utilizan variables para almacenar la opción seleccionada en el menú, controlar la cantidad de registros deportivos almacenados, generar identificadores, seleccionar las posiciones de los registros que se desean editar, buscar o eliminar, recorrer los arreglos y realizar los diferentes cálculos estadísticos. También se utilizan variables para contabilizar los estados de los registros, identificar las categorías con mayor frecuencia y almacenar los resultados de los análisis realizados.</p>

🔢 **Opcion:** Almacena la opción seleccionada por el usuario en el menú principal.

📊 **Total:** Controla la cantidad actual de registros deportivos almacenados.

🆔 **Id:** Almacena el identificador generado para un nuevo registro.

✏️ **IdEditar:** Almacena el identificador del registro que se desea modificar.

🔎 **IdBusqueda:** Almacena el identificador del registro que se desea buscar.

🗑️ **IdEliminar:** Almacena el identificador del registro que se desea eliminar.

📍 **Posicion:** Determina la posición correspondiente al registro seleccionado dentro de los arreglos.

🔄 **I:** Funciona como contador en los ciclos <b>for</b> utilizados para recorrer y reorganizar los registros.

🔁 **J:** Controla los ciclos internos utilizados para comparar los datos y calcular las frecuencias de los diferentes elementos.

📊 **Activos, inactivos, suspendidos, retirados y otrosEstados:** Almacenan las cantidades de registros clasificados según su estado.

🏆 **DeporteMayor, categoriaMayor, entrenadorMayor, tipoMayor y estadoMayor:** Almacenan los valores que presentan la mayor frecuencia en sus respectivos análisis.

🔢 **CantidadDeporteMayor, cantidadCategoriaMayor, cantidadEntrenadorMayor, cantidadTipoMayor y cantidadEstadoMayor:** Almacenan las frecuencias máximas encontradas durante los análisis estadísticos.

### 🗃️ Arreglos

<p align="justify">En este proyecto se utilizan diez arreglos paralelos relacionados con los datos de cada miembro o equipo deportivo. Cada arreglo tiene una capacidad de <b>10 posiciones</b> y utiliza el mismo índice para representar la información correspondiente a un mismo registro. Por ejemplo, los datos de un registro almacenado en la posición <b>0</b> se encuentran distribuidos entre <b>nombres[0], tiposRegistro[0], deportes[0], categorias[0], entrenadores[0], edadesIntegrantes[0], fechasInscripcion[0], telefonos[0], logros[0] y estados[0]</b>. Esta organización permite recorrer, buscar, modificar, mostrar y eliminar los registros de manera ordenada.</p>

📝 **Nombres[10]:** Almacena los nombres de los miembros o equipos registrados.

📋 **TiposRegistro[10]:** Almacena los tipos de registro.

⚽ **Deportes[10]:** Almacena los deportes correspondientes a cada registro.

🏅 **Categorias[10]:** Almacena las categorías deportivas.

👤 **Entrenadores[10]:** Almacena los nombres de los entrenadores.

👥 **EdadesIntegrantes[10]:** Almacena las edades o cantidades de integrantes.

📅 **FechasInscripcion[10]:** Almacena las fechas de inscripción.

📞 **Telefonos[10]:** Almacena los teléfonos de contacto.

🏆 **Logros[10]:** Almacena los logros deportivos.

📌 **Estados[10]:** Almacena los estados actuales de los registros.

### 🔀 Estructuras condicionales

<p align="justify">En este proyecto se utilizan las estructuras <b>if</b>, <b>else if</b> y <b>else</b> para comprobar si existen registros almacenados antes de ejecutar determinadas operaciones, verificar la capacidad disponible de los arreglos, validar los identificadores seleccionados para editar, buscar o eliminar un registro y clasificar la información según su estado. También se utilizan condiciones para comparar las frecuencias encontradas durante los análisis estadísticos y determinar si un valor supera la frecuencia máxima actual. Estas estructuras permiten que el programa responda de manera diferente según las condiciones y los resultados de cada operación.</p>

### 🔄 Estructuras repetitivas

<p align="justify">En este proyecto se utilizan los ciclos <b>do-while</b> y <b>for</b>. El ciclo <b>do-while</b> mantiene activo el menú principal y permite ejecutar las diferentes opciones hasta que el usuario selecciona la opción <b>7</b>. Por otro lado, los ciclos <b>for</b> permiten recorrer los arreglos para mostrar, consultar y reorganizar los registros deportivos. También se utilizan ciclos <b>for</b> anidados para comparar los elementos de los arreglos y calcular las frecuencias de deportes, categorías, entrenadores, tipos de registro y estados.</p>

### 🎯 Estructura según

<p align="justify">El programa utiliza la estructura <b>switch</b> para evaluar el valor almacenado en la variable <b>opcion</b> y ejecutar el bloque de instrucciones correspondiente. Cada caso representa una operación específica del sistema: <b>registrar miembro o equipo, editar registro, listar registros, buscar registro, eliminar registro, mostrar resumen o salir</b>. También se utiliza el bloque <b>default</b> para presentar el mensaje <b>"opcion no valida."</b> cuando el usuario introduce un número que no corresponde a ninguna de las opciones definidas en el menú principal.</p>

### 🔢 Dimensionamiento de arreglos

<p align="justify">El programa utiliza la declaración de arreglos para establecer la capacidad de almacenamiento de los datos deportivos. Se definieron diez arreglos de tipo <b>String</b>, cada uno con una capacidad de <b>10 posiciones</b>, lo que permite administrar hasta diez miembros o equipos durante la ejecución. La cantidad de posiciones ocupadas se controla mediante la variable <b>total</b>, mientras que la expresión <b>nombres.length</b> permite consultar la capacidad del arreglo utilizado para controlar el límite de registros. De esta manera, las operaciones trabajan únicamente con los registros almacenados.</p>

### 🔄 Reorganización de registros

<p align="justify">Cuando se selecciona un registro para eliminarlo, el programa utiliza un ciclo <b>for</b> que comienza en la posición seleccionada y continúa mientras <b>i &lt; total - 1</b>. En cada repetición, los datos de la posición siguiente se copian sobre la posición actual en los diez arreglos: <b>nombres, tiposRegistro, deportes, categorias, entrenadores, edadesIntegrantes, fechasInscripcion, telefonos, logros y estados</b>. Después, la variable <b>total</b> disminuye en uno. De esta manera, los registros posteriores ocupan las posiciones disponibles sin dejar espacios vacíos entre los registros activos.</p>

<h2 align="center">¿Cómo se implementaron las operaciones crud en el proyecto?</h2>

<p align="justify">Las operaciones <b>crud</b> se implementaron mediante las opciones del menú principal, permitiendo administrar los miembros y equipos deportivos registrados. La operación <b>crear</b> corresponde a <b>registrar miembro o equipo</b>, donde se introducen los datos de un nuevo registro; <b>leer</b> se realiza mediante las opciones <b>listar registros y buscar registro</b>, que permiten consultar la información almacenada; <b>actualizar</b> corresponde a <b>editar registro</b>, donde se modifican los datos de un miembro o equipo existente; y <b>eliminar</b> se realiza mediante la opción <b>eliminar registro</b>, que permite retirar un registro y reorganizar los datos de los arreglos. Estas operaciones utilizan variables, arreglos, estructuras condicionales y ciclos para gestionar la información almacenada temporalmente durante la ejecución del programa.</p>

<h2 align="center">Diagrama de flujo del proyecto</h2>

<img src="./asociacion_deportiva.png" alt="diagrama de flujo de asociacion deportiva" width="100%">

<h2 align="center">🛡️ Validaciones del programa</h2>

### 📭 No existen registros

<p align="justify">Esta validación se utiliza en las opciones de <b>editar, listar, buscar, eliminar y mostrar resumen</b>. El programa comprueba si la variable <b>total</b> es igual a <b>0</b> y, si no existen registros almacenados, muestra el mensaje <b>"no existen registros."</b>. Esta comprobación evita continuar con las operaciones que necesitan información almacenada cuando el sistema está vacío.</p>

### ⚠️ Capacidad máxima de registros

<p align="justify">Esta validación se utiliza durante el registro de nuevos miembros o equipos para controlar la capacidad máxima de los arreglos. El programa comprueba si <b>total >= nombres.length</b> antes de permitir agregar un nuevo registro. Si existe espacio disponible, solicita los diez datos del registro y aumenta el contador <b>total</b> en uno. En caso contrario, muestra el mensaje <b>"no hay espacio para registrar mas miembros o equipos."</b>, impidiendo superar la capacidad máxima de diez registros.</p>

### ❌ Identificador no encontrado

<p align="justify">Esta validación se utiliza durante las operaciones de <b>editar, buscar y eliminar registro</b>. El programa comprueba que el identificador introducido sea mayor o igual a <b>1</b> y menor o igual al valor de <b>total</b>, mediante las condiciones correspondientes a cada operación. Si el identificador está dentro del rango permitido, calcula su posición utilizando la operación <b>id - 1</b> y realiza la acción solicitada. Si el ID no corresponde a un registro existente, muestra el mensaje <b>"id no encontrada."</b>. Esta comprobación evita acceder a posiciones que no corresponden a registros activos.</p>

### 📊 Clasificación de estados

<p align="justify">Esta validación se utiliza en la opción <b>mostrar resumen</b> para clasificar los registros según su estado. El programa compara los valores del arreglo <b>estados</b> mediante el método <b>equalsIgnoreCase()</b>, identificando los estados <b>"activo", "inactivo", "suspendido" y "retirado"</b>. Si un registro no coincide con ninguno de estos valores, se contabiliza en la variable <b>otrosEstados</b>. De esta manera, todos los registros se incluyen en alguno de los cinco contadores establecidos.</p>

### 🔎 Comparación de frecuencias

<p align="justify">Esta validación se utiliza durante los cinco análisis estadísticos de la opción <b>mostrar resumen</b>. El programa compara los valores de cada arreglo mediante el método <b>equalsIgnoreCase()</b> y contabiliza sus coincidencias utilizando ciclos <b>for</b> anidados. Después, comprueba si la frecuencia encontrada es mayor que la frecuencia máxima almacenada mediante el operador <b>&gt;</b>. Si se cumple la condición, actualiza el valor más frecuente y su contador correspondiente. Si dos valores presentan la misma frecuencia máxima, se conserva el primero que alcanzó ese máximo.</p>

### ⚠️ Opción no válida

<p align="justify">Esta validación se encuentra en el bloque <b>default</b> de la estructura <b>switch</b>. Cuando el usuario introduce un número que no corresponde a las siete opciones disponibles en el menú principal, el programa muestra el mensaje <b>"opcion no valida."</b>. Esta comprobación permite informar al usuario cuando selecciona una opción que no está definida en el sistema.</p>

<h2 align="center">🎯 Objetivo del proyecto</h2>

<p align="justify">El objetivo principal de este proyecto es fortalecer la <b>lógica de programación</b> mediante el desarrollo de un sistema de gestión de miembros y equipos deportivos en <b>java</b>. A través de su construcción se busca aplicar los conocimientos adquiridos sobre variables, arreglos, estructuras condicionales, ciclos repetitivos y estructuras de selección, integrándolos para resolver un problema de administración deportiva de manera organizada. Además, el proyecto permite comprender cómo registrar, consultar, modificar y eliminar información mediante arreglos paralelos, así como realizar análisis estadísticos utilizando ciclos anidados y comparaciones de cadenas. De esta manera, se establece una base para desarrollar sistemas de gestión más completos utilizando otros lenguajes y tecnologías.</p>

<img width="100%" src="https://capsule-render.vercel.app/api?type=waving&color=0:ED8B00,100:ED8B00&height=110&section=footer&text=%C2%A9%202026%20%7C%20L%C3%B3gica%20de%20programaci%C3%B3n%20hecha%20en%20java%20%7C%20asociaci%C3%B3n%20deportiva&fontSize=14&fontColor=FFFFFF&fontAlignY=87.5"/>