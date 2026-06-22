# ===========
# LOCAL (solo DB para desarrollo)
# ===========

# Levanta la base de datos MySQL
local-db:
	docker compose up -d inventory-service-db

# Borra SOLO el contenedor (los datos siguen en ./mysql-data)
local-db-down:
	docker compose down inventory-service-db

# Borra contenedor Y TODOS LOS DATOS (elimina carpeta ./mysql-data)
local-db-clean:
	docker compose down -v inventory-service-db --remove-orphans
	@if exist .\mysql-data rmdir /s /q .\mysql-data