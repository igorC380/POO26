# Diagrama de Classes e Relacionamentos — Sistema Adopet

## Diagrama ER (Mermaid)

```mermaid
erDiagram
  usuarios {
    uuid id PK
    varchar username
    varchar password_hash
    varchar tipo_perfil
    timestamp created_at
    timestamp updated_at
  }

  perfis_adotantes {
    uuid id PK
    uuid usuario_id FK
    varchar nome_completo
    varchar email
    varchar telefone
    varchar cep
    text endereco
    timestamp created_at
    timestamp updated_at
  }

  animais {
    uuid id PK
    varchar nome
    varchar idade
    varchar especie
    varchar especie_customizada
    varchar sexo
    date data_resgate
    varchar canil
    text imagem_url
    text descricao
    boolean castrado
    varchar status
    timestamp created_at
    timestamp updated_at
  }

  solicitacoes_adocao {
    uuid id PK
    uuid pet_id FK
    uuid adotante_id FK
    varchar status
    date data_solicitacao
    text detalhes_agendamento
    timestamp created_at
    timestamp updated_at
  }

  candidaturas_voluntariado {
    uuid id PK
    uuid adotante_id FK
    text disponibilidade
    text habilidades
    boolean possui_transporte
    boolean ajuda_presencial
    boolean ajuda_lar_temporario
    boolean ajuda_redes_sociais
    boolean ajuda_transporte_animal
    varchar status
    timestamp created_at
    timestamp updated_at
  }

  transacoes_financeiras {
    uuid id PK
    uuid usuario_id FK
    varchar descricao
    numeric valor
    varchar tipo
    varchar categoria
    date data_transacao
    timestamp created_at
  }

  usuarios ||--|| perfis_adotantes : "possui perfil"
  usuarios ||--o{ transacoes_financeiras : "registra"
  perfis_adotantes ||--o{ solicitacoes_adocao : "envia"
  perfis_adotantes ||--o{ candidaturas_voluntariado : "submete"
  animais ||--o{ solicitacoes_adocao : "recebe"
```

---

## Explicação dos Relacionamentos

### 1. `usuarios` → `perfis_adotantes` — Cardinalidade 1:1

Um usuário do tipo adotante possui exatamente um perfil estendido, e esse perfil pertence a um único usuário. A separação existe porque voluntários e gestores não precisam dos dados pessoais (endereço, CEP, telefone) que o formulário de cadastro exige apenas dos adotantes. Manter tudo em `usuarios` deixaria essas colunas nulas para a maioria dos registros.

**Chave estrangeira:** `perfis_adotantes.usuario_id` → `usuarios.id`

---

### 2. `usuarios` → `transacoes_financeiras` — Cardinalidade 1:N

Um gestor pode registrar múltiplas transações financeiras ao longo do tempo, mas cada transação está vinculada a exatamente um responsável. Esse relacionamento serve como trilha de auditoria: o campo `usuario_id` na tabela financeira identifica qual gestor lançou cada movimentação.

**Chave estrangeira:** `transacoes_financeiras.usuario_id` → `usuarios.id`

---

### 3. `perfis_adotantes` → `solicitacoes_adocao` — Cardinalidade 1:N

Um adotante pode demonstrar interesse em adotar mais de um animal ao longo do tempo, gerando múltiplas solicitações. Cada solicitação, porém, pertence a um único adotante. Os dados pessoais do adotante (nome, telefone) não são duplicados dentro da solicitação — o banco os recupera via essa chave estrangeira.

**Chave estrangeira:** `solicitacoes_adocao.adotante_id` → `perfis_adotantes.id`

---

### 4. `animais` → `solicitacoes_adocao` — Cardinalidade 1:N

Um mesmo animal pode receber várias solicitações de adoção (por exemplo, se as anteriores foram recusadas). Cada solicitação, porém, refere-se a um único pet. Essa estrutura também permite ao painel administrativo aprovar uma solicitação e recusar as demais para o mesmo animal.

**Chave estrangeira:** `solicitacoes_adocao.pet_id` → `animais.id`

---

### 5. `perfis_adotantes` → `candidaturas_voluntariado` — Cardinalidade 1:N (1:1 na prática)

A cardinalidade formal é 1:N — um adotante poderia submeter nova candidatura caso a anterior fosse recusada. Na prática do negócio funciona como 1:1, pois há apenas uma candidatura ativa por vez. A regra no `App.tsx` determina que somente usuários logados como adotante podem acessar o formulário de voluntariado.

**Chave estrangeira:** `candidaturas_voluntariado.adotante_id` → `perfis_adotantes.id`

---

## Herança — Estratégia 2: tabela base + tabela especializada

O sistema tem três papéis (`adotante`, `voluntario`, `gestor`), todos compartilhando o conceito de login (username e senha). Porém, apenas o adotante carrega dados pessoais adicionais.

A estratégia escolhida foi manter `usuarios` enxuta (apenas credenciais e `tipo_perfil`) e criar `perfis_adotantes` como tabela especializada vinculada por 1:1. A alternativa — uma tabela única com todas as colunas — deixaria nome, email, telefone, CEP e endereço como `NULL` em todos os registros de voluntários e gestores, o que é um desperdício semântico e dificulta validações no banco.

### Estrutura da herança

```
usuarios (id, username, password_hash, tipo_perfil)
    └── perfis_adotantes (id, usuario_id FK, nome_completo, email, telefone, cep, endereco)
```

---

## Resumo das Chaves Estrangeiras

| Tabela                      | Campo FK      | Referencia            | Finalidade                                           |
| --------------------------- | ------------- | --------------------- | ---------------------------------------------------- |
| `perfis_adotantes`          | `usuario_id`  | `usuarios.id`         | Vincula os dados estendidos ao login do adotante     |
| `solicitacoes_adocao`       | `pet_id`      | `animais.id`          | Indica qual animal o usuário deseja adotar           |
| `solicitacoes_adocao`       | `adotante_id` | `perfis_adotantes.id` | Indica qual pessoa fez o pedido de adoção            |
| `candidaturas_voluntariado` | `adotante_id` | `perfis_adotantes.id` | Vincula a candidatura aos dados pessoais do adotante |
| `transacoes_financeiras`    | `usuario_id`  | `usuarios.id`         | Identifica o gestor responsável pela movimentação    |
