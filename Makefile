.PHONY: up down logs ps

up:
	@if [ ! -f .env ]; then \
		DB_USER="banking_user"; \
		DB_PASS="$$(openssl rand -hex 16)"; \
		JWT_KEY="$$(openssl rand -hex 32)"; \
		printf '%s\n' \
			"PORT=8080" \
			"DB_URL=jdbc:postgresql://db:5432/banking" \
			"DB_USERNAME=$${DB_USER}" \
			"DB_PASSWORD=$${DB_PASS}" \
			"JWT_SECRET=$${JWT_KEY}" \
			"FRONTEND_URL=http://localhost:3000" \
			> .env; \
		echo "Created .env"; \
	fi
	docker compose up -d

down:
	docker compose down

logs:
	docker compose logs -f