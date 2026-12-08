# Sistema de Chamados Técnicos

Projeto Spring Boot estruturado em camadas (`entity`, `repository`, `service`, `controller`, `dto`, `config`) pronto para rodar no VS Code.

## Entidades e Regras
- **Entidades:** `Usuario`, `Tecnico` e `Chamado` (com `StatusChamado` e `PrioridadeChamado`).
- **Ciclo de Vida do Chamado:**
  1. **Abertura (`ABERTO`):** Registra data/hora de abertura e vincula o usuário solicitante.
  2. **Atendimento (`EM_ATENDIMENTO`):** Atribui um técnico ativo ao chamado (não permite atribuir se já estiver concluído/cancelado).
  3. **Conclusão (`CONCLUIDO`):** Exige que o chamado esteja em atendimento com um técnico atribuído, registra a solução aplicada e a data/hora de conclusão.

## Como executar no VS Code
1. Extraia a pasta e abra no VS Code (com a extensão **Extension Pack for Java** instalada).
2. Abra `src/main/java/com/projeto/ProjetoApplication.java` e clique em **Run**.
3. Use o arquivo `testes.http` (com a extensão **REST Client** ou **Thunder Client**) para testar todos os fluxos.
