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

dia 27/12: 
Hoje vou hospedar o site. E para isso alterações serão feitas. Tomei a decisão de Render para o Java e Neon para PostgreSQL, justamente pelo custo gratuito após diversas pesquisas de outras opções.
Ajustes: 
1- Como na hospedagem o bancoo fica em outro endereço, é preciso trocar a url, o username e acrescentar a porta (application.properties)
2-criei o Dockerfile, uma forma de "ensinar" o outro computador que acessar o site a rodar meu projeto.
3- apenas criar no neon o db
4- ligar o render ao github, que pega o codigo do github segue o dockerfile e liga o servidor

dia 28/12: 
O arquivo ci.yml faz uma serie de testes para verificar se o projeto roda os testes.

### Uma decisão:
O id vem da sessão(HttpSession: guarda infos do servidor) e não do formulário, pois a pessoa, com um formulário pode alterar o id.  



## 28/12/2026· Etapa 2: Login e banco de dados

## Decisão: a área do simulador
![Área do simulador](![quadrados de carros](image.png))

Escolhi um quadrado de cerca de 20 km por 20 km em volta do centro de BH.

**Por quê:** com 100 carros em 400 km², dá em média 1 carro a cada 4 km².
Se a área fosse muito maior, os carros ficariam longe demais dos passageiros.
Além disso, o quadrado se divide em 20 x 20 quadradinhos de 1 km, que vou
usar na etapa 3 para achar o motorista mais perto.

## Problema: carros no meio do mar

O simulador rodou sem erro, mas os carros ficaram com posição entre 0 e 1, longe de BH. Eu usei só o `Math.random()` e esqueci do `min` e do `max'. Arrumei com `min + Math.random() * (max - min)`.


### Notas soltas
-O simulador faz o papel dos celulares, e celular não roda dentro do servidor.


### Conceitos técnicos novos:
(JAVA):
- HttpClient: faz o papel do navegador
- uri: para onde enviar
- POST(noBody()): usa POST, sem corpo, porque os dados já estão no endereço
- discarding(): ignora o conteúdo da resposta
git 