# DOCUMENTAÇÃO DE CASOS DE USO – SPOTIFY

## 1. Introdução

Este documento apresenta os principais casos de uso selecionados para o sistema Spotify, com o objetivo de identificar e descrever funcionalidades que serão utilizadas como base para a implementação dos testes automatizados.

A automação será desenvolvida utilizando Java, Selenium WebDriver e TestNG, permitindo verificar se as funcionalidades selecionadas apresentam o comportamento esperado.

## 2. Atores do Sistema

**Usuário:** pessoa que acessa o Spotify e utiliza suas funcionalidades, como realizar login, criar playlists, adicionar músicas, reproduzir, pausar e remover músicas.

## 3. Tabela de Casos de Uso

| ID | Nome do Caso de Uso | Descrição |
|---|---|---|
| UC01 | Realizar Login | Permitir que o usuário acesse sua conta no Spotify. |
| UC02 | Criar Playlist | Permitir que o usuário crie uma nova playlist. |
| UC03 | Adicionar Música | Permitir que o usuário adicione uma música a uma playlist existente. |
| UC04 | Reproduzir Música | Permitir que o usuário inicie a reprodução de uma música. |
| UC05 | Pausar Música | Permitir que o usuário pause uma música em reprodução. |
| UC06 | Remover Música | Permitir que o usuário remova uma música de uma playlist. |

## 4. Descrição dos Casos de Uso

### UC01 – Realizar Login

**Objetivo:** Permitir que o usuário acesse sua conta no Spotify.

**Ator principal:** Usuário.

**Pré-condições:**
- O usuário deve possuir uma conta cadastrada no Spotify.
- O sistema deve estar acessível.

**Fluxo principal:**
1. O usuário acessa o site do Spotify.
2. Seleciona a opção de login.
3. Informa seu e-mail ou nome de usuário.
4. Informa sua senha.
5. Confirma os dados de acesso.
6. O sistema realiza a autenticação.
7. O usuário é direcionado ao ambiente principal do Spotify.

**Resultado esperado:** O sistema autentica o usuário e permite o acesso à sua conta.

### UC02 – Criar Playlist

**Objetivo:** Permitir que o usuário crie uma nova playlist.

**Ator principal:** Usuário.

**Pré-condições:**
- O usuário deve estar autenticado no Spotify.
- O sistema deve estar acessível.

**Fluxo principal:**
1. O usuário acessa sua conta no Spotify.
2. Localiza a opção de criar playlist.
3. Seleciona a opção correspondente.
4. O sistema disponibiliza uma nova playlist.
5. O usuário informa ou altera o nome da playlist, quando necessário.
6. O usuário confirma a criação.
7. O sistema disponibiliza a playlist na biblioteca do usuário.

**Resultado esperado:** Uma nova playlist é criada e fica disponível na biblioteca do usuário.

### UC03 – Adicionar Música

**Objetivo:** Permitir que o usuário adicione uma música a uma playlist existente.

**Ator principal:** Usuário.

**Pré-condições:**
- O usuário deve estar autenticado no Spotify.
- Deve existir uma playlist disponível na biblioteca do usuário.
- A música desejada deve estar disponível no catálogo do Spotify.

**Fluxo principal:**
1. O usuário acessa o Spotify.
2. Pesquisa a música desejada.
3. Localiza a música nos resultados da pesquisa.
4. Abre as opções disponíveis para a música.
5. Seleciona a opção de adicionar à playlist.
6. Escolhe a playlist desejada.
7. Confirma a operação, quando necessário.
8. Acessa a playlist para verificar a inclusão da música.

**Resultado esperado:** A música é adicionada corretamente à playlist selecionada.

### UC04 – Reproduzir Música

**Objetivo:** Permitir que o usuário inicie a reprodução de uma música.

**Ator principal:** Usuário.

**Pré-condições:**
- O usuário deve conseguir acessar o Spotify.
- Deve existir uma música disponível para reprodução.

**Fluxo principal:**
1. O usuário acessa o Spotify.
2. Localiza uma música por meio da pesquisa ou de uma playlist.
3. Seleciona a música desejada.
4. Aciona o botão de reprodução.
5. O sistema inicia a reprodução da música.
6. O usuário verifica o estado do player.

**Resultado esperado:** A música selecionada começa a ser reproduzida pelo player do Spotify.

### UC05 – Pausar Música

**Objetivo:** Permitir que o usuário pause uma música que está sendo reproduzida.

**Ator principal:** Usuário.

**Pré-condições:**
- O usuário deve conseguir acessar o Spotify.
- Deve existir uma música em reprodução.

**Fluxo principal:**
1. O usuário acessa o Spotify.
2. Inicia a reprodução de uma música.
3. Localiza os controles do player.
4. Aciona o botão de pausa.
5. O sistema interrompe temporariamente a reprodução.
6. O player atualiza seu estado para indicar que a música está pausada.

**Resultado esperado:** A reprodução da música é pausada, permanecendo disponível para ser retomada posteriormente.

### UC06 – Remover Música

**Objetivo:** Permitir que o usuário remova uma música de uma playlist.

**Ator principal:** Usuário.

**Pré-condições:**
- O usuário deve estar autenticado no Spotify.
- Deve existir uma playlist criada.
- A playlist deve possuir pelo menos uma música.

**Fluxo principal:**
1. O usuário acessa o Spotify.
2. Abre sua biblioteca de playlists.
3. Seleciona a playlist desejada.
4. Localiza a música que deseja remover.
5. Abre as opções disponíveis para a música.
6. Seleciona a opção de remover da playlist.
7. Confirma a operação, caso solicitado.
8. Verifica se a música não aparece mais na playlist.

**Resultado esperado:** A música selecionada é removida da playlist, sem afetar as demais músicas.

## 5. Considerações Finais

Os seis casos de uso apresentados representam funcionalidades importantes do Spotify e servem como referência para o desenvolvimento dos testes automatizados.

A implementação dos testes com Java, Selenium WebDriver e TestNG permite verificar o comportamento das funcionalidades selecionadas, contribuindo para a validação do sistema e para a identificação de possíveis falhas durante sua utilização.