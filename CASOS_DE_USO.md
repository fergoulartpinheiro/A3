# DOCUMENTAÇÃO DE CASOS DE USO – SPOTIFY

## 1. Introdução

Este documento apresenta os principais casos de uso selecionados para o sistema Spotify, com o objetivo de identificar e descrever suas funcionalidades e os procedimentos necessários para executá-las.

Os casos de uso definidos serão utilizados como base para a implementação dos testes automatizados, utilizando Java, Selenium e TestNG.

## 2. Tabela de Casos de Uso

| ID | Nome do Caso de Uso | Função |
|----|---------------------|--------|
| UC01 | Realizar Login | Permitir que o usuário acesse sua conta no Spotify. |
| UC02 | Criar Playlist | Permitir que o usuário crie uma nova playlist. |
| UC03 | Adicionar Música | Permitir que o usuário adicione músicas a uma playlist existente. |
| UC04 | Reproduzir Música | Permitir que o usuário inicie a reprodução de uma música. |
| UC05 | Pausar Música | Permitir que o usuário pause uma música em reprodução. |
| UC06 | Remover Música | Permitir que o usuário remova músicas de uma playlist. |
## 3. Descrição dos Casos de Uso

### UC01 – Realizar Login

**Objetivo:** Permitir que o usuário acesse sua conta no Spotify.

**Pré-condição:** O usuário deve possuir uma conta cadastrada.

**Passo a passo:**

1. Acessar o site do Spotify.
2. Localizar e clicar na opção de login.
3. Informar o e-mail ou nome de usuário.
4. Informar a senha.
5. Confirmar os dados de acesso.
6. Aguardar a autenticação.
7. Verificar se o acesso à conta foi realizado.

**Resultado esperado:** O sistema autentica o usuário e permite o acesso à sua conta.
`
### UC02 – Criar Playlist

**Objetivo:** Permitir que o usuário crie uma nova playlist.

**Pré-condição:** O usuário deve estar autenticado no Spotify.

**Passo a passo:**

1. Acessar a conta do Spotify.
2. Localizar a opção de criar playlist.
3. Clicar na opção correspondente.
4. Informar o nome desejado para a playlist.
5. Confirmar a criação.
6. Localizar a nova playlist na biblioteca.
7. Verificar se a playlist foi criada corretamente.

**Resultado esperado:** O sistema cria uma nova playlist e a disponibiliza na biblioteca do usuário.


### UC03 – Adicionar Música

**Objetivo:** Permitir que o usuário adicione uma música a uma playlist existente.

**Pré-condição:** O usuário deve estar autenticado e possuir uma playlist criada.

**Passo a passo:**

1. Acessar o Spotify.
2. Pesquisar a música desejada.
3. Localizar a música nos resultados da pesquisa.
4. Abrir as opções disponíveis para a música.
5. Selecionar a opção de adicionar à playlist.
6. Escolher a playlist desejada.
7. Confirmar a operação.
8. Acessar a playlist e verificar se a música foi adicionada.

**Resultado esperado:** A música é adicionada corretamente à playlist selecionada.



**Resultado esperado:** A música é removida corretamente da playlist selecionada.

### UC04 – Reproduzir Música

**Objetivo:** Permitir que o usuário inicie a reprodução de uma música.

**Pré-condição:** O usuário deve conseguir acessar o Spotify e localizar uma música disponível para reprodução.

**Passo a passo:**

1. Acessar o Spotify.
2. Pesquisar a música desejada.
3. Localizar a música nos resultados.
4. Selecionar a música.
5. Clicar no botão de reprodução.
6. Verificar se o player indica que a música está sendo reproduzida.

**Resultado esperado:** O sistema inicia a reprodução da música selecionada.

### UC05– Pausar Música

**Objetivo:** Permitir que o usuário pause uma música que está sendo reproduzida.

**Pré-condição:** Deve existir uma música em reprodução.

**Passo a passo:**

1. Acessar o Spotify.
2. Iniciar a reprodução de uma música.
3. Localizar os controles do player.
4. Clicar no botão de pausa.
5. Verificar se o player indica que a reprodução foi pausada.

**Resultado esperado:** O sistema interrompe temporariamente a reprodução da música.

### UC06 – Remover Música

**Objetivo:** Permitir que o usuário remova uma música de uma playlist.

**Pré-condição:** O usuário deve estar autenticado e possuir uma playlist com pelo menos uma música.

**Passo a passo:**

1. Acessar o Spotify.
2. Abrir a biblioteca de playlists.
3. Selecionar a playlist desejada.
4. Localizar a música que deseja remover.
5. Abrir as opções disponíveis para a música.
6. Selecionar a opção de remover da playlist.
7. Confirmar a operação, caso solicitado.
8. Verificar se a música não aparece mais na playlist.

## 4. Considerações Finais

Os sete casos de uso apresentados representam funcionalidades importantes do Spotify e servirão como referência para o desenvolvimento dos testes automatizados.

A implementação dos testes permitirá verificar se as funcionalidades selecionadas apresentam o comportamento esperado durante sua execução.