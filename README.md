# ATIVIDADE INDIVIDUAL - TESTE DE CAIXA BRANCA E REVISÃO DE CÓDIGO-FONTE

**Aluno**: João Pedro Gaspar  
**RA**: 251752   
**Professor**: Daniel Ohata   
**Disciplina**: UI/UX    
**Semestre**: 4 Semestre    


## 1. Introdução e identificação do cenário   
**Introdução:** Esta atividade tem como objetivo analisar um código Java legado, inspecionar problemas de qualidade e segurança, modelar seu fluxo de controle, calcular a complexidade ciclomática, identificar caminhos básicos independentes, elaborar e executar testes e comparar o código original com uma versão revisada.    


## Cenário Escolhido   
O cenário escolhido foi **consultarQuantidade(...) e registrarSaida(...)**.   
Controle de Estoque - Arquivo CSV.   

## 2. Instruções de execução    
- A execução do teste foi realizada no VSCODE.    
- Utilizei o EXCEL para registrar a planilha disponibilizada pelo professor.    
- Para a realização dos grafos foi utilizado a ferramenta DRAW.IO.   
## 3. Análise estática    

Foi realizada a análise estática do codigo original que o professor nos enviou, antes de realizar a refatoração.
Na descrição da atividade, o professor solicitou a avaliação dos seguintes aspectos: 
- Documentação, nomenclatura, organização, legibilidade e responsabilidades;
- Validação de entrada, estado dos atributos, condições de borda e retornos;
- Recursos externos, fechamento de arquivos/conexões e tratamento de exceções;
- Segurança (quando aplicável), falhas lógicas, redundâncias e boas práticas.

E foi documentada via uma planilha do excel fornecida pelo Professor Daniel Ohata.
[PLANO DE TESTE.xlsx](./PLANO%20DE%20TESTE.xlsx)

Abaixo irei disponibilizar os prints referentes as analises. 

![Foto1](images/Planilha1.png)     
![Foto2](images/Planilha2.png)     
![Foto3](images/Planilha3.png)   
![Foto4](images/Planilha4.png)    


## 4. 2 grafos e suas convenções
A ferramenta utilizada para a realização dos grafos foi a DRAW.IO.      
[Draw.io](https://www.draw.io)

Padronização do grafo: considerar entrada, saída, comandos sequenciais e decisões explícitas (if, while, for, switch, incluindo o término do laço). Representar os blocos try/catch e os possíveis desvios para catch que sejam relevantes; deixar explícito no README quais exceções e arestas excepcionais foram modeladas. Contabilizar break e return na topologia.     

### Grafo do método consultarQuantidade()
![Grafo consultarQuantidade](diagramas/consultarQuantidade().png)    
- **Número de nós (N):** 12      
- **Número de arestas (E):** 17       
- **Componentes conexos (P):** 1       


### Grafo do método registrarSaida()    
![Grafo registrarSaida](diagramas/registrarSaida().png)    
- **Número de nós (N):** 10      
- **Número de arestas (E):** 13     
- **Componentes conexos (P):** 1     





## 5. Calula de V(G) por metódo   
**Cálculo**: usar *V(G) = E - N + 2P, com P = 1* para cada grafo de método com um único componente conectado.  
Onde:   
- **E:** número de arestas;    
- **N:** número de nós;    
- **P:** número de componentes conexos;    
- **V(G):** complexidade ciclomática.    


### Método consultarQuantidade()    

- E = 17  
- N = 12 
- P = 1   

V(G) = 17 - 12 + 2    
V(G) = 7     

### Método registrarSaida()   
- E = 13  
- N = 10  
- P = 1  

V(G) = 13 - 10 + 2   
V(G) = 5   


## 6. Caminhos Basicos    
Os caminhos básicos independentes foram identificados a partir dos grafos de fluxo de controle.    


### Método consultarQuantidade().    

**Caminho 1**    
- Caminho: 1 → 2 → 3 → 4 → 5 → 11 → 12.  
- Decisão: while falso.   
- Iterações: nenhuma.   
  
**Caminho 2**.   
- Caminho: 1 → 2 → 3 → 4 → 5 → 6 → 7 → 8 → 9 → 11 → 12.  
- Decisões: while verdadeiro e if verdadeiro.   
- Iterações: uma, encerrada pelo break.   
- Resultado: retorna a quantidade encontrada.   

**Caminho 3**.  
- Caminho: 1 → 2 → 3 → 4 → 5 → 6 → 7 → 5 → 11 → 12.   
- Decisões: while verdadeiro, if falso e posteriormente while falso.    
- Iterações: uma, considerando um arquivo com apenas um produto diferente do consultado.    
- Resultado: retorna 0.   

**Caminho 4**. 
- Caminho: 1 → 2 → 3 → 10 → 11 → 12.    
- Exceção: IOException durante a abertura do arquivo.    
- Iterações: nenhuma.    
- Resultado: retorna 0.   

**Caminho 5**. 
- Caminho: 1 → 2 → 3 → 4 → 5 → 10 → 11 → 12.  
- Exceção: IOException durante a leitura.    
- Iterações: nenhuma concluída.    
- Resultado: retorna 0.   

**Caminho 6**.   
- Caminho: 1 → 2 → 3 → 4 → 5 → 6 → 7 → 12.   
- Decisão: while verdadeiro.    
- Exceção: ArrayIndexOutOfBoundsException ao acessar colunas[0].   
- Iterações: uma, interrompida pela exceção.    
- Resultado: encerramento excepcional do método.    

**Caminho 7**. 
- Caminho: 1 → 2 → 3 → 4 → 5 → 6 → 7 → 8 → 12
- Decisões: while verdadeiro e if verdadeiro.
- Exceções possíveis: NumberFormatException ou ArrayIndexOutOfBoundsException.
- Iterações: uma, interrompida pela exceção.
- Resultado: encerramento excepcional do método.



### Método registrarSaida().    

**Caminho 1**.   
- Caminho: 1 → 2 → 3 → 4 → 5 → 6 → 7 → 10   
- Decisão: if verdadeiro.  
- Resultado: atualiza ultimaMovimentacao e retorna true.   
 
**Caminho 2**.   
- Caminho: 1 → 2 → 3 → 9 → 10.  
- Decisão: if falso.   
- Resultado: retorna false.   

**Caminho 3**.   
- Caminho: 1 → 2 → 3 → 4 → 8 → 9 → 10. 
- Decisão: if verdadeiro.  
- Exceção: IOException durante a abertura do arquivo.  
- Resultado: retorna false.   
 
**Caminho 4**.    
- Caminho: 1 → 2 → 3 → 4 → 5 → 8 → 9 → 10.  
- Decisão: if verdadeiro.   
- Exceção: IOException durante a escrita no arquivo.   
- Resultado: retorna false.   

**Caminho 5**.    
- Caminho: 1 → 2 → 10.  
- Exceções possíveis: NumberFormatException ou ArrayIndexOutOfBoundsException.   
- Resultado: encerramento excepcional do método.   


## 7. Matriz de casos de teste e resultados


### 7.1 Método consultarQuantidade()

| ID | Método | Caminho | Entrada | Precondição | Resultado esperado | Resultado observado | Status | Evidência |
|---|---|---|---|---|---|---|---|---|
| CT01 | consultarQuantidade() | CQ1 | A001 | CSV vazio | Retorna 0 | Retornou 0 | Aprovado | [Resultado](evidencias/resultados.txt) |
| CT02 | consultarQuantidade() | CQ2 | A001 | CSV contém A001;10 | Retorna 10 | Retornou 10 | Aprovado | [Resultado](evidencias/resultados.txt) |
| CT03 | consultarQuantidade() | CQ3 | A001 | CSV contém B001;10 | Retorna 0 | Retornou 0 | Aprovado | [Resultado](evidencias/resultados.txt) |
| CT04 | consultarQuantidade() | CQ4 | A001 | Arquivo inexistente | Retorna 0 | Retornou 0 | Aprovado | [Resultado](evidencias/resultados.txt) |
| CT05 | consultarQuantidade() | CQ5 | A001 | Falha durante leitura | Retorna 0 | Não observado | Não executado | [Resultado](evidencias/resultados.txt) |
| CT06 | consultarQuantidade() | CQ6 | A001 | CSV contém apenas ; | ArrayIndexOutOfBoundsException | ArrayIndexOutOfBoundsException | Aprovado | [Resultado](evidencias/resultados.txt) |
| CT07 | consultarQuantidade() | CQ7 | A001 | CSV contém A001;abc | NumberFormatException | NumberFormatException | Aprovado | [Resultado](evidencias/resultados.txt) |

### 7.2 Método registrarSaida()

| ID | Método | Caminho | Entrada | Precondição | Resultado esperado | Resultado observado | Status | Evidência |
|---|---|---|---|---|---|---|---|---|
| CT08 | registrarSaida() | RS1 | A001, 5 | Estoque de 10 unidades | Retorna true e atualiza ultimaMovimentacao | Retornou true e atualizou ultimaMovimentacao | Aprovado | [Resultado](evidencias/resultados.txt) |
| CT09 | registrarSaida() | RS2 | A001, 15 | Estoque de 10 unidades | Retorna false | Retornou false | Aprovado | [Resultado](evidencias/resultados.txt) |
| CT10 | registrarSaida() | RS3 | A001, 5 | Falha na abertura do arquivo de movimentações | Retorna false | Retornou false | Aprovado | [Resultado](evidencias/resultados.txt) |
| CT11 | registrarSaida() | RS4 | A001, 5 | Falha durante escrita | Retorna false | Não observado | Não executado | [Resultado](evidencias/resultados.txt) |
| CT12 | registrarSaida() | RS5 | A001, 5 | CSV contém A001;abc | NumberFormatException | NumberFormatException | Aprovado | [Resultado](evidencias/resultados.txt) |

## 8. Correções implementadas e comparação antes/depois


### Correções implementadas

- Fechamento automático dos arquivos utilizando try-with-resources;
- Eliminação dos blocos catch vazios;
- Validação dos códigos dos produtos;
- Validação das quantidades informadas;
- Validação da estrutura do arquivo CSV;
- Tratamento de quantidades inválidas armazenadas no estoque;
- Proteção contra caracteres que comprometem a estrutura dos arquivos;
- Atualização da quantidade disponível após uma saída;
- Atualização do atributo ultimaMovimentacao após a conclusão das operações;
- Inclusão de comentários explicativos.

### Comparação entre as versões

| Critério | Código original | Código revisado |
|---|---|---|
| Segurança | Ausência de validação das entradas | Validação dos códigos e quantidades |
| Confiabilidade | Recursos não fechados e estoque desatualizado | Fechamento automático dos recursos e atualização do estoque |
| Legibilidade | Ausência de documentação dos métodos | Comentários explicativos |
| Tratamento de erros | Exceções ignoradas ou não tratadas | Exceções com mensagens explicativas |
| Complexidade ciclomática | V(G) = 7 na consulta e V(G) = 5 no registro de saída | Inclusão de novas decisões e validações, com possibilidade de aumento da complexidade |



## 9. Limitações

Durante o desenvolvimento da atividade, foram identificadas as seguintes limitações:

- A complexidade ciclomática e os grafos de fluxo de controle foram elaborados somente para o código original.
- Nem todas as validações implementadas na versão revisada receberam testes específicos.
- A versão revisada não possui controle de concorrência para acessos simultâneos aos arquivos.


## 10. Conclusão e referências

### Conclusão

A realização desta atividade permitiu aplicar os conceitos de teste de caixa branca por meio da análise estática e estrutural de um código legado.
Por meio dos grafos de fluxo de controle, foi possível calcular a complexidade ciclomática, identificar os caminhos básicos e elaborar os casos de teste.
A implementação da versão revisada permitiu corrigir os principais problemas identificados, melhorando a segurança, a confiabilidade e a legibilidade do código.
A aplicação dos testes de caixa branca contribui para a identificação de falhas e para a melhoria da qualidade do software.

