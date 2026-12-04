# ComputerCenterShop — pràctica integradora RA2

> **Plantilla de l'equip.** Copieu aquest fitxer al vostre repositori de treball i completeu-lo a mesura que avanceu. No inclou solucions de codi: les decisions, proves i explicacions han de ser vostres.

## Fitxa de l'equip

- Integrants: **Alex Alcaraz Castillo** i **Thiago Prieto Calvo**
- Repositori compartit: **https://github.com/ThiagoBemen3/ComputerCenterShopv1_javafx**
- Branca de treball habitual: **main**
- Data d'inici: **2026-11-12**
- Última actualització: **2026-12-03**

## Propòsit del projecte

En aquesta pràctica desenvolupem una aplicació Java que accedeix a una base de dades relacional amb JDBC. Treballem sobre el projecte *starter* indicat pel professorat i fem servir el backlog RA2 per organitzar les tasques, els commits, les proves i les decisions tècniques.

El repositori ha de mostrar el procés de treball real de l'equip. No es tracta només d'arribar a una aplicació que s'executi: també cal poder explicar què s'ha canviat, com s'ha comprovat i per què la decisió correspon a cada *issue*.

## Punt de partida

- Repositori *starter* utilitzat: **ComputerCenterShop_v1_javafx_starter (facilitat pel professorat)**
- Gestor de base de dades relacional utilitzat: **H2 Database, en mode fitxer local (sense servidor)**
- Connector utilitzat: **H2 JDBC, `com.h2database:h2:2.2.224`, declarat al `pom.xml`**
- Entorn de desenvolupament: **Eclipse 2026-09 amb Maven integrat (m2e) i Java 25**
- Comandament o acció que fem servir per comprovar l'execució: **a Eclipse, clic dret a `src/main/Ra2JdbcDemo.java` → Run As → Java Application**

> No incorporeu ORM, Hibernate, ObjectDB, MongoDB, serveis externs ni persistència principal en fitxers. Aquests elements no formen part de RA2.

## Com treballem cada *issue*

1. Llegim l'objectiu i els criteris d'acceptació de l'*issue*.
2. Acordem què ha de canviar i qui inicia la feina.
3. Fem canvis petits i comprensibles, amb *commits* que expliquin la decisió.
4. Provem el comportament esperat i en guardem una evidència.
5. Actualitzem aquest README amb el resultat, la prova i l'enllaç al *commit* o a la *pull request*.
6. Tanquem l'*issue* només quan l'equip pot explicar individualment la solució aplicada.

## Progrés del backlog

Marqueu una tasca quan la prova i el rastre al repositori estiguin recollits. Els enllaços apunten a l'enunciat, no a una solució.

### M1 · Base JDBC operativa

- [X] [RA2-ISSUE-01 · Preparar el projecte JDBC](issues/RA2-ISSUE-01-preparar-projecte-jdbc.md)
- [X] [RA2-ISSUE-02 · Connector, URL i connexió](issues/RA2-ISSUE-02-revisar-connector-url-connexio.md)
- [X] [RA2-ISSUE-03 · Estructura relacional](issues/RA2-ISSUE-03-crear-estructura-relacional.md)

### M2 · Operacions relacionals principals

- [X] [RA2-ISSUE-04 · Inserció de dades](issues/RA2-ISSUE-04-inserir-producte-preparedstatement.md)
- [X] [RA2-ISSUE-05 · Actualització d'estoc](issues/RA2-ISSUE-05-actualitzar-estoc.md)
- [X] [RA2-ISSUE-06 · Eliminació controlada](issues/RA2-ISSUE-06-eliminar-producte-controlat.md)
- [X] [RA2-ISSUE-07 · Consultes i resultats](issues/RA2-ISSUE-07-consultar-inventari-resultset.md)

### M3 · Robustesa JDBC

- [X] [RA2-ISSUE-08 · Tancament de recursos](issues/RA2-ISSUE-08-tancar-recursos.md)
- [X] [RA2-ISSUE-09 · Transaccions](issues/RA2-ISSUE-09-transaccio-commit-rollback.md)
- [X] [RA2-ISSUE-10 · Procediment amb paràmetres](issues/RA2-ISSUE-10-procediment-parametres.md)
- [X] [RA2-ISSUE-11 · Errors de connexió i operacions](issues/RA2-ISSUE-11-errors-connexio-recursos.md)

### M4 · Documentació i tancament

- [X] [RA2-ISSUE-12 · Documentar l'execució i la configuració](issues/RA2-ISSUE-12-documentar-execucio-configuracio.md)
- [ ] [RA2-ISSUE-13 · Preparar el lliurament de la pràctica](issues/RA2-ISSUE-13-lliurament-practica-integradora.md)

## Registre de treball

Dupliqueu aquest bloc per a cada *issue* que completeu. Escriviu amb les vostres paraules i enllaceu només proves i *commits* del vostre repositori.

### RA2-ISSUE-XX · [títol de l'*issue*]

- Estat: **pendent | en curs | comprovat**
- Persona que l'ha iniciat: **[nom]**
- Problema inicial: **[què no funcionava o què faltava]**
- Decisió aplicada: **[què heu decidit fer i per què]**
- Canvis fets: **[fitxers o parts del projecte modificades]**
- Prova realitzada: **[cas que heu provat i resultat observat]**
- Evidència: **[enllaç a captura, registre, vídeo breu o apartat del repositori]**
- *Commit* o *pull request*: **[enllaç o identificador]**
- Explicació individual: **[què pot explicar cada integrant sobre aquesta tasca]**
- Ús d'IA, si n'hi ha hagut: **[consulta feta, ajuda rebuda i comprovació pròpia]**

### RA2-ISSUE-02 · Connector, URL i connexió

- Estat: **comprovat**
- Persona que l'ha iniciat: **Thiago**
- Problema inicial: **el mètode `connect()` no obria cap connexió. Llançava l'error «RA2-ISSUE-02 pendent» i la demo s'aturava abans d'arribar a la base de dades.**
- Decisió aplicada: **obrir la connexió amb `DriverManager.getConnection(url, user, password)` i guardar-la al camp `conn`, perquè la puguin fer servir la resta de mètodes. Mantenim la lectura de les propietats de sistema (`computercenter.db.url`, `computercenter.db.user` i `computercenter.db.password`) per poder canviar la configuració sense modificar el codi. Si no s'indiquen, es fa servir H2 local.**
- Canvis fets: **`src/dao/ProductDaoImplJDBC.java`, mètode `connect()`: hem tret el TODO i el `throw pending(...)` i hem afegit la crida a `DriverManager`. No ha calgut tocar el `pom.xml` perquè ja incloïa H2.**
- Prova realitzada: **en executar `Ra2JdbcDemo` ja no surt «RA2-ISSUE-02 pendent». Ara s'atura a «RA2-ISSUE-03 pendent», que és el pas següent, i es crea el fitxer `data/computercenter_v1_starter.mv.db`.**
- Evidència: **[enllaç a la captura]**
- *Commit* o *pull request*: **[6ab72bd](https://github.com/ThiagoBemen3/ComputerCenterShopv1_javafx/commit/6ab72bd61835367dd467fff59b32ce0fe93a941d)**
- Explicació individual: **[Thiago: ...]**
- Ús d'IA, si n'hi ha hagut: **No hem utilitzat en aquesta issue.**

### RA2-ISSUE-03 · Estructura relacional

- Estat: **comprovat**
- Persona que l'ha iniciat: **Alex**
- Problema inicial: **el mètode `initSchema()` no creava cap taula. Llançava l'error «RA2-ISSUE-03 pendent» i la base de dades quedava buida.**
- Decisió aplicada: **crear l'estructura des del DAO amb `Statement` i `try-with-resources`. Fem servir `IF NOT EXISTS` perquè es pugui executar més d'una vegada sense error, i només inserim les dades inicials si la taula `products` és buida, per no duplicar productes.**
- Canvis fets: **`src/dao/ProductDaoImplJDBC.java`, mètode `initSchema()`: taules `products` i `inventory_history` (amb clau forana a `products`), àlies `STOCK_ALERT_LIMIT` i tres productes inicials.**
- Prova realitzada: **hem executat `Ra2JdbcDemo` tres vegades. Ja no surt «RA2-ISSUE-03 pendent»: ara s'atura a «RA2-ISSUE-07 pendent». Les dues taules existeixen i continua havent-hi tres productes.**
- Evidència: **[captura](evidencies/captura%20evidencia%20Issue03.png)**
- *Commit* o *pull request*: **[92304de](https://github.com/ThiagoBemen3/ComputerCenterShopv1_javafx/commit/92304de57e831ead2ae4dcb1a52a7bf6cd94efc1) i [47daf07](https://github.com/ThiagoBemen3/ComputerCenterShopv1_javafx/commit/47daf078aa78224fbcd749c3fbde0a5dc0449d41)**
- Explicació individual: **[Alex: ...] [Thiago: ...]**
- Ús d'IA, si n'hi ha hagut: **No hem utilitzat a aquesta issue.**

### RA2-ISSUE-04 · Inserció de dades

- Estat: **comprovat**
- Persona que l'ha iniciat: **Thiago**
- Problema inicial: **el mètode `insertProduct()` no inseria cap producte. Llançava l'error «RA2-ISSUE-04 pendent» i no es podia afegir cap producte nou a la base de dades.**
- Decisió aplicada: **fer la inserció amb `PreparedStatement` i la sentència `INSERT INTO products(name, wholesaler_price, available, stock) VALUES (?, ?, ?, ?)`. Assignem cada valor amb `setString`, `setDouble`, `setBoolean` i `setInt`, així no concatenem cap valor de l'usuari dins l'SQL. Fem servir `try-with-resources` perquè el `PreparedStatement` es tanqui sol, i retornem el resultat d'`executeUpdate()`, que són les files afectades.**
- Canvis fets: **`src/dao/ProductDaoImplJDBC.java`, mètode `insertProduct()`: hem tret el TODO i el `throw pending(...)`, hem afegit la inserció parametritzada i l'import de `java.sql.PreparedStatement`.**
- Prova realitzada: **des de la finestra de l'aplicació hem afegit «GTA VI» (preu 67.00, estoc 6). Després, amb l'aplicació tancada, hem fet `SELECT * FROM products` a la consola d'H2 i surten els tres productes inicials i «GTA VI» (4 files). `Ra2JdbcDemo` continua aturant-se a «RA2-ISSUE-07 pendent», perquè comença llistant l'inventari.**
- Evidència: **[captura](evidencies/issue04.png)**
- *Commit* o *pull request*: **[2d94ca4](https://github.com/ThiagoBemen3/ComputerCenterShopv1_javafx/commit/2d94ca49f92eceb7de36e5cf8d64b46ea1599d65)**
- Explicació individual: **[Alex: ...] [Thiago: ...]**
- Ús d'IA, si n'hi ha hagut: **No hem utilitzat**

### RA2-ISSUE-05 · Actualització d'estoc

- Estat: **comprovat**
- Persona que l'ha iniciat: **Alex**
- Problema inicial: **el mètode `updateStock()` no modificava res. Llançava l'error «RA2-ISSUE-05 pendent» i no es podia canviar l'estoc de cap producte.**
- Decisió aplicada: **fer l'actualització amb `PreparedStatement` i la sentència `UPDATE products SET stock = ?, available = ? WHERE name = ?`. La disponibilitat es calcula amb `newStock > 0`, perquè un producte sense estoc quedi com a no disponible. Fem servir `try-with-resources` i retornem el resultat d'`executeUpdate()`, que són les files afectades.**
- Canvis fets: **`src/dao/ProductDaoImplJDBC.java`, mètode `updateStock()`: hem tret el TODO i el `throw pending(...)` i hem afegit l'actualització parametritzada.**
- Prova realitzada: **abans del canvi, a la consola d'H2, «RAM 32GB» tenia estoc 3 i estava disponible. Des de l'aplicació li hem posat estoc 0 amb el botó «Estoc». Després, amb l'aplicació tancada, la mateixa consulta (`SELECT name, stock, available FROM products`) mostra estoc 0 i `available` a `FALSE`, és a dir, no disponible.**
- Evidència: **[abans](evidencies/Captura_evidencia_issue05_1.png) · [cambiant l'estoc](evidencies/Captura_evidencia_issue05_2.png) · [després](evidencies/Captura_evidencia_issue05_3.png)**
- *Commit* o *pull request*: **[52eecf5](https://github.com/ThiagoBemen3/ComputerCenterShopv1_javafx/commit/52eecf58e3d5b53aa555a080b000fe6f7cf6e7aa)**
- Explicació individual: **[Alex: ...] [Thiago: ...]**
- Ús d'IA, si n'hi ha hagut: **No hem fet us d'IA en aquesta issue**

### RA2-ISSUE-06 · Eliminació controlada

- Estat: **comprovat**
- Persona que l'ha iniciat: **Thiago**
- Problema inicial: **el mètode `deleteProduct()` no eliminava cap producte. Llançava l'error «RA2-ISSUE-06 pendent» i no es podia esborrar cap producte de la base de dades.**
- Decisió aplicada: **fer l'eliminació amb `PreparedStatement` i la sentència `DELETE FROM products WHERE name = ?`, assignant el nom amb `setString` per no concatenar-lo a l'SQL. Retornem el resultat d'`executeUpdate()`: 1 si el producte existia i 0 si no existia, sense llançar error. Si el producte té historial a `inventory_history`, la clau forana no deixa esborrar-lo (error 23503); en aquest cas capturem l'error i llancem un missatge que explica per què no es pot eliminar, i el producte no s'esborra.**
- Canvis fets: **`src/dao/ProductDaoImplJDBC.java`, mètode `deleteProduct()`: hem tret el TODO i el `throw pending(...)` i hem afegit l'eliminació parametritzada amb el control de l'error de clau forana.**
- Prova realitzada: **des de la finestra de l'aplicació hem escrit «SSD 1TB» al camp del nom i l'hem eliminat; l'aplicació mostra «Files eliminades: 1». Després, amb l'aplicació tancada, hem fet `SELECT * FROM products` a la consola d'H2 i «SSD 1TB» ja no hi és: queden «RAM 32GB», «Teclat mecanic» i «GTA VI» (3 files).**
- Evidència: **[captura de l'aplicació](evidencies/issue06_app.png)** · **[captura de la consulta](evidencies/issue06.png)**
- *Commit* o *pull request*: **[260b10d](https://github.com/ThiagoBemen3/ComputerCenterShopv1_javafx/commit/260b10d3de462c430706158e3dfd9beaa9cd924a)**
- Explicació individual: **[Alex: ...] [Thiago: ...]**
- Ús d'IA, si n'hi ha hagut: **Hem utilitzat ia per la aplicacio de preparedStatement**

### RA2-ISSUE-07 · Consultes i resultats

- Estat: **comprovat**
- Persona que l'ha iniciat: **Alex**
- Problema inicial: **`getInventory()`, `findProductByName()` i `mapProduct()` estaven pendents. `Ra2JdbcDemo` s'aturava quan intentava mostrar l'inventari inicial.**
- Decisió aplicada: **ordenar l'inventari per nom amb `ORDER BY name` i fer servir `PreparedStatement` per passar el nom com a paràmetre a la cerca. Les dues consultes fan servir `mapProduct()` per convertir les files en objectes `Product`. Si el nom no existeix, la cerca retorna `null`.**
- Canvis fets: **a `src/dao/ProductDaoImplJDBC.java`, `getInventory()` recorre el `ResultSet` i afegeix cada producte a la llista. `findProductByName()` consulta un producte pel seu nom. `mapProduct()` recupera l'identificador, el nom, el preu majorista, la disponibilitat i l'estoc.**
- Prova realitzada: **amb H2 en memòria, l'inventari inicial mostra `RAM 32GB`, `SSD 1TB` i `Teclat mecanic` en aquest ordre. En una prova separada, la cerca de `RAM 32GB` ha retornat l'ID 2, l'estoc 3, el preu majorista de 90,50 € i la disponibilitat activa. La cerca de `Inexistent` ha retornat `null`. Amb el codi de la issue 06 incorporat, `Ra2JdbcDemo` mostra l'inventari inicial, supera el pas d'eliminació i s'atura a «RA2-ISSUE-09 pendent».**
- Evidència: **[captura de l'aplicació](evidencies/captura_evidencia_issue07.png)**
- *Commit* o *pull request*: **[9c9322c](https://github.com/ThiagoBemen3/ComputerCenterShopv1_javafx/commit/9c9322c243d7d9c8738c8141bb33346e53d6264b)**
- Explicació individual: **[Alex]**
- Ús d'IA, si n'hi ha hagut: **No hem utilitzat**

### RA2-ISSUE-08 · Tancament de recursos

- Estat: **comprovat**
- Persona que l'ha iniciat: **Alex**
- Problema inicial: **`disconnect()` tancava la connexió, però `conn` conservava la referència a la connexió tancada.**
- Decisió aplicada: **assignar `null` a `conn` un cop `close()` acaba correctament. Així es pot cridar `disconnect()` més d'un cop sense tornar a tancar la connexió.**
- Canvis fets: **hem actualitzat `disconnect()` a `src/dao/ProductDaoImplJDBC.java`. Les consultes de la issue 07 ja fan servir `try-with-resources` per tancar el `PreparedStatement` i el `ResultSet`.**
- Prova realitzada: **amb H2 en memòria, hem cridat `disconnect()` dues vegades seguides sense error. Una consulta amb la connexió tancada ha donat el missatge «Connexio no disponible. Revisa RA2-ISSUE-02.». Després de reconnectar i inicialitzar l'esquema, la consulta ha tornat a mostrar els tres productes inicials.**
- Evidència: **[Captura evidencia](evidencies/captura_evidencia_issue08.png)**
- *Commit* o *pull request*: **[7bd6c44](https://github.com/ThiagoBemen3/ComputerCenterShopv1_javafx/commit/7bd6c44a21e47db400ad7394fde9df9ee9ac65f5)**
- Explicació individual: **[Alex: ...]**
- Ús d'IA, si n'hi ha hagut: **Ajuda per a entendre bè el que es demana de forma correcte**

### RA2-ISSUE-09 · Transaccions

- Estat: **comprovat**
- Persona que l'ha iniciat: **Thiago**
- Problema inicial: **el mètode `registerStockChange()` no feia res. Llançava l'error «RA2-ISSUE-09 pendent» i no es podia registrar cap entrada o sortida d'estoc.**
- Decisió aplicada: **fer l'operació dins d'una transacció. Guardem l'estat d'`autoCommit` i el desactivem; busquem el producte amb `findProductByName()`; calculem l'estoc nou i, si quedaria negatiu, llancem un error; fem l'`UPDATE` de l'estoc i de la disponibilitat i inserim una fila `ENTRADA` o `SORTIDA` a `inventory_history`. Si tot va bé fem `commit`; si falla qualsevol pas fem `rollback`, i al `finally` sempre restaurem l'`autoCommit` anterior. Així el canvi d'estoc i el registre d'historial es guarden junts o no es guarda cap dels dos.**
- Canvis fets: **`src/dao/ProductDaoImplJDBC.java`, mètode `registerStockChange()`: hem tret el TODO i el `throw pending(...)` i hem afegit la transacció amb `commit`, `rollback` i la restauració d'`autoCommit`.**
- Prova realitzada: **des de l'aplicació hem seleccionat «RAM 32GB» (estoc 3) i hem fet una transacció de 2 unitats: surt «Transaccio d'estoc confirmada.» i l'estoc passa a 5. Després hem provat -100 unitats: surt l'error «L'estoc de 'RAM 32GB' no pot quedar negatiu (estoc actual: 5).» i l'estoc continua a 5. Amb l'aplicació tancada, a la consola d'H2 la taula `inventory_history` només té el registre «ENTRADA 2» de la primera prova; de la prova amb error no s'ha guardat res.**
- Evidència: **[cas correcte](evidencies/issue09_correcte.png)** · **[cas amb error](evidencies/issue09_error.png)** · **[historial](evidencies/issue09_historial.png)**
- *Commit* o *pull request*: **[3616389](https://github.com/ThiagoBemen3/ComputerCenterShopv1_javafx/commit/3616389bdada46d968f6ea772924a8eee78381d7)**
- Explicació individual: **[Alex: ...] [Thiago: ...]**
- Ús d'IA, si n'hi ha hagut: **Ajuda amb la implementació del mètode**

### RA2-ISSUE-10 · Procediment amb paràmetres

- Estat: **comprovat**
- Persona que l'ha iniciat: **Thiago**
- Problema inicial: **el mètode `evaluateStockAlertWithProcedure()` no feia cap crida. Llançava l'error «RA2-ISSUE-10 pendent», el botó «Alerta procediment» de l'aplicació no funcionava i `Ra2JdbcDemo` s'aturava abans d'acabar.**
- Decisió aplicada: **cridar l'àlies `STOCK_ALERT_LIMIT`, que ja es crea a `initSchema()`, amb un `CallableStatement` i la sintaxi `{ ? = call STOCK_ALERT_LIMIT(?) }`. El primer `?` és el resultat i el registrem amb `registerOutParameter(1, Types.INTEGER)`; el segon és l'estoc, que assignem amb `setInt(2, stock)`. Després d'`execute()` llegim el resultat amb `getInt(1)` i retornem `true` si val 1. La regla (alerta si l'estoc és menor que 5) és a la funció `stockAlertLimit`, que H2 executa a través de l'àlies; el mètode només fa la crida JDBC i interpreta el resultat. Fem servir `try-with-resources` perquè el `CallableStatement` es tanqui sol.**
- Canvis fets: **`src/dao/ProductDaoImplJDBC.java`, mètode `evaluateStockAlertWithProcedure()`: hem tret el TODO i el `throw pending(...)` i hem afegit la crida amb `CallableStatement`. Com que ja no quedava cap mètode pendent, hem eliminat el mètode `pending()` i l'import de `SQLFeatureNotSupportedException`.**
- Prova realitzada: **des de l'aplicació hem posat «RAM 32GB» amb estoc 5 i hem premut «Alerta procediment»: surt «Estoc suficient per a RAM 32GB». Després li hem posat estoc 4 i surt «Alerta d'estoc per a RAM 32GB». En una prova separada hem provat els valors 0, 3, 4, 5 i 8: 0, 3 i 4 donen alerta (`true`) i 5 i 8 no (`false`). `Ra2JdbcDemo` ja arriba al final i mostra «Alerta d'estoc per a Dock USB-C: true».**
- Evidència: **[estoc suficient](evidencies/issue10_suficient.png)** · **[alerta](evidencies/issue10_alerta.png)**
- *Commit* o *pull request*: **[889c616](https://github.com/ThiagoBemen3/ComputerCenterShopv1_javafx/commit/889c616008d68c3faceebb6a58d539b662c082e5)**
- Explicació individual: **[Alex: ...] [Thiago: ...]**
- Ús d'IA, si n'hi ha hagut: **No hem utilitzat**

### RA2-ISSUE-11 · Errors de connexió i operacions

- Estat: **comprovat**
- Persona que l'ha iniciat: **Thiago**
- Problema inicial: **tots els errors arribaven a la finestra amb el mateix format («Error: » i el missatge), i l'usuari no podia saber si havia fallat la connexió, l'SQL, les dades o l'operació. A més, si la connexió s'obria però `initSchema()` fallava, el servei no la tancava i la base de dades quedava bloquejada.**
- Decisió aplicada: **crear la classe `ErrorMessages`, que posa davant del missatge el tipus d'error: «Error de connexio» (SQLState que comença per 08 o 28, o base de dades en ús o inexistent), «Error SQL» (la resta d'errors amb SQLState), «Error de dades» (números mal escrits o camps buits) i «Error en l'operacio» (errors de les nostres comprovacions, com l'estoc negatiu). No amaguem la causa: sempre es mostra el missatge original i el SQLState. Al constructor de `ProductJdbcService`, si `initSchema()` falla després d'obrir la connexió, cridem `disconnect()` abans de tornar a llançar l'error. L'error de connexió no disponible ara porta l'SQLState 08003.**
- Canvis fets: **`src/view/ErrorMessages.java` (classe nova); `src/view/ShopController.java`, mètode `showError()`, i `src/view/LoginController.java`, mètode `handleConnect()`, que ara fan servir `ErrorMessages`; `src/service/ProductJdbcService.java`, constructor; `src/dao/ProductDaoImplJDBC.java`, mètode `requireConnection()`.**
- Prova realitzada: **amb la propietat `-Dcomputercenter.db.url=jdbc:h2x:./data/no_existeix`, en prémer «Connectar» surt «Error de connexio: No suitable driver found ... [SQLState 08001]» i l'aplicació no es tanca. A la finestra principal, inserir «RAM 32GB», que ja existeix, dona «Error SQL: Unique index or primary key violation ... [SQLState 23505]»; escriure «abc» a l'estoc dona «Error de dades: cal escriure un numero valid»; i una transacció de -100 unitats dona «Error en l'operacio: L'estoc de 'RAM 32GB' no pot quedar negatiu (estoc actual: 4).». També hem comprovat que, si `initSchema()` falla, el servei tanca la connexió que havia obert.**
- Evidència: **[connexió](evidencies/issue11_connexio.png)** · **[SQL](evidencies/issue11_sql.png)** · **[dades](evidencies/issue11_dades.png)** · **[operació](evidencies/issue11_operacio.png)**
- *Commit* o *pull request*: **[3b7a6a1](https://github.com/ThiagoBemen3/ComputerCenterShopv1_javafx/commit/3b7a6a1bebe0ec2cd0b24790b0c0b7e6f9681a04)**
- Explicació individual: **[Alex: ...] [Thiago: ...]**
- Ús d'IA, si n'hi ha hagut: **Ajuda amb la implementació de la classe**

### RA2-ISSUE-12 · Documentar l'execució i la configuració

- Estat: **documentació afegida i demo JDBC comprovada. Captura pendent.**
- Persona que l'ha iniciat: **Alex**
- Problema inicial: **el README indicava com executar la demo a Eclipse. Faltaven els passos per obrir la botiga i per configurar una altra base de dades.**
- Decisió aplicada: **documentar la configuració per defecte amb H2 local i una alternativa en memòria per provar la demo amb una base nova.**
- Canvis fets: **hem afegit al README els requisits, els passos d'execució i les propietats de connexió.**
- Prova realitzada: **hem executat `Ra2JdbcDemo` en una carpeta temporal amb la configuració per defecte i s'ha creat `data/computercenter_v1_starter.mv.db`. També l'hem executat amb H2 en memòria. En les dues proves es mostren l'inventari inicial, l'alerta d'estoc del Dock USB-C i l'inventari final.**
- Evidència: **[Captura de l'execució](evidencies/captura_evidencia_issue12.png)**
- *Commit* o *pull request*: [5e190e3](https://github.com/ThiagoBemen3/ComputerCenterShopv1_javafx/commit/5e190e37a7859c284f24d2eb07af3eb110bde6ba)
- Explicació individual: **[Alex: ...]**
- Ús d'IA, si n'hi ha hagut: **No hem utilitzat**

## Proves que hem de poder repetir

| Cas que comprovem | Dades o condicions inicials | Resultat observat | Evidència |
| --- | --- | --- | --- |
| Arrencada del projecte | Executar `Ra2JdbcDemo` amb la configuració per defecte | La connexió s'obre, es creen les taules i es mostra l'inventari. La demo arriba al final: mostra el producte consultat, «Alerta d'estoc per a Dock USB-C: true» i l'inventari final | **[enllaç]** |
| Operació de modificació: inserció (RA2-ISSUE-04) | Afegir «GTA VI» (67.00, estoc 6) des de l'aplicació | El producte es desa i apareix en una consulta posterior amb `SELECT * FROM products` | **[captura](evidencies/issue04.png)** |
| Operació de modificació: actualització (RA2-ISSUE-05) | «RAM 32GB» amb estoc 3: posar-li estoc 0 amb el botó «Estoc» | Queda amb estoc 0 i `available` a `FALSE` (no disponible) | **[abans](evidencies/Captura_evidencia_issue05_1.png)** · **[després](evidencies/Captura_evidencia_issue05_3.png)** |
| Operació de modificació: eliminació (RA2-ISSUE-06) | Eliminar «SSD 1TB» des de l'aplicació | Surt «Files eliminades: 1» i «SSD 1TB» ja no apareix en la consulta posterior | **[aplicació](evidencies/issue06_app.png)** · **[consulta](evidencies/issue06.png)** |
| Consulta de dades: inventari (RA2-ISSUE-07) | Executar `Ra2JdbcDemo` amb una base H2 en memòria | Es mostren els tres productes inicials ordenats per nom | **[captura](evidencies/captura_evidencia_issue07proves.png)** |
| Consulta de dades: cerca per nom (RA2-ISSUE-07) | Inicialitzar l'esquema i cridar `findProductByName("RAM 32GB")` i `findProductByName("Inexistent")` | La primera cerca retorna el producte amb les seves dades i la segona retorna `null` | **[captura 1](evidencies/captura_evidencia_issue07proves2.png)** · **[captura 2](evidencies/captura_evidencia_issue07proves3.png)** |
| Tancament i reconnexió (RA2-ISSUE-08) | Connectar a H2, cridar `disconnect()` dues vegades, provar una consulta i tornar a connectar | El segon tancament acaba sense error. La consulta amb la connexió tancada falla de manera controlada. Després de reconnectar i inicialitzar l'esquema, la consulta torna a funcionar | **[captura amb l'error i el disconnect](evidencies/captura_evidencia_issue08.png)** |
| Cas d'error controlat (RA2-ISSUE-11) | Executar l'aplicació amb `-Dcomputercenter.db.url=jdbc:h2x:./data/no_existeix` i prémer «Connectar». Després, amb la URL correcta, provar un nom repetit, «abc» a l'estoc i una transacció de -100 unitats | Cada error indica el tipus (connexió, SQL, dades o operació), manté el missatge tècnic i el SQLState, i l'aplicació continua oberta | **[connexió](evidencies/issue11_connexio.png)** · **[SQL](evidencies/issue11_sql.png)** · **[dades](evidencies/issue11_dades.png)** · **[operació](evidencies/issue11_operacio.png)** |
| Operació agrupada o transacció (RA2-ISSUE-09) | Des de l'aplicació, «RAM 32GB» amb estoc 3: transacció de 2 unitats i després de -100 unitats | La primera es confirma (estoc 5 i registre «ENTRADA 2» a l'historial). La segona mostra l'error d'estoc negatiu, fa `rollback` i no canvia ni l'estoc ni l'historial | **[cas correcte](evidencies/issue09_correcte.png)** · **[cas amb error](evidencies/issue09_error.png)** · **[historial](evidencies/issue09_historial.png)** |
| Procediment amb paràmetres (RA2-ISSUE-10) | Des de l'aplicació, «RAM 32GB» amb estoc 5 i després amb estoc 4: prémer «Alerta procediment» | Amb estoc 5 surt «Estoc suficient per a RAM 32GB» i amb estoc 4 surt «Alerta d'estoc per a RAM 32GB» | **[estoc suficient](evidencies/issue10_suficient.png)** · **[alerta](evidencies/issue10_alerta.png)** |
| Configuració alternativa (RA2-ISSUE-12) | Executar `Ra2JdbcDemo` amb els arguments d'H2 en memòria indicats a la guia | Es mostren tres productes a l'inventari inicial i quatre a l'inventari final | **[Captura de l'execució](evidencies/captura_evidencia_issue12.png)** |

## Decisions i dubtes de l'equip

| Data | *Issue* | Decisió o dubte | Com s'ha resolt | Referència |
| --- | --- | --- | --- | --- |
| 2026-11-19 | RA2-ISSUE-02 | Cal carregar el driver d'H2 amb `Class.forName`? | No cal: el driver es registra sol i `DriverManager` el troba per la URL `jdbc:h2:` | [6ab72bd](https://github.com/ThiagoBemen3/ComputerCenterShopv1_javafx/commit/6ab72bd61835367dd467fff59b32ce0fe93a941d) |
| 2026-11-24 | RA2-ISSUE-03 | Com evitem duplicar productes si `initSchema()` s'executa més d'una vegada? | Comptem les files amb `SELECT COUNT(*)` i només inserim si la taula és buida | [92304de](https://github.com/ThiagoBemen3/ComputerCenterShopv1_javafx/commit/92304de57e831ead2ae4dcb1a52a7bf6cd94efc1) |
| 2026-11-26 | RA2-ISSUE-04 | Com evitem que un nom amb cometes o un valor de l'usuari trenqui la sentència o permeti injecció SQL? | Fem servir `PreparedStatement` amb `?` i assignem els valors amb `setString`, `setDouble`, `setBoolean` i `setInt` en lloc de concatenar-los | [2d94ca4](https://github.com/ThiagoBemen3/ComputerCenterShopv1_javafx/commit/2d94ca49f92eceb7de36e5cf8d64b46ea1599d65) |
| 2026-11-26 | RA2-ISSUE-05 | Com fem que un producte sense estoc quedi com a no disponible? | Actualitzem `available` a la mateixa sentència amb el valor `newStock > 0` | [52eecf5](https://github.com/ThiagoBemen3/ComputerCenterShopv1_javafx/commit/52eecf58e3d5b53aa555a080b000fe6f7cf6e7aa) |
| 2026-11-26 | RA2-ISSUE-06 | Què passa si eliminem un producte que té historial a `inventory_history`? | La clau forana no ho permet (error 23503). Capturem aquest error i llancem un missatge que explica per què no es pot eliminar; el producte no s'esborra | [260b10d](https://github.com/ThiagoBemen3/ComputerCenterShopv1_javafx/commit/260b10d3de462c430706158e3dfd9beaa9cd924a) |
| 2026-12-01 | RA2-ISSUE-07 | Què ha de passar si el nom cercat no existeix? | Retornem `null` quan `ResultSet.next()` indica que no hi ha cap fila | [9c9322c](https://github.com/ThiagoBemen3/ComputerCenterShopv1_javafx/commit/9c9322c243d7d9c8738c8141bb33346e53d6264b) |
| 2026-12-01 | RA2-ISSUE-08 | Què fem amb `conn` després de tancar la connexió? | Assignem `null` a `conn` un cop `close()` acaba correctament | [7bd6c44](https://github.com/ThiagoBemen3/ComputerCenterShopv1_javafx/commit/7bd6c44a21e47db400ad7394fde9df9ee9ac65f5) |
| 2026-12-03 | RA2-ISSUE-09 | Per què restaurem `autoCommit` al `finally` i no després del `commit`? | Perquè el `finally` s'executa tant si la transacció acaba bé com si hi ha `rollback`. Així la connexió sempre torna a l'estat d'abans i les altres operacions del DAO no queden dins d'una transacció oberta | [3616389](https://github.com/ThiagoBemen3/ComputerCenterShopv1_javafx/commit/3616389bdada46d968f6ea772924a8eee78381d7) |
| 2026-12-03 | RA2-ISSUE-10 | Com sabem si la funció `STOCK_ALERT_LIMIT` indica alerta? | Registrem el primer paràmetre com a sortida (`Types.INTEGER`), assignem l'estoc al segon i retornem `true` quan el resultat és 1 | [889c616](https://github.com/ThiagoBemen3/ComputerCenterShopv1_javafx/commit/889c616008d68c3faceebb6a58d539b662c082e5) |
| 2026-12-03 | RA2-ISSUE-11 | Com fem que l'error sigui comprensible sense amagar la causa tècnica? | Posem davant el tipus d'error (connexió, SQL, dades o operació) i mantenim el missatge original i el SQLState. Si `initSchema()` falla, tanquem la connexió abans de llançar l'error | [3b7a6a1](https://github.com/ThiagoBemen3/ComputerCenterShopv1_javafx/commit/3b7a6a1bebe0ec2cd0b24790b0c0b7e6f9681a04) |
| 2026-12-04 | RA2-ISSUE-12 | Com podem provar la demo sense modificar l'inventari local? | Fem servir una URL `jdbc:h2:mem:` als arguments de la JVM | [5e190e3](https://github.com/ThiagoBemen3/ComputerCenterShopv1_javafx/commit/5e190e37a7859c284f24d2eb07af3eb110bde6ba) |

## Ús responsable d'IA

El nivell previst és **IA-1**: podeu usar eines d'IA com a suport per entendre conceptes, formular hipòtesis o revisar una explicació. No substitueixen les proves del projecte ni l'explicació individual.

Si n'heu fet ús, anoteu a l'*issue* corresponent què heu preguntat, què heu contrastat amb el projecte i quina decisió final heu pres. No enganxeu una resposta d'IA com si fos una prova de funcionament.

## Abans de donar la pràctica per preparada

- [ ] Els *issues* P0 tenen un resultat comprovat o una incidència explicada.
- [ ] El repositori conté *commits* que permeten seguir el treball de l'equip.
- [ ] Les proves de funcionament tenen evidències enllaçades.
- [ ] Les decisions sobre connector, consultes, recursos, transaccions i procediments estan explicades amb paraules pròpies.
- [ ] Tots dos integrants poden defensar individualment les decisions tècniques del repositori.
- [ ] El README no inclou solucions copiades ni contingut fora de l'abast de RA2.

---

*Aquesta plantilla és un suport per documentar el treball. El que acredita el procés és el repositori de l'equip, amb els seus canvis, proves, decisions i explicacions.*
