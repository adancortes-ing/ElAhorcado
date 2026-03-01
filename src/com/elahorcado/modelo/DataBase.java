package com.elahorcado.modelo;

public class DataBase {

    // <editor-fold defaultstate="collapsed" desc="DB de palabras">
    private static final String[][] datosAlimentos = {
        {
            "HAMBURGUESA", "SALCHICHA", "PIZZA", "EMPANADA", "TOCINO", "PLATANO", "ZANAHORIA", "HOTCAKES", "FRIJOLES", "LENTEJAS",
            "ARROZ", "JITOMATE", "GALLETAS", "TORONJA", "SANDWICH", "MANZANA", "BROCOLI", "ESPAGUETI", "PAPA", "HUEVO",
            "QUESO", "PESCADO", "POLLO", "AGUACATE", "CEBOLLA", "LECHUGA", "NARANJA", "SANDIA", "MELON", "PIÑA",
            "FRESA", "UVAS", "MANGO", "COCO", "CHOCOLATE", "DONA", "PASTEL", "TACO", "SUSHI", "YOGURT",
            "CACAHUATE", "ALMENDRA", "ESPINACA", "CALABAZA", "CHAMPIÑON", "CAMARON", "LANGOSTA", "CEREZA", "CIRUELA", "DURAZNO",
            "KIWI", "GUAYABA", "PAPAYA", "HIGO", "CHULETA", "CHURRO", "GELATINA", "LASAGNA", "POZOLE", "TAMAL",
            "NACHOS", "BURRITO", "PALOMITAS", "PISTACHE", "AVELLANA", "PIMIENTO", "PEPINO", "CEBADA", "AVENA", "CARNE"
        },
        {
            "Plato de comida rápida con pan circular y carne", "Embutido cilíndrico de carne picada", "Famoso disco de masa horneado de origen italiano", "Masa rellena doblada y frita o al horno", "Corte de cerdo curado con mucha grasa", "Fruta que crece en racimos y es rica en potasio", "Hortaliza de raíz que mejora la visión nocturna", "Panqueques esponjosos que se bañan en miel", "Semillas leguminosas básicas en la dieta mexicana", "Legumbres pequeñas en forma de disco",
            "Cereal blanco que es la base de la comida asiática", "Fruto rojo esencial para las salsas", "Postre horneado, crujiente y de muchos sabores", "Cítrico grande de sabor amargo y color rosado", "Dos rebanadas de pan con relleno al gusto", "Fruta que según el mito, tentó a Adán y Eva", "Vegetal verde que parece un bosque en miniatura", "Tipo de pasta larga y delgada", "Tubérculo versátil que se originó en los Andes", "Alimento con cáscara que es la base del desayuno",
            "Producto láteo sólido obtenido por maduración", "Carne acuática rica en ácidos grasos Omega 3", "Ave de granja más consumida en el mundo", "Fruta verde con una semilla grande y textura cremosa", "Bulbo con capas que suelta gases irritantes al corte", "Hortaliza de hojas verdes usada en casi toda ensalada", "Fruto cítrico cuyo nombre es también un color", "Fruta gigante con más del noventa por ciento de agua", "Fruto grande de cáscara rugosa y pulpa dulce", "Fruta tropical con cáscara de escamas y una corona",
            "Pequeño fruto rojo con las semillas por fuera", "Frutos pequeños que crecen en una vid", "Fruta de pulpa amarilla conocida como el rey del trópico", "Fruta con una cáscara muy dura y agua en su interior", "Derivado del cacao que libera endorfinas", "Pan dulce frito con un agujero en el centro", "Postre dulce que no falta en las celebraciones", "Tortilla de maíz rellena de diversos ingredientes", "Platillo japonés hecho con arroz y pescado", "Lácteo producido por la fermentación de bacterias",
            "Legumbre que crece bajo la tierra en una vaina", "Fruto seco ovalado con una cáscara dura", "Hoja verde que daba fuerza a Popeye", "Fruto naranja muy usado en las fiestas de Halloween", "Hongo comestible de forma redondeada", "Crustáceo pequeño que se vuelve rosado al cocinarse", "Crustáceo de lujo con grandes pinzas", "Fruta pequeña, roja y redonda con un hueso largo", "Fruta oscura que ayuda al tránsito intestinal", "Fruta aterciopelada con un hueso grande en el centro",
            "Fruta pequeña con piel marrón peluda y centro verde", "Fruta con muchas semillas y gran aroma", "Fruta alargada de pulpa naranja y semillas negras", "Fruto dulce con muchas semillas pequeñas por dentro", "Corte de costilla de cerdo o res", "Masa dulce frita alargada con azúcar y canela", "Postre tembloroso hecho a base de colágeno", "Platillo de láminas de pasta con carne y queso", "Caldo mexicano con granos de maíz y carne", "Masa de maíz envuelta en hojas de mazorca",
            "Triángulos de tortilla frita con queso", "Tortilla de harina rellena y enrollada", "Granos de maíz que explotan con el calor", "Fruto seco de color verde dentro de su cáscara", "Fruto seco que es el ingrediente base de la crema de avellanas", "Vegetal hueco de colores verde, rojo o amarillo", "Fruta verde alargada usada para refrescar la piel", "Cereal usado para fabricar la cerveza", "Cereal muy saludable que se suele comer en el desayuno", "Tejido muscular de animales usado como alimento"
        }
    };

    private static final String[][] datosAnimales = {
        {
            "LEON", "ELEFANTE", "JIRAFA", "DELFIN", "PERRO", "GATO", "BUHO", "TIGRE", "CANGURO", "ABEJA",
            "CHANGO", "OVEJA", "VACA", "PINGUINO", "SERPIENTE", "AGUILA", "COCODRILO", "TORTUGA", "CABALLO", "LOBO",
            "OSO", "BALLENA", "MARIPOSA", "CONEJO", "CEBRA", "LORO", "HIPOPOTAMO", "CARACOL", "ARANA", "ZORRO",
            "PANTERA", "ESCORPION", "CAMELLO", "AVESTRUZ", "KOALA", "MAPACHE", "MURCIELAGO", "RINOCERONTE", "COLIBRI", "FLAMENCO",
            "MEDUSA", "CALAMAR", "PANDA", "HAMSTER", "IGUANA", "PULPO", "NUTRIA", "HALCON", "AVISPA", "LLAMA",
            "JAGUAR", "CEBU", "MORSA", "PELICANO", "TOPO", "LINCE", "GALLO", "CISNE", "AVESTRUZ", "LANGOSTA"
        },
        {
            "Felino con gran melena que vive en manadas", "Posee los colmillos de marfil más grandes", "Tiene el mismo número de vértebras que un humano", "Usa la ecolocalización para navegar", "Posee un olfato miles de veces superior al humano",
            "Puede rotar sus orejas 180 grados", "Sus ojos están fijos, por eso gira la cabeza", "Sus rayas son únicas, como huellas dactilares", "Sus crías terminan de crecer en una bolsa", "Se comunican mediante movimientos tipo danza",
            "Primate con gran agilidad y cola prensil", "Su pupila es rectangular para ver depredadores", "Animal rumiante con cuatro estómagos", "Ave que puede sumergirse a grandes profundidades", "Percibe olores a través de su lengua bífida",
            "Tiene una vista capaz de enfocar presas pequeñas", "Reptil que puede cerrar sus fosas nasales bajo el agua", "Su caparazón está fusionado con su columna", "Duerme apoyado sobre sus cuatro patas", "Se guía por una estricta jerarquía de alfa",
            "Animal que ralentiza su metabolismo en invierno", "Mamífero que expulsa aire por un espiráculo", "Sufre una metamorfosis completa de cuatro etapas", "Sus dientes nunca dejan de crecer", "Equino con patrones de camuflaje disruptivo",
            "Ave capaz de imitar frecuencias de voz humana", "Pasa la mayor parte del día sumergido para enfriarse", "Posee una lengua áspera y miles de dientes microscópicos", "Produce seda más fuerte que el acero", "Cánido de cola espesa que habita en madrigueras",
            "Variación melánica de grandes felinos", "Arácnido con una glándula de veneno en el telson", "Almacena grasa en sus jorobas para sobrevivir", "Ave que pone los huevos más grandes del mundo", "Marsupial que se alimenta solo de eucalipto",
            "Mamífero nocturno con un antifaz natural", "Único mamífero capaz de volar activamente", "Posee un cuerno hecho de queratina comprimida", "Es la única ave capaz de volar hacia atrás", "Obtiene su color rosa por comer crustáceos",
            "Cuerpo gelatinoso compuesto 95 por ciento de agua", "Posee tres corazones y sangre azulada", "Su dieta es casi exclusivamente tallos de bambú", "Roedor que almacena comida en sus mejillas", "Reptil que puede desprender su cola para escapar",
            "Invertebrado con neuronas en cada tentáculo", "Mamífero acuático que duerme de la mano con otros", "Es el animal más veloz en picada del mundo", "Insecto con abdomen rayado y aguijón liso", "Camélido andino de lana muy apreciada",
            "El felino más grande del continente americano", "Bovino con una joroba pronunciada en el lomo", "Tiene largos colmillos y una espesa capa de grasa", "Ave con una gran bolsa gular bajo el pico", "Excava túneles y tiene ojos muy pequeños",
            "Felino con pinceles de pelo en las orejas", "Ave que anuncia el amanecer con su canto", "Ave acuática de cuello largo y nado elegante", "Ave corredora que no puede volar", "Crustáceo que cambia de caparazón al crecer"
        }
    };

    private static final String[][] datosMarcas = {
        {
            "NIKE", "ADIDAS", "APPLE", "NOKIA", "COCACOLA", "PEPSI", "TOYOTA", "SAMSUNG", "BIMBO", "FORD",
            "HONDA", "NISSAN", "PUMA", "ROLEX", "GUCCI", "ZARA", "SHEIN", "NETFLIX", "DISNEY", "GOOGLE",
            "AMAZON", "WALMART", "COSTCO", "TESLA", "ORACLE", "SONY", "MARVEL", "MATTEL", "HASBRO", "LEVI",
            "CORONA", "MODELO", "VICTORIA", "NESTLE", "DANONE", "KELLOGGS", "STARBUCKS", "SUBWAY", "MCDONALDS", "WENDYS",
            "BURGERKING", "DOMINOS", "NINTENDO", "XBOX", "PLAYSTATION", "NATURA", "AVON", "LOREAL", "COLGATE", "GILLETTE",
            "NIVEA", "BANANAREPUBLIC", "REDBULL", "MONSTER", "GATORADE", "SANTANDER", "VISA", "MASTERCARD", "SHELL", "CHEVRON",
            "ADOBE", "EBAY", "FEDEX", "HYUNDAI", "IKEA", "LEGO", "MICHELIN", "PAYPAL", "SPOTIFY", "YAHOO"
        },
        {
            "Lleva el nombre de la diosa griega de la victoria", "Marca alemana fundada por Adolf Dassler", "Popularizó el ratón y la interfaz gráfica", "Fue el mayor fabricante de teléfonos del mundo", "Su fórmula secreta es un mito industrial",
            "Originalmente se llamaba Brad's Drink en 1893", "Creadores del sistema Just in Time", "En coreano su nombre significa tres estrellas", "Líder mundial en panificación nacido en México", "Revolucionó la industria con la cadena de montaje",
            "El mayor fabricante de motores del mundo", "Marca japonesa creadora del modelo Skyline y el Z", "Fundada por el hermano del creador de Adidas", "Símbolo de estatus en alta relojería suiza", "Casa de moda italiana de lujo con la doble G",
            "Buque insignia del grupo textil Inditex", "Gigante asiático de la moda rápida por internet", "Empezó alquilando DVD por correo en 1997", "Empresa del ratón más famoso del mundo", "Su nombre viene del término matemático googol",
            "Comenzó como una librería en línea en Seattle", "La mayor corporación minorista del mundo", "Famosa cadena de almacenes por membresía", "Referente en energía y autos eléctricos", "Especialistas en software de bases de datos",
            "Marca japonesa que creó el Walkman", "La casa de las ideas creadora de los Vengadores", "Empresa de juguetes que fabrica a Barbie", "Fabricante de juegos como Monopoly y Risk", "Inventores de los vaqueros con remaches",
            "Cerveza mexicana presente en más de 180 países", "Marca cervecera que produce la famosa Especial", "La marca de cerveza más antigua de México", "Gigante suizo de la nutrición y salud", "Empresa francesa líder en productos lácteos",
            "Popularizó los cereales en el desayuno", "La mayor cadena de cafeterías del planeta", "Especialistas en sándwiches tipo submarino", "Popularizó el concepto de comida rápida", "Famosa por sus hamburguesas de carne cuadrada",
            "Su producto estrella se cocina a la parrilla", "Líder mundial en entrega de pizzas a domicilio", "Comenzó fabricando cartas Hanafuda en 1889", "Entrada de Microsoft en el mundo de las consolas", "Consola que introdujo el CD en los videojuegos",
            "Empresa brasileña de cosmética sustentable", "Pionera en la venta de cosméticos por catálogo", "El mayor grupo de belleza y cosmética del mundo", "Marca líder en productos de higiene bucal", "Inventores de la maquinilla de afeitar desechable",
            "Famosa por su crema en la lata azul", "Marca de ropa que nació con estilo safari", "Bebida que patrocina deportes extremos", "Bebida energética con logo de tres garras", "Bebida hidratante creada para deportistas",
            "Uno de los grupos bancarios más grandes de Europa", "Red de pagos electrónicos usada globalmente", "Eslogan: hay cosas que el dinero no puede comprar", "Empresa de hidrocarburos con logo de almeja", "Una de las mayores petroleras de Estados Unidos",
            "Creadores de Photoshop y el formato PDF", "Pioneros en las subastas y comercio por internet", "Líder mundial en servicios de logística y envío", "El mayor fabricante de autos de Corea del Sur", "Especialistas en muebles listos para armar",
            "Su nombre viene del danés 'juega bien'", "Famosa por sus neumáticos y guías de cocina", "Revolucionó los pagos en línea por correo", "Líder sueco en transmisión de música digital", "Fue el portal y buscador más grande de los 90"
        }
    };

    private static final String[][] datosPrendas = {
        {
            "PANTALON", "CAMISA", "CAMISETA", "VESTIDO", "FALDA", "CHAMARRA", "SUETER", "CALCETINES", "ZAPATOS", "TENIS",
            "BUFANDA", "GUANTES", "GORRO", "SOMBRERO", "CORBATA", "CINTURON", "SACO", "CHALECO", "PIJAMA", "CALZONCILLO",
            "SOSTEN", "MEDIAS", "BERMUDAS", "OVEROL", "IMPERMEABLE", "BATAMAR", "TRAJE", "UNIFORME", "DELANTAL", "TUNICA",
            "PANTUFLAS", "SANDALIAS", "BOTAS", "TACONES", "MOCASINES", "SUDADERA", "LEGGINS", "PAÑUELO", "CHAL", "BOINA",
            "CAPA", "CORSE", "BATA", "TOP", "SHORT", "MINIFALDA", "GABARDINA", "PAPILLON", "BOMBACHO", "MALLAS"
        },
        {
            "Prenda que cubre las piernas de forma separada", "Prenda de tela con cuello, botones y mangas", "Prenda informal de algodón, cuello redondo y manga corta", "Pieza de vestir femenina que cubre el cuerpo y las piernas", "Prenda que cuelga de la cintura hacia abajo",
            "Prenda gruesa de abrigo con cierre o botones", "Prenda de punto o lana para cubrir el torso", "Prenda de tela fina para cubrir los pies", "Calzado formal hecho generalmente de cuero", "Calzado deportivo cómodo con suelas de goma",
            "Tira de tela larga para abrigar el cuello", "Prenda que cubre las manos dedo por dedo", "Prenda de lana redonda para cubrir la cabeza", "Accesorio con ala para protegerse del sol", "Tira de tela anudada al cuello en trajes formales",
            "Accesorio de cuero o tela para sujetar el pantalón", "Chaqueta formal que forma parte de un traje", "Prenda sin mangas que se usa sobre la camisa", "Ropa ligera usada exclusivamente para dormir", "Ropa interior masculina",
            "Ropa interior femenina que brinda soporte", "Prenda elástica que cubre las piernas hasta la cintura", "Pantalones cortos que llegan hasta la rodilla", "Prenda de una sola pieza con tirantes", "Chaqueta de material plástico para la lluvia",
            "Ropa amplia usada al salir de la alberca o baño", "Conjunto de saco y pantalón coordinados", "Ropa distintiva de una escuela o trabajo", "Prenda que protege la ropa al cocinar", "Vestidura amplia y larga que llega a los pies",
            "Calzado suave y cómodo para usar dentro de casa", "Calzado abierto con tiras para el calor", "Calzado alto que cubre parte de la pierna", "Zapatos con una base elevada en el talón", "Calzado de cuero sin cordones muy cómodo",
            "Prenda deportiva con capucha y bolsillo frontal", "Pantalones muy ajustados y elásticos", "Trozo de tela cuadrado para la nariz o el cuello", "Manta de tela fina que se echa sobre los hombros", "Gorra redonda y plana de lana",
            "Prenda larga que se sujeta al cuello y cae por la espalda", "Prenda interior ajustada para estilizar el torso", "Prenda holgada que se usa al levantarse de la cama", "Prenda superior corta que deja ver el abdomen", "Pantalones muy cortos para el verano",
            "Falda muy corta que queda por encima de la rodilla", "Abrigo largo resistente al agua y al viento", "Moño elegante usado en el cuello de la camisa", "Pantalones anchos que se ajustan debajo de la rodilla", "Prenda muy delgada que cubre pies y piernas"
        }
    };

    private static final String[][] datosPaises = {
        {
            "ARGENTINA", "AUSTRALIA", "INDONESIA", "FILIPINAS", "MARRUECOS", "SUDAFRICA", "TAILANDIA", "VENEZUELA", "PORTUGAL", "COLOMBIA",
            "KAZAJISTAN", "MADAGASCAR", "SINGAPUR", "GUATEMALA", "PAQUISTAN", "MEXICO", "ESPAÑA", "FRANCIA", "ITALIA", "ALEMANIA",
            "JAPON", "CHINA", "EGIPTO", "BRASIL", "CANADA", "RUSIA", "INDIA", "GRECIA", "TURQUIA", "SUIZA",
            "CHILE", "PERU", "ECUADOR", "PANAMA", "BOLIVIA", "URUGUAY", "PARAGUAY", "COSTARICA", "CUBA", "VIETNAM",
            "COREA", "NORUEGA", "SUECIA", "FINLANDIA", "PAISESBAJOS", "BELGICA", "IRLANDA", "ESCOCIA", "KENIA", "NUEVAZELANDA",
            "UCRANIA", "POLONIA", "AUSTRIA", "HUNGRIA", "RUMANIA", "BULGARIA", "CROACIA", "SERBIA", "REPUBLICACHECA", "ESLOVAQUIA",
            "MONACO", "ISLANDIA", "JORDANIA", "IRAN", "IRAQ", "ARABIASAUDITA", "ISRAEL", "LIBANO", "ETIOPIA", "NIGERIA"
        },
        {
            "País con el pico más alto de América, el Aconcagua", "Nación que ocupa todo un continente", "El archipiélago más grande del mundo", "País asiático con más de siete mil islas", "Reino africano a solo catorce km de Europa",
            "Nación con tres capitales diferentes", "Antiguamente conocido como el Reino de Siam", "País con la cascada más alta del mundo", "País más occidental de Europa continental", "Principal productor mundial de esmeraldas",
            "El país sin salida al mar más grande del mundo", "Hogar de la mayoría de los baobabs del planeta", "Nación con el jardín botánico más futurista", "País con la mayor cantidad de sitios mayas", "Hogar del segundo pico más alto del mundo, el K2",
            "País con la mayor población de habla hispana", "Nación con el segundo mayor número de sitios UNESCO", "El país más visitado del mundo por turistas", "País con más sitios patrimonio de la humanidad", "Líder mundial en la industria automotriz europea",
            "Archipiélago con más de seis mil ochocientas islas", "País con la red de trenes de alta velocidad más larga", "Cuna de una de las civilizaciones más antiguas", "Posee la mayor biodiversidad del planeta", "País con la costa más larga del mundo",
            "Nación que abarca once husos horarios", "País con la mayor democracia del mundo", "Nación con más de dos mil islas en el Mediterráneo", "Puente natural entre Europa y Asia", "País que no ha estado en guerra desde 1815",
            "País más largo y angosto del mundo", "Posee la ciudad más alta del mundo, La Rinconada", "Único país con el nombre de una línea imaginaria", "País donde se une el océano Atlántico y el Pacífico", "Nación con el espejo de sal más grande del mundo",
            "País con el índice de alfabetización más alto de AL", "Nación bilingüe donde domina el guaraní", "País que protege más del 25 por ciento de su territorio", "La isla más grande del Caribe", "Famoso por sus formaciones rocosas en Ha Long Bay",
            "Península dividida por el paralelo 38", "País con los túneles viales más largos del mundo", "Hogar de la empresa de música Spotify", "Considerado el país más feliz del mundo", "País famoso por sus molinos y diques",
            "Sede de las principales instituciones de la UE", "Conocida como la Isla Esmeralda", "Nación del legendario monstruo del Lago Ness", "Famoso por sus reservas de safaris y el Masái Mara", "País donde se filmó El Señor de los Anillos",
            "El granero de Europa por su producción de granos", "País donde nació el astrónomo Copérnico", "Cuna de compositores como Mozart y Strauss", "Nación famosa por sus aguas termales y el Danubio", "Hogar de la región histórica de Transilvania",
            "País famoso por sus rosas y yogur búlgaro", "Nación con más de mil islas en el mar Adriático", "País de origen del tenista Novak Djokovic", "País famoso por sus castillos y cristales de Bohemia", "País que se separó pacíficamente en 1993",
            "Segundo país más pequeño del mundo", "Tierra de fuego y hielo con muchos volcanes", "Hogar de la antigua ciudad de Petra", "Antiguamente conocido como Persia", "Cuna de la civilización sumeria en Mesopotamia",
            "País con las mayores reservas de petróleo del mundo", "Estado con el punto más bajo de la tierra", "País famoso por sus cedros milenarios", "Único país africano que nunca fue colonizado", "País más poblado del continente africano"
        }
    };

    private static final String[][] datosNombres = {
        {
            "ALEJANDRO", "FRANCISCO", "VALENTINA", "SEBASTIAN", "GABRIELA", "GUILLERMO", "ESTEFANIA", "SANTIAGO", "MARCELA", "FERNANDO",
            "RICARDO", "MAURICIO", "CONSTANZA", "LEONARDO", "ESPERANZA", "EMILIANO", "BENJAMIN", "CRISTOBAL", "DOMINICO", "EMMANUEL",
            "FEDERICO", "GREGORIO", "HUMBERTO", "IGNACIO", "JERONIMO", "LUCIANO", "ORLANDO", "PATRICIO", "RODRIGO", "SALVADOR",
            "TRINIDAD", "WILFREDO", "ALBERTO", "AUGUSTO", "BERNARDO", "CLAUDIO", "EDMUNDO", "GUSTAVO", "HORACIO", "JOAQUIN",
            "LORENZO", "MARIANO", "NICOLAS", "OCTAVIO", "PASCUAL", "QUINTIN", "ROBERTO", "SILVESTRE", "VICENTE", "ZACARIAS",
            "ADRIAN", "BEATRIZ", "DANIELA", "ELENA", "FELIPE", "IÑIGO", "NATALIA", "REGINA", "TERESA", "URSULA"
        },
        {
            "Significa el protector o el que rechaza a los enemigos", "Nombre que hace referencia a un origen francés", "Deriva del latín y significa la que tiene mucha salud", "Significa digno de respeto o el que es venerado", "Nombre de origen hebreo que significa fuerza de Dios",
            "Significa aquel que está protegido por su voluntad", "Proviene del griego y significa la bien coronada", "Nombre que significa el que sustituye o el suplantador", "Deriva de Marte, dios de la guerra en la mitología", "Significa el que se atreve a todo por la paz",
            "Nombre que se traduce como el rey muy poderoso", "Significa el que tiene la piel oscura o es de Mauritania", "Nombre que hace honor a la firmeza y la perseverancia", "Significa el que es fuerte y valiente como un león", "Nombre que representa una de las tres virtudes teologales",
            "Significa el que es muy trabajador y constante", "En el Génesis, es el hijo menor y preferido de Jacob", "Nombre que significa el que lleva a Cristo en su interior", "Significa aquel que pertenece enteramente al Señor", "Nombre profético que significa Dios está con nosotros",
            "Significa aquel que gobierna para traer la paz", "Proviene del griego y significa el que siempre vigila", "Nombre de origen germánico que significa gigante brillante", "Significa aquel que es fogoso o que nació del fuego", "Nombre que se traduce como el de nombre sagrado",
            "Significa aquel que nació bajo la luz o el que brilla", "Significa famoso en todo el territorio por su gloria", "Nombre que identifica a aquel que es de linaje noble", "Significa guerrero famoso o líder lleno de gloria", "Nombre cristiano que hace referencia a la redención",
            "Nombre que evoca el misterio de la divina unidad", "Significa aquel que desea la paz para su pueblo", "Nombre que significa aquel que brilla por su nobleza", "Título romano que significa venerable o majestuoso", "Significa aquel que es tan fuerte como un oso",
            "Nombre romano que significa aquel que camina con dificultad", "Significa el que protege sus bienes y su tierra", "Nombre de origen sueco que significa apoyo de los gados", "Significa aquel que tiene buena vista o buen vaticinio", "Significa aquel a quien Dios le da firmeza",
            "Significa el coronado con las hojas del árbol de la paz", "Nombre que hace referencia al mar o a la Virgen María", "Significa el que lleva al pueblo hacia la victoria", "Nombre romano dado antiguamente al octavo hijo", "Significa el que nació en la fiesta de la Pascua",
            "Nombre que tradicionalmente se daba al quinto hijo", "Significa aquel que brilla por su fama y prestigio", "Nombre que significa el que pertenece a la selva", "Significa el que consigue la victoria o el vencedor", "Nombre bíblico que significa Dios se ha acordado",
            "Nombre que hace referencia a la ciudad del mar Adriático", "Significa la que hace feliz o la que trae alegría", "Nombre que se traduce como Dios es mi juez", "Significa aquella que brilla o es antorcha resplandeciente", "Significa aquel que es un gran amigo de los caballos",
            "Nombre de origen vasco que significa lugar en la ladera", "Significa aquella que nació en el día de Navidad", "Nombre que significa la que reina o la reina del cielo", "Significa la que es experta en la caza o la cosechadora", "Significa aquella que es pequeña y fuerte como una osa"
        }
    };

    private static final String[][] datosObjetos = {
        {
            "TELEVISION", "REFRIGERADOR", "MICROONDAS", "LICUADORA", "CAFETERA", "ESCRITORIO", "DORMITORIO", "VENTILADOR", "ALMOHADA", "COLCHON",
            "LAMPARA", "ESPEJO", "CUADRO", "CORTINA", "ALFOMBRA", "TENEDOR", "CUCHILLO", "CUCHARA", "SARTEN", "CAZUELA",
            "CEPILLO", "TOALLA", "JABONERA", "ROPERO", "ESTANTE", "PLANCHA", "ESCOBA", "TRAPEADOR", "RELOJ", "TELEFONO",
            "SILLON", "LAVADORA", "SECADORA", "TOSTADORA", "ASPIRADORA", "BASCULA", "CENTRIFUGA", "LAVAVAJILLAS", "REDUCTOR", "EXPRIMIDOR",
            "ALACENA", "PERCHERO", "BAUL", "COMODA", "BURO", "BANCO", "MACETA", "REVISTERO", "CENICERO", "CUCHARON",
            "PELADOR", "DESTAPADOR", "SACACORCHOS", "RALLADOR", "EMBUDO", "COLADERA", "CHAROLA", "FRASCO", "FLORERO", "BOCINA",
            "AUDIFONOS", "TECLADO", "MOUSE", "LAPTOP", "TABLETA", "CARGADOR", "BATERIA", "LINTERNA", "ESTUFA", "HORNO"
        },
        {
            "Dispositivo para ver programas y películas", "Mantiene los alimentos a baja temperatura", "Usa ondas electromagnéticas para calentar", "Aparato con aspas para triturar alimentos", "Máquina para infusionar granos molidos",
            "Mueble diseñado para escribir o trabajar", "Pieza de la casa destinada al descanso", "Aparato que genera corriente de aire", "Soporte blando para el cuello al dormir", "Superficie acolchada sobre la cama",
            "Objeto que sostiene una bombilla de luz", "Superficie pulida que devuelve la imagen", "Obra artística colgada en la pared", "Tela que cuelga para cubrir el paso de luz", "Tejido que cubre una parte del suelo",
            "Utensilio con púas para pinchar comida", "Herramienta con filo para partir alimentos", "Utensilio cóncavo para líquidos o caldos", "Recipiente metálico para saltear o freír", "Olla profunda para preparar guisos",
            "Objeto con cerdas para peinar o limpiar", "Tejido absorbente para el aseo personal", "Recipiente pequeño para colocar el jabón", "Mueble grande para colgar y guardar ropa", "Tabla horizontal fijada para poner cosas",
            "Aparato que usa calor para alisar la ropa", "Utensilio de cerdas largas para el suelo", "Herramienta para limpiar el piso con agua", "Instrumento que mide el paso del tiempo", "Dispositivo para comunicación a distancia",
            "Asiento individual cómodo con apoyabrazos", "Máquina para lavar prendas automáticamente", "Aparato para quitar la humedad a la ropa", "Aparato para dorar rebanadas de pan", "Máquina que succiona el polvo del suelo",
            "Instrumento para medir el peso corporal", "Aparato para secar vegetales o ropa", "Electrodoméstico para limpiar la vajilla", "Pieza para ajustar el tamaño de un asiento", "Herramienta para sacar jugo a las frutas",
            "Armario de cocina para víveres o vajilla", "Soporte para colgar abrigos o sombreros", "Caja grande con tapa para guardar tesoros", "Mueble bajo con cajones para la ropa", "Mesa pequeña al lado de la cama",
            "Asiento sin respaldo ni apoyabrazos", "Recipiente para cultivar plantas en casa", "Mueble u objeto para organizar lecturas", "Recipiente para los restos de cigarrillos", "Cuchara grande para servir sopas",
            "Utensilio para quitar la piel a vegetales", "Herramienta para quitar tapas metálicas", "Instrumento para sacar tapones de madera", "Utensilio de cocina para desmenuzar", "Instrumento para trasvasar líquidos",
            "Malla para separar sólidos de líquidos", "Recipiente plano para servir varios platos", "Envase de vidrio o plástico con tapa", "Recipiente para poner flores con agua", "Dispositivo que amplifica el sonido",
            "Aparatos individuales para escuchar música", "Periférico con letras para escribir", "Dispositivo para mover el cursor", "Computadora portátil y compacta", "Pantalla táctil de uso personal",
            "Accesorio para dar energía a dispositivos", "Objeto que almacena energía eléctrica", "Fuente de luz portátil con baterías", "Aparato con quemadores para cocinar", "Cámara cerrada para asar alimentos"
        }
    };

    private static final String[][] datosProfesiones = {
        {
            "ABOGADO", "MEDICO", "INGENIERO", "MAESTRO", "ARTISTA", "MUSICO", "DENTISTA", "CHEF", "MESERO", "PILOTO",
            "POLICIA", "BOMBERO", "MILITAR", "PINTOR", "ESCRITOR", "POETA", "ACTOR", "CANTANTE", "BAILARIN", "MODELO",
            "FOTOGRAFO", "PERIODISTA", "LOCUTOR", "CIENTIFICO", "ASTRONAUTA", "BIOLOGO", "QUIMICO", "FISICO", "GEOLOGO", "ARQUEOLOGO",
            "PSICOLOGO", "ABOGADA", "VETERINARIO", "ARQUITECTO", "DISEÑADOR", "PROGRAMADOR", "CONTADOR", "ECONOMISTA", "ALBAÑIL", "CARPINTERO",
            "PLOMERO", "ELECTRICISTA", "MECANICO", "SASTRE", "COSTURERA", "BARBERO", "ESTILISTA", "GRANJERO", "PESCADOR", "MINERO",
            "CARTERO", "CHOFER", "REPARTIDOR", "CAJERO", "VENDEDOR", "FARMACEUTICO", "ENFERMERA", "BIBLIOTECARIO", "TRADUCTOR", "JUEZ",
            "POLITICO", "DIPLOMATICO", "ESCULTOR", "JOYERO", "RELOJERO", "PANADERO", "PASTELERO", "CARNICERO", "CERRAJERO", "SOLDADOR"
        },
        {
            "Defiende a personas en juicios legales", "Profesional que cura enfermedades y dolencias", "Aplica conocimientos técnicos para resolver problemas", "Persona que se dedica a la enseñanza", "Persona que crea obras con valor estético",
            "Crea o interpreta composiciones sonoras", "Especialista en el cuidado de los dientes", "Líder profesional en una cocina", "Atiende a los clientes en un restaurante", "Persona encargada de conducir una aeronave",
            "Encargado de mantener el orden público", "Apaga fuegos y rescata personas en peligro", "Persona que sirve en las fuerzas armadas", "Crea obras de arte usando pinceles y colores", "Persona que redacta libros o artículos",
            "Escribe obras con rima y belleza literaria", "Interpreta un papel en teatro o cine", "Persona que usa su voz como instrumento musical", "Expresa arte mediante movimientos del cuerpo", "Persona que exhibe prendas de moda",
            "Captura imágenes con una cámara profesional", "Investiga y comunica noticias a la sociedad", "Persona que habla profesionalmente en radio", "Busca nuevos conocimientos mediante experimentos", "Viaja al espacio exterior en naves",
            "Estudia a los seres vivos y su entorno", "Especialista en la composición de la materia", "Estudia las leyes de la energía y el movimiento", "Especialista en el estudio de la tierra y rocas", "Estudia civilizaciones antiguas por sus restos",
            "Especialista en el estudio de la mente humana", "Mujer experta en leyes y defensa jurídica", "Médico especialista en salud animal", "Diseña edificios y estructuras urbanas", "Crea la apariencia visual de objetos o marcas",
            "Escribe código para crear software y apps", "Lleva el control financiero de una empresa", "Estudia la producción y consumo de riqueza", "Oficio de construir muros con ladrillos", "Trabaja la madera para crear muebles",
            "Instala y repara tuberías de agua", "Instala y mantiene sistemas de energía", "Repara motores y sistemas de vehículos", "Crea o arregla ropa a la medida", "Oficio de coser y confeccionar prendas",
            "Se encarga de cortar el cabello y la barba", "Especialista en belleza y cuidado del cabello", "Trabaja la tierra y cuida del ganado", "Persona que captura peces para el comercio", "Extrae minerales y metales de la tierra",
            "Entrega correspondencia y paquetes a domicilio", "Persona que conduce vehículos de transporte", "Entrega pedidos directamente al consumidor", "Encargado de cobrar el dinero en una tienda", "Ofrece productos o servicios a los clientes",
            "Prepara y despacha medicamentos", "Persona que asiste a los médicos y pacientes", "Organiza y cuida los libros de una colección", "Convierte textos de un idioma a otro", "Autoridad que imparte justicia en un tribunal",
            "Persona que se dedica a los asuntos del gobierno", "Representa a su país en el extranjero", "Crea figuras con barro, piedra o metal", "Fabrica o repara artículos de metales preciosos", "Oficio de fabricar y arreglar relojes",
            "Persona que amasa y hornea el pan", "Especialista en crear postres y dulces", "Persona que corta y vende carne al público", "Repara cerraduras y fabrica llaves", "Une piezas de metal usando calor extremo"
        }
    };

    private static final String[][] datosPlantas = {
        {
            "GIRASOL", "ROSA", "TULIPAN", "ORQUIDEA", "MARGARITA", "LAVANDA", "LOTO", "JAZMIN", "CLAVEL", "AZUCENA",
            "BEGONIA", "GARDENIA", "DALIA", "ALOEVERA", "CACTUS", "HELECHO", "BAMBU", "PINO", "ENCINO", "PALMERA",
            "OLIVO", "MENTA", "ROMERO", "ALBAHACA", "CEBADA", "TRIGO", "MAIZ", "MAGUEY", "CAÑA", "HORTENSIA"
        },
        {
            "Flor que gira buscando la luz del sol", "Famosa flor con espinas en su tallo", "Flor bulbosa muy asociada a los Paises Bajos", "Flor exótica conocida por su elegancia y formas", "Flor sencilla con pétalos blancos y centro amarillo",
            "Planta de color lila con un aroma muy relajante", "Flor acuática sagrada en muchas culturas", "Flor blanca de aroma intenso que florece de noche", "La flor nacional de España, muy usada en festejos", "Flor elegante también conocida como lirio",
            "Planta de sombra con flores de colores vibrantes", "Flor blanca muy fragante usada en perfumes", "La flor nacional de México, de pétalos múltiples", "Planta suculenta usada para curar quemaduras", "Planta del desierto que almacena agua en su tallo",
            "Planta muy antigua que se reproduce por esporas", "Gramínea gigante que es el alimento del panda", "Árbol de hojas perennes en forma de aguja", "Árbol de madera dura que produce bellotas", "Planta tropical de tronco largo y hojas en penacho",
            "Árbol mediterráneo que produce aceitunas", "Hierba refrescante usada en bebidas y postres", "Arbusto aromático muy usado en la cocina y remedios", "Hierba esencial para el pesto y la cocina italiana", "Cereal que es el ingrediente base de la cerveza",
            "Cereal principal para la fabricación del pan", "Planta base de la dieta mesoamericana", "Planta suculenta de la que se extrae el tequila", "Planta alta de la que se obtiene el azúcar", "Arbusto con grandes grupos de flores en forma de bola"
        }
    };

    // </editor-fold>
    private static final Categoria[] categorias = {
        new Categoria("ALIMENTOS", datosAlimentos), // 70 Palabras
        new Categoria("ANIMALES", datosAnimales), // 60 Palabras
        new Categoria("FLORES Y PLANTAS", datosPlantas), // 30 Palabras
        new Categoria("MARCAS", datosMarcas), // 70 Palabras
        new Categoria("NOMBRES", datosNombres), // 60 Palabras
        new Categoria("PRENDAS DE VESTIR", datosPrendas), // 50 Palabras
        new Categoria("PROFESIONES Y OFICIOS", datosProfesiones), // 70 Palabras
        new Categoria("PAISES", datosPaises), // 70 Palabras
        new Categoria("OBJETOS DEL HOGAR", datosObjetos) // 70 Palabras
    };
    
    public static int getTotalPalabras(int idxCategoria){
        int palabras = categorias[idxCategoria].getDatos()[0].length;
        return palabras;
    }
    
    public static String getPista(int idxCategoria, int numAzar){
        String pista = categorias[idxCategoria].getDatos()[1][numAzar];
        return pista;
    }
    
    public static String getPalabra(int idxCategoria, int numAzar){
        String palabra = categorias[idxCategoria].getDatos()[0][numAzar].toUpperCase();
        return palabra;
    }
    
    public static int numCategorias(){
        int catDisponibles = categorias.length;
        return catDisponibles;
    }
    
    public static String catNombre(int idx){
        String nombre = categorias[idx].getNombre();
        return nombre;
    }

}

class Categoria {

    private final String nombre;
    private final String[][] datos;

    public Categoria(String nombre, String[][] datos) {
        this.nombre = nombre;
        this.datos = datos;
    }

    public String getNombre() {
        return nombre;
    }

    public String[][] getDatos() {
        return datos;
    }
    
    

}
