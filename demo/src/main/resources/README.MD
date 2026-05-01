ENDPOINTS PRINCIPAIS

1. TREINADORES
POST /api/treinadores - Criar treinador
GET /api/treinadores - Listar todos
GET /api/treinadores/{id} - Buscar por ID
PUT /api/treinadores/{id} - Atualizar
DELETE /api/treinadores/{id} - Deletar

2. POKÉMONS
POST /api/pokemons - Criar Pokémon
GET /api/pokemons - Listar todos
GET /api/pokemons/{id} - Buscar por ID
PUT /api/pokemons/{id} - Atualizar
DELETE /api/pokemons/{id} - Deletar

3. ITENS
POST /api/itens - Criar item
GET /api/itens - Listar todos
GET /api/itens/{id} - Buscar por ID
PUT /api/itens/{id} - Atualizar
DELETE /api/itens/{id} - Deletar

------------------------------------------------------------------------------------------------------

MÉTODOS COM RELACIONAMENTO ENTRE TABELAS:
Capturar Pokémon:
POST /api/treinadores/{treinadorId}/capturar/{pokemonId}
Retorna: {"status": true, "mensagem": "Pokémon X capturado pelo treinador Y"}

Liberar Pokémon:
POST /api/treinadores/{treinadorId}/liberar/{pokemonId}
Retorna: {"status": true, "mensagem": "Pokémon X liberado pelo treinador Y"}

Ver Pokémon Capturados:
GET /api/treinadores/{treinadorId}/pokemons

Adicionar Item
POST /api/treinadores/{treinadorId}/adicionar-item/{itemId}?quantidade=5

Remover Item
POST /api/treinadores/{treinadorId}/remover-item/{itemId}?quantidade=2

Ver Itens
GET /api/treinadores/{treinadorId}/itens - Lista simples
GET /api/treinadores/{treinadorId}/inventario - Com quantidades

------------------------------------------------------------------------------------------------------------

PARA AUTENTICAR:

Fazer um POST em "/api/auth/login" com usuário e senha (que estão no application.properties)
Esse POST retorna um token, que deve ser usado como um Header de Authorization no padrão "Bearer <TOKEN>" ao fazer outras requisições.