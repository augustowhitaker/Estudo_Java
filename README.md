# Estudos Java 10x

Repositório com os exercícios e anotações do curso **Java 10x**, organizado por nível (iniciante, intermediário e avançado) até projetos com Spring, banco de dados e Docker.

## Visão geral

O curso é composto por **169 aulas** em vídeo, guardadas no servidor em:

```bash
~/FiaServer/media/Cursos/Java10x/
```

Os vídeos seguem o padrão `NNNN - inputJava10x...mp4` e são numerados de `0003` a `0171`. Este README serve como índice do conteúdo e registra o que já foi praticado aqui.

## Estrutura deste repositório

```text
Aulas/
├── src/    # código-fonte dos exercícios
├── bin/    # arquivos .class gerados pela compilação
├── uml-exemplo.html
└── README.md
```

Exercícios disponíveis em `src/iniciante/condicionais`:

| Arquivo | Assunto |
| --- | --- |
| `If_Else.java` | Decisões com `if` / `else` |
| `Switch_cases.java` | Escolha entre várias opções |
| `Ternarios.java` | Decisão curta em uma linha |
| `ScannerUsuario.java` | Leitura de dados do teclado |
| `Array.java` | Cadastro de nomes em um vetor |
| `LacosDeRepeticao.java` | Repetições com laços |
| `teste.py` | Experimento auxiliar |

## Como executar os exemplos

Pela linha de comando, a partir da raiz desta pasta:

```bash
javac -d bin src/iniciante/condicionais/Array.java
java -cp bin iniciante.condicionais.Array
```

No VS Code: instale o **Extension Pack for Java**, abra o arquivo `.java` e clique em **Run Java**.

## Índice do curso

| Aulas | Módulo | Temas principais |
| --- | --- | --- |
| 0003–0009 | Iniciante — primeiros passos | Boas-vindas, escolha da IDE, variáveis, tipos primitivos e não primitivos, atalhos, Desafio 1 |
| 0010–0019 | Iniciante — lógica | Condicionais, `Scanner` e validação, `switch`, ternários, arrays, laços de repetição, objetos na memória, garbage collector, Desafio 2 |
| 0020–0057 | Intermediário | Classes e objetos, métodos, POO, herança, interfaces, polimorfismo, construtores, classes abstratas, sobrecarga, sobrescrita, referência x valor, `final`, encapsulamento, getters/setters, enums, `List`, generics, records, `Stack`, `Queue`, `LinkedList`, `HashSet`, `TreeSet`, Desafios 3 e 6 |
| 0058–0064 | Avançado | Compilação x execução, escopo estático, complexidade de algoritmos, Big-O, Streams |
| 0065–0099 | Cadastro de Ninjas | Spring, H2, migrations e SQL |
| 0100–0101 | Banco de dados | Introdução a SQL e DBeaver |
| 0102–0114 | MovieFlix | Spring Security, JWT, PostgreSQL e Flyway |
| 0115–0119 | Mentoria com os alunos | Aprenda com quem já fez |
| 0120–0124 | Mentoria de currículo | Clara Maria — Talent Acquisition |
| 0125–0127 | Mentoria de entrevista | Natalia Aguiar — Tech Recruiter |
| 0128–0134 | Mentoria de LinkedIn | Bárbara Priori |
| 0135–0138 | Mentoria internacional | Maria Perchenko — Tech Recruiter |
| 0139–0146 | LeetCode para entrevista | Big-O, Two Sum, reverse string, anagram, DFS, Fibonacci, grafos, reverse bits |
| 0147–0153 | Docker | Arquitetura, Dockerfile, build, run, pull e push |
| 0154–0171 | Arquitetura limpa | Beans, casos de uso, controller, Docker Compose, exceções, ResponseEntity, SOLID |

## Progresso

- [x] Fundamentos e exemplos de iniciante (`src/iniciante/condicionais`)
- [ ] Intermediário (POO, coleções, generics)
- [ ] Avançado (Big-O, Streams)
- [ ] Projetos (Cadastro de Ninjas, MovieFlix)
- [ ] Complementares (SQL, Docker, LeetCode e mentorias)

Marque os itens conforme avançar nas aulas e adicione os novos exercícios em `src/`.
