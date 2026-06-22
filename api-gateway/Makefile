# ===========
# LOCAL (solo DB para desarrollo)
# ===========

# Levanta la base de datos MySQL
local-db:
	docker compose up -d

# Borra SOLO el contenedor (los datos siguen en ./mysql-data)
local-db-down:
	docker compose down

# Borra contenedor Y TODOS LOS DATOS (elimina carpeta ./mysql-data)
local-db-clean:
	docker compose down -v --remove-orphans
	@if exist .\volume-data\mysql_keycloak_data rmdir /s /q .\volume-data\mysql_keycloak_data