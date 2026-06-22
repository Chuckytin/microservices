# ===========
# LOCAL (solo DB para desarrollo)
# ===========

# Levanta la base de datos MongoDB
local-db:
	docker compose up -d product-service-db

# Borra SOLO el contenedor (los datos siguen en ./data)
local-db-down:
	docker compose down product-service-db

# Borra contenedor Y TODOS LOS DATOS (elimina carpeta ./data)
local-db-clean:
	docker compose down -v product-service-db --remove-orphans
	@if exist .\data rmdir /s /q .\data