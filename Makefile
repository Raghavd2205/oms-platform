up:
	docker compose up -d

down:
	docker compose down

restart:
	docker compose down
	docker compose up -d

logs:
	docker compose logs -f

ps:
	docker compose ps

mysql:
	docker exec -it oms-mysql mysql -u root -p

redis:
	docker exec -it oms-redis redis-cli

clean:
	docker compose down -v