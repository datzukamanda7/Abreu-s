# Backup e Restauração

Este documento descreve a estratégia de backup e restauração utilizada pelo componente de Banco de Dados II do projeto Abreu's.

## Estratégia

O projeto utiliza o PostgreSQL para armazenar as informações dos moradores e colaboradores.

Para garantir a segurança dos dados, é utilizado o recurso de backup do PostgreSQL, por meio da ferramenta `pg_dump`.

O backup permite gerar uma cópia do banco de dados `abreusys`, possibilitando sua recuperação em caso de perda de informações ou problemas no banco original.

Recomenda-se realizar backups após alterações importantes no banco de dados e manter os arquivos gerados em um local seguro.

## Como gerar um backup

Para gerar um backup do banco de dados, siga os passos:

1. Verifique se o PostgreSQL está em execução.
2. Abra o terminal do Windows.
3. Execute o comando abaixo:

```bash
pg_dump -h localhost -p 5432 -U postgres -F c -b -v -f "backup_abreus.backup" abreusys
```

O comando solicita a senha do usuário PostgreSQL e gera o arquivo `backup_abreus.backup` no diretório atual do terminal.

**Parâmetros utilizados:**

- `-h localhost`: endereço do servidor.
- `-p 5432`: porta do PostgreSQL.
- `-U postgres`: usuário do banco.
- `-F c`: formato personalizado de backup.
- `-b`: inclui objetos grandes, quando existentes.
- `-v`: apresenta detalhes da operação.
- `-f`: define o nome do arquivo de backup.
- `abreusys`: banco de dados que será copiado.

## Como restaurar

Para restaurar um backup, primeiro crie um banco de dados vazio no PostgreSQL:

```sql
CREATE DATABASE abreusys_restaurado;
```

Em seguida, execute no terminal:

```bash
pg_restore -h localhost -p 5432 -U postgres -d abreusys_restaurado -v "backup_abreus.backup"
```

O comando recupera as tabelas, estruturas e registros armazenados no arquivo de backup para o banco `abreusys_restaurado`.

A restauração em um banco separado permite preservar o banco original durante o procedimento.

## Teste de restauração

Para verificar se a restauração foi realizada corretamente:

1. Conecte-se ao banco `abreusys_restaurado` pelo DBeaver.
2. Verifique se as tabelas `pessoa`, `morador` e `colaborador` foram recuperadas.
3. Execute consultas para verificar os registros:

```sql
SELECT * FROM pessoa;

SELECT * FROM morador;

SELECT * FROM colaborador;
```

4. Compare os dados recuperados com os dados existentes no banco original.

A restauração será considerada bem-sucedida quando as estruturas das tabelas e os registros esperados estiverem presentes no banco restaurado.

**Observação:** o teste deve ser realizado efetivamente antes de afirmar que o procedimento foi validado.
