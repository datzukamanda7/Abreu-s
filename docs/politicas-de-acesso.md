# Políticas de Acesso — Abreu's

Este documento descreve a política de controle de acesso proposta para o banco de dados `abreusys`, utilizado pelo sistema Abreu's, desenvolvido para o gerenciamento de informações relacionadas à Regularização Fundiária Urbana (REURB).

O objetivo é organizar os privilégios de acesso ao banco de dados, garantindo que cada perfil de usuário tenha permissões adequadas às suas responsabilidades.

## Perfis (grupos)

| Grupo | LOGIN | Propósito |
|---|---|---|
| `grupo_atendimento` | NÃO | Realizar cadastros e consultas de moradores e colaboradores, além de atualizar informações. |
| `grupo_gerencia` | NÃO | Administrar os registros, incluindo consultas, cadastros, atualizações e exclusões. |
| `grupo_auditoria` | NÃO | Consultar informações armazenadas no banco de dados para fins de verificação e acompanhamento. |

Os grupos são criados com `NOLOGIN` e funcionam como agrupadores de privilégios. Dessa forma, os usuários individuais recebem as permissões por meio da associação aos grupos.

## Matriz de privilégios

| Objeto | `grupo_atendimento` | `grupo_gerencia` | `grupo_auditoria` |
|---|---|---|---|
| `pessoa` | SELECT, INSERT, UPDATE | SELECT, INSERT, UPDATE, DELETE | SELECT |
| `morador` | SELECT, INSERT, UPDATE | SELECT, INSERT, UPDATE, DELETE | SELECT |
| `colaborador` | SELECT, INSERT, UPDATE | SELECT, INSERT, UPDATE, DELETE | SELECT |
| Sequência de `pessoa` | USAGE, SELECT | USAGE, SELECT | — |

As permissões são distribuídas conforme a responsabilidade de cada grupo.

O grupo de atendimento pode cadastrar e atualizar informações, mas não pode excluir registros. O grupo de gerência possui permissões administrativas sobre as tabelas. Já o grupo de auditoria possui acesso somente para consulta.

## Usuários de exemplo

| Usuário | Grupo | Papel no sistema |
|---|---|---|
| `usuario_atendimento` | `grupo_atendimento` | Responsável pelos cadastros e consultas. |
| `usuario_gerencia` | `grupo_gerencia` | Responsável pelo gerenciamento dos registros. |
| `usuario_auditoria` | `grupo_auditoria` | Responsável pela consulta e verificação das informações. |

Os usuários apresentados são exemplos para demonstrar a organização dos acessos. As senhas devem ser definidas de forma segura e não devem ser armazenadas diretamente no repositório GitHub.

## Princípio do menor privilégio

A política de acesso segue o princípio do menor privilégio, segundo o qual cada usuário deve receber somente as permissões necessárias para executar suas atividades.

As principais medidas são:

- Os grupos são criados com `NOLOGIN`, separando usuários de agrupadores de permissões.
- O grupo de atendimento possui permissões de cadastro, consulta e atualização.
- O grupo de gerência possui permissões administrativas sobre os registros.
- O grupo de auditoria possui somente permissão de leitura.
- As permissões de exclusão ficam restritas ao grupo de gerência.
- A criação e alteração da estrutura do banco de dados permanecem sob responsabilidade do administrador do PostgreSQL.

## Considerações finais

A política de controle de acesso do Abreu's busca organizar a utilização do banco de dados, limitar permissões conforme as responsabilidades dos usuários e contribuir para a segurança e integridade das informações armazenadas.

A implementação efetiva dessas permissões deve ser realizada por meio de comandos SQL de criação de roles, concessão de privilégios (`GRANT`) e revogação de permissões (`REVOKE`) no PostgreSQL.
