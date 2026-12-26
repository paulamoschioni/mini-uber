# Diário de desenvolvimento

## 23/12/2026· Etapa 1: Login e banco de dados

### Aprendizados
-Hoje o Claude me indicou usar o start.spring.io, um site que gera a pasta inicial do projeto já pronta. Assim eu não preciso criar na mão as pastas e os arquivos de configuração. Eu nunca tinha visto isso, mas descobri que é bem comum começar projetos em Spring Boot desse jeito.
No site, eu escolho a linguagem, a versão do Java e as dependências, que são as bibliotecas que o projeto vai usar. Por enquanto, a minha é só o Spring Web, que permite que o programa receba pedidos do navegador e responda.
O modelo traz só a estrutura. A parte do Mini Uber, como achar o motorista mais perto e calcular o preço, sou eu que vou programar.

| Arquivo | No restaurante | No projeto |
|---|---|---|
| MiniUberApplication | Abre as portas | Tem o main, liga o servidor |
| OiController | O garçom | Recebe o pedido e responde |
| Navegador | O cliente | Faz o pedido |

### Conceitos técnicos novos:
(JAVA):
- @Entity: essa classe representa uma tabela do banco
- @Id: esse atributo é a chave primaria
- @GeneratedValue(... IDENTITY): quem gera o numero automatico é o banco
- BCrypt: criptografia para evitar vazamento de senhas. Transforma senha em un código
-


### Notas soltas
Gerei a estrutura inicial do projeto no start.spring.io, com o Spring Boot dentro. O MiniUberApplication liga o servidor, que fica escutando na porta 8080. Quando o navegador pede /oi, o OiController recebe o pedido e responde "oi". Mais para frente, outros controllers vão receber pedidos de cadastro, login e corrida.

```
objeto ana ──► UsuarioRepository ──► linha na tabela usuario
```

| Arquivo | Trabalho |
|---|---|
| `Usuario` | Diz o que uma pessoa **tem** |
| `UsuarioRepository` | **Guarda e busca** no banco |
| `UsuarioController` (o próximo) | **Recebe o pedido** do navegador |



---
