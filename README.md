Sistema de Gestão Escolar - 
Status do Projeto

✅ Versão 1.0 - Pronta para Testes



Tecnologias Aplicadas

Linguagem: Java (JDK 17 ou superior).



Interface Gráfica: Swing (Java GUI).



Banco de Dados: MySQL (8.0 ou superior).



IDE: NetBeans IDE.



Bibliotecas Externas: rs2xml (DbUtils) para preenchimento dinâmico de tabelas.



Time de Desenvolvedores

Allan Kevyson Chagas Braz



Objetivo do Software

Este software foi desenvolvido como parte de um Projeto de Extensão, onde o intuito é facilitar a gestão escolar nas instituições

Funcionalidades do Sistema

1\. Módulo de Segurança e Login

Login Multiperfil: Acesso diferenciado para Administradores, Professores, Alunos e Diretores.



Redirecionamento Automático: O sistema identifica o perfil do usuário no banco de dados e abre a tela correspondente às suas permissões.



2\. Painel do Professor (Lançamento e Edição)

Filtro por Turma: Carregamento automático apenas dos alunos pertencentes à turma do professor logado.



Lançamento Inteligente (Upsert): Sistema que identifica se a nota já existe e realiza a atualização automática (ON DUPLICATE KEY UPDATE).



Edição via Tabela: Ao clicar em um registro na lista, os campos de texto são preenchidos automaticamente para facilitar correções.



3\. Portal do Aluno (Consulta Individual)

Privacidade de Dados: O aluno visualiza apenas o seu próprio boletim, utilizando o ID capturado no momento do login.



Histórico Trimestral: Exibição organizada das notas de Matemática, Ciências, Humanas e Português por período letivo.



4\. Painel do Diretor (Monitoramento Global)

Visão 360º: Consulta de notas de todos os alunos cadastrados na instituição, independente da turma.



Pesquisa em Tempo Real: Filtro dinâmico por nome utilizando o operador SQL LIKE, atualizando a tabela instantaneamente ao digitar.

