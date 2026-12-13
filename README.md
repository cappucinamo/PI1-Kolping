# PI1-Kolping

Projeto Integrador do curso de Análise e Desenvolvimento de Sistemas da Fatec.

## Sobre o projeto
Aplicação para a **Comunidade Kolping da Aldeia de Carapicuíba**, instituição social sem fins lucrativos que atua com formação, trabalho e promoção da cidadania na minha cidade.

O objetivo é dar à instituição uma presença digital organizada: apresentar quem ela é, divulgar cursos e programas, facilitar o contato com a comunidade e abrir canais de doação e voluntariado.

## Estado atual
Protótipo desktop em **Java** (JOptionPane), com 10 telas navegáveis:

1. Home (menu principal)
2. Institucional
3. Sobre a Kolping (história, missão e valores)
4. Cursos e Programas
5. Unidades e Contato
6. Blog Institucional
7. Trabalhe Conosco (formulário com validação)
8. Fale Conosco (formulário com validação)
9. Login e Cadastro
10. Doação

As validações de formulário incluem campos obrigatórios, formato de e-mail, tamanho mínimo de senha e extensão de arquivo do currículo.

## Como rodar
Requer o JDK instalado.

```bash
javac KolpingApp.java
java KolpingApp
```

## O que aprendi até aqui
- Estruturar um programa em métodos por tela, com navegação por menu
- Validar entradas do usuário e mostrar mensagens de erro claras
- Levantar requisitos a partir de uma instituição real da comunidade

## Próximos passos
- [ ] Preencher os conteúdos marcados como "a definir" com dados reais da instituição
- [ ] Evoluir o protótipo para uma aplicação web (HTML, CSS e JavaScript)
- [ ] Publicar a versão web com GitHub Pages
