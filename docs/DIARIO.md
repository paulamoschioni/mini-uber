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

## Decisão: Redis para as posições
A posição dos carros muda todo segundo e só a última importa, então não faz sentido guardar tudo no PostgreSQL. No Redis fica na memória, é mais
rápido, e a posição velha some sozinha depois de 10 segundos.
Usei o Memurai porque o Redis não roda direto no Windows e o Docker ia pesar no meu notebook.
As contas e corridas continuam no PostgreSQL, porque essas não posso perder.

## Decisão: senha entre o simulador e o servidor
Percebi que qualquer pessoa podia mandar uma posição falsa para o
servidor e mudar um motorista de lugar. Agora o simulador manda uma senha
junto e o servidor só aceita se for igual à dele. Se não for, dá erro 403.

## Problema: carros no meio do mar
O simulador rodou sem erro, mas os carros ficaram com posição entre 0 e 1, longe de BH. Eu usei só o `Math.random()` e esqueci do `min` e do `max'. Arrumei com `min + Math.random() * (max - min)`.


### Notas soltas
-O simulador faz o papel dos celulares, e celular não roda dentro do servidor.

| Arquivo | O que faz | Sem ele |
|---|---|---|
| `Simulador.java` | Finge ser 100 celulares: move os carros e envia as posições | Você precisaria de motoristas reais |
| `PosicaoController.java` | Recebe as posições e responde onde alguém está | O servidor não ouve o simulador |
| `PosicaoRepository.java` | Diz **o que** dá para fazer: salvar e buscar | O controller dependeria direto do Redis |
| `PosicaoRedis.java` | Diz **como** fazer, usando o Redis | As posições não são guardadas |
| `pom.xml` (mudou) | Lista as bibliotecas, agora com a do Redis | O Java não sabe falar com o Redis |

**Os três nomes que se repetem**

| Final do nome | Papel |
|---|---|---|
| `Controller` | Recebe o pedido e responde | 
| `Repository` | Guarda e busca |
| Sem final, como `Usuario` | É a coisa em si |



### Conceitos técnicos novos:
(JAVA):
- HttpClient: faz o papel do navegador
- POST(noBody()): usa POST, sem corpo, porque os dados já estão no endereço
- discarding(): ignora o conteúdo da resposta

(Simulador.java):
- newBuilder(): faz uma 'carta' para o servidor. Um pedido.
- b.uri(): escreve o endereço. Ex: 'localhost:8080/posicoes?id=42&lat=-19.92&lon=-43.94'.
- b.header(): aprova o pedido por meio da chave secreta.
- b.POST(): envia os dados.
- b.build: o pedido esta pronto
- cliente.send(): sai do simulador 



## 01/01/2027· Etapa 3: Decidir o motorista

## Funcionamento:
1- calcula a distancia entre dois pontos
2- compara os carros
3- transforma latitude e logitude em linha e coluna
4- guarda os carros de cada quadradinho numa tabela hash
5- busca nos 9 quadradihos e amplia se precisar
