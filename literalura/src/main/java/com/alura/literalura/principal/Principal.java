/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.alura.literalura.principal;

import com.alura.literalura.model.*;
import com.alura.literalura.repository.AutorRepository;
import com.alura.literalura.repository.LivroRepository;
import com.alura.literalura.service.ConsumoApi;
import com.alura.literalura.service.ConverteDados;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/**
 *
 * @author jguilherme936
 */
public class Principal {
    private Scanner leitura = new Scanner(System.in);
    private ConsumoApi consumo = new ConsumoApi();
    private ConverteDados conversor = new ConverteDados();
    private final String ENDERECO = "https://gutendex.com/books/?search=";
    private AutorRepository autorRepository;
    private LivroRepository livroRepository;

    public Principal(AutorRepository autorRepository, LivroRepository livroRepository) {
        this.autorRepository = autorRepository;
        this.livroRepository = livroRepository;
    }

    public void exibeMenu() {
        var opcao = -1;
        while (opcao != 0) {
            var menu = """
                    \n
                    Escolha o número de sua opção:
                    1 - Buscar livro pelo título
                    2 - Listar livros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos em um determinado ano
                    5 - Listar livros em um determinado idioma
                    0 - Sair
                    """;

            System.out.println(menu);
            opcao = leitura.nextInt();
            leitura.nextLine();

            switch (opcao) {
                case 1:
                    buscarLivroWeb();
                    break;
                case 2:
                    listarLivrosRegistrados();
                    break;
                case 3:
                    listarAutoresRegistrados();
                    break;
                case 4:
                    listarAutoresVivosNumAno();
                    break;
                case 5:
                    listarLivrosPorIdioma();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida");
            }
        }
    }
    
    // Métodos para cada opção do menu (implementação abaixo)
    private void buscarLivroWeb() {
        System.out.println("Digite o nome do livro que você deseja buscar: ");
        var nomeLivro = leitura.nextLine();
        var json = consumo.obterDados(ENDERECO + nomeLivro.replace(" ", "%20"));
        DadosResultados dados = conversor.obterDados(json, DadosResultados.class);

        Optional<DadosLivro> livroBuscado = dados.resultados().stream()
                .findFirst();

        if (livroBuscado.isPresent()) {
            DadosLivro dadosLivro = livroBuscado.get();
            Livro livro = new Livro(dadosLivro);
            
            DadosAutor dadosAutor = dadosLivro.autor().get(0);
            Optional<Autor> autorExistente = autorRepository.findByNomeContainingIgnoreCase(dadosAutor.nome());
            
            Autor autor;
            if (autorExistente.isPresent()) {
                autor = autorExistente.get();
            } else {
                autor = new Autor(dadosAutor);
            }
            
            livro.setAutor(autor);
            autor.getLivros().add(livro);

            autorRepository.save(autor);

            System.out.println("Livro salvo: " + livro);
        } else {
            System.out.println("Livro não encontrado!");
        }
    }

    private void listarLivrosRegistrados() {
        List<Autor> autores = autorRepository.findAll();
        autores.forEach(autor -> autor.getLivros().forEach(System.out::println));
    }

    private void listarAutoresRegistrados() {
        List<Autor> autores = autorRepository.findAll();
        autores.forEach(System.out::println);
    }
    
    private void listarAutoresVivosNumAno() {
        System.out.println("Digite o ano para pesquisar os autores vivos: ");
        var ano = leitura.nextInt();
        leitura.nextLine();

        List<Autor> autoresVivos = autorRepository.buscarAutoresVivosNumAno(ano);
        if (autoresVivos.isEmpty()) {
            System.out.println("Nenhum autor vivo encontrado para o ano de " + ano);
        } else {
            autoresVivos.forEach(System.out::println);
        }
    }

    private void listarLivrosPorIdioma() {
        System.out.println("Digite o idioma para busca (ex: pt, en, es, fr): ");
        var idioma = leitura.nextLine();

        // 3. Use o livroRepository para a busca
        List<Livro> livrosPorIdioma = livroRepository.findByIdioma(idioma); 

        if (livrosPorIdioma.isEmpty()) {
            System.out.println("Nenhum livro encontrado para o idioma: " + idioma);
        } else {
            livrosPorIdioma.forEach(System.out::println);
        }
    }
}