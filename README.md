ORACLE NEXT EDUCATION | Alura                                                            2025-08-19

# **📚 LiterAlura: Catálogo de Livros**

Este projeto é uma aplicação de catálogo de livros interativa que funciona via terminal. Desenvolvido como parte do programa Oracle Next Education (ONE), o LiterAlura consome a API gratuita [Gutendex](https://gutendex.com/) para buscar informações sobre livros e autores, e persiste esses dados em um banco de dados PostgreSQL, permitindo consultas posteriores sem a necessidade de novas requisições à API.

## **🚀 Funcionalidades**

O projeto oferece um menu interativo com as seguintes opções:

1. **Buscar livro pelo título**: Realiza uma consulta à API Gutendex para encontrar um livro pelo título. Se encontrado, salva as informações do livro e do autor no banco de dados.  
2. **Listar livros registrados**: Exibe todos os livros que foram salvos no banco de dados local.  
3. **Listar autores registrados**: Mostra todos os autores salvos no banco de dados, junto com seus anos de nascimento e falecimento.  
4. **Listar autores vivos em um determinado ano**: Permite ao usuário inserir um ano e exibe uma lista de autores que estavam vivos naquele período.  
5. **Listar livros em um determinado idioma**: Apresenta os livros registrados no banco de dados com base no idioma escolhido (ex: pt, en, es, fr).

## **🏗️ Arquitetura do Projeto**

A aplicação foi estruturada seguindo princípios de separação de responsabilidades, organizando o código em uma arquitetura em camadas (Apresentação \-\> Serviço \-\> Repositório).

### **Pacotes Organizados**

* principal: Contém a classe Principal, responsável pela interação com o usuário e orquestração das chamadas.  
* model: Classes de domínio (Entidades JPA como Autor e Livro) e DTOs (Records como DadosLivro para mapear a resposta da API).  
* service: Camada de serviço com classes responsáveis pela lógica de negócio, como ConsumoApi (para requisições HTTP) e ConverteDados (para desserialização de JSON).  
* repository: Interfaces que estendem JpaRepository (AutorRepository, LivroRepository), responsáveis pela abstração do acesso aos dados no banco.

### **Classes Principais**

#### **LiteraluraApplication**

* Classe principal do Spring Boot que inicializa a aplicação e implementa CommandLineRunner para executar a interface de terminal.

#### **Principal**

* Orquestra todo o fluxo da aplicação, exibindo o menu, capturando a entrada do usuário e delegando as tarefas para as camadas de serviço e repositório.

#### **ConsumoApi e ConverteDados**

* Serviços que trabalham em conjunto para consumir a API Gutendex e transformar a resposta JSON em objetos Java utilizáveis.

#### **Entidades Autor e Livro**

* Classes mapeadas com JPA para representar as tabelas no banco de dados e gerenciar os relacionamentos entre elas.

#### **AutorRepository e LivroRepository**

* Interfaces do Spring Data JPA que fornecem métodos CRUD e consultas personalizadas para interagir com o banco de dados de forma eficiente.

## **🛠️ Tecnologias Utilizadas**

* **Temurin JDK 21**: Linguagem principal do projeto.  
* **Spring Boot**: Framework para criação de aplicações Java robustas.  
* **Spring Data JPA**: Para persistência de dados e abstração de consultas ao banco.  
* **Hibernate**: Implementação do JPA utilizada pelo Spring.  
* **PostgreSQL**: Sistema de gerenciamento de banco de dados relacional.  
* **Maven**: Ferramenta de gerenciamento de dependências e build do projeto.  
* **Jackson**: Biblioteca para processamento de JSON (incluída no Spring Web).  
* **Gutendex API**: API externa para busca de dados de livros.

## **📋 Pré-requisitos**

* Java 17 ou superior.  
* Maven 3.8 ou superior.  
* PostgreSQL instalado e em execução.

## **⚙️ Como Executar**

1. **Clone o repositório**  
   git clone https://github.com/jguilherme936/literalura.git  
   cd literalura

2. **Configure o Banco de Dados**  
   * Crie um banco de dados no PostgreSQL chamado literalura.  
   * Abra o arquivo src/main/resources/application.properties.  
   * Altere a linha spring.datasource.password=sua\_senha para a senha do seu usuário do PostgreSQL.  
3. **Execute a aplicação**  
   * Pelo terminal, na raiz do projeto, execute o comando Maven:

mvn spring-boot:run

## **💡 Exemplo de Uso**

Escolha o número de sua opção:  
1 \- Buscar livro pelo título  
2 \- Listar livros registrados  
3 \- Listar autores registrados  
4 \- Listar autores vivos em um determinado ano  
5 \- Listar livros em um determinado idioma  
0 \- Sair

1  
Digite o nome do livro que você deseja buscar:  
O Corvo

Livro salvo: \---------- LIVRO \----------  
Título: O corvo  
Autor: Poe, Edgar Allan  
Idioma: pt  
Número de Downloads: 1234.0  
\---------------------------

## **🎯 Principais Aprendizados**

Este projeto foi uma oportunidade para aplicar e aprofundar conhecimentos em conceitos essenciais do desenvolvimento backend com Java e Spring:

* Consumo de APIs REST de forma assíncrona.  
* Persistência de dados com Spring Data JPA e o padrão Repository.  
* Mapeamento Objeto-Relacional (ORM) e gerenciamento de entidades com @Entity.  
* Modelagem de relacionamentos entre entidades (@ManyToOne, @OneToMany).  
* Injeção de Dependências no Spring para desacoplamento de código.  
* Criação de queries personalizadas com JPQL (@Query) e Derived Queries.  
* Estruturação de uma aplicação em camadas.  
* Uso de Records para criação de DTOs imutáveis.

#### **👨‍💻 Quem sou**

João Guilherme Azevedo Barros, aluno de Engenharia da Computação no 4º Período pela Universidade CEUMA, entusiasta de Full-stack, dev e Cibersegurança.

##### **🙏 Agradecimentos**

Gostaria de expressar minha profunda gratidão à Alura e à Oracle pelo programa ONE (Oracle Next Education). Os cursos da trilha de Java e Spring Boot foram fundamentais para o meu desenvolvimento. Através deles, adquiri conhecimentos valiosos que me permitiram realizar este projeto com sucesso, aplicando conceitos de consumo de APIs, persistência de dados, e boas práticas de desenvolvimento backend. Agradeço por todo o suporte e aprendizado.