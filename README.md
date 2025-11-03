# Basic GUI with Threads – Aplicação Java

Este projeto foi desenvolvido para a disciplina **SI400 – Programação Orientada a Objetos II**, com o objetivo de criar uma aplicação Java com interface gráfica (GUI) que demonstra o uso de **threads**, **leitura de arquivos** e **diálogos personalizados**.  
O sistema foi desenvolvido individualmente, apesar de originalmente ser uma atividade em grupo.

## Funcionalidades

- Leitura de arquivos `.txt` e exibição do conteúdo na aplicação  
- Fundo dinâmico com animações controladas por threads  
- Alteração de padrões de cor e velocidade da animação  
- Diálogo de ajuda com texto rolável e imagens  
- Janela “Sobre” com informações da aplicação  
- Barra de menus com opções de Arquivo, Configuração e Ajuda  
- Ícone e título personalizados  
- Atualização da barra de status conforme ações do usuário  

## Tecnologias e Conceitos Aplicados

- **Linguagem:** Java (JDK 8 ou superior)  
- **Bibliotecas e Componentes:** `JFrame`, `JPanel`, `JMenuBar`, `JFileChooser`, `JDialog`, `JScrollPane`  
- **Programação Concorrente:** Threads para animações contínuas no fundo da janela  
- **Manipulação de Arquivos:** Leitura e exibição de arquivos de texto dentro da interface  
- **Eventos e Ouvintes:** Implementação de `ActionListener` para interação com menus e botões  
- **Interface Gráfica:** Uso de componentes do Swing com personalização de ícones, cores e painéis  

## Estrutura da Interface

- **Menu Arquivo:** Abrir, Fechar e Sair  
- **Menu Configuração:** Escolha de padrões de fundo e ajuste de velocidade  
- **Menu Ajuda:** Janelas de Ajuda e Sobre  
- **Área principal:** Exibição do conteúdo do arquivo e animação de fundo  
- **Barra de status:** Exibe mensagens e atualizações de ação  

## Como Executar o Projeto

1. Certifique-se de ter o **Java 8 ou superior** instalado.  
2. No terminal, navegue até a pasta do projeto, por exemplo:
   ```bash
   cd C:\projeto\poo
   javac -d bin src/*.java
   java -cp bin ApplicationStart
