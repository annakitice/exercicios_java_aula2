

**Hierarquia de Usuários**

A plataforma utiliza uma estrutura onde a classe base, chamada User, é abstrata. Isso significa que ela serve como um modelo para as classes Student (aluno) e Admin (administrador). Nessa classe base, mantive os atributos comuns a todos os usuários, como id, nome e e-mail, para evitar repetir código. Essa organização permitiu tratar todos os usuários de forma genérica quando necessário, por exemplo, durante a autenticação ou na abertura de chamados de suporte.



**Relações entre as Entidades**

Cada aluno (Student) possui um plano de assinatura (SubscriptionPlan) que define as regras para suas matrículas, como limites de cursos. As matrículas (Enrollment) fazem a conexão entre o aluno e o curso, além de registrar o progresso individual de cada estudante. Já os chamados de suporte (SupportTicket) podem ser abertos por qualquer usuário, mas somente os administradores são responsáveis por processá-los, seguindo uma ordem justa de atendimento.



**Serviços Específicos**

O sistema foi dividido em serviços que cuidam de responsabilidades específicas, garantindo organização e clareza:

-AuthService: responsável pelo login e autenticação dos usuários.

-UserService: gerencia operações básicas como criação, leitura, atualização e exclusão de usuários.

-CourseService: cuida da busca e gestão dos cursos disponíveis.

-EnrollmentService: gerencia as matrículas e o acompanhamento do progresso dos alunos.

-SupportService: administra a fila de chamados de suporte, garantindo atendimento na ordem correta.

-ReportService: gera relatórios utilizando recursos modernos para manipulação de dados.

Essa divisão segue o princípio da responsabilidade única, onde cada parte do sistema tem uma função bem definida.



**Tratamento das Regras de Negócio**

Para garantir que as regras do sistema sejam respeitadas, utilizei exceções personalizadas, como BusinessException e AuthException. Por exemplo, ao tentar matricular um aluno, o sistema verifica se o curso está ativo e se o aluno não ultrapassou o limite de cursos permitido pelo seu plano, tratando qualquer problema de forma clara e segura.



**Exportação Flexível de Dados**

A plataforma conta com um utilitário genérico para exportar dados em formato CSV, chamado GenericCsvExporter. Ele usa técnicas avançadas para funcionar com qualquer tipo de lista de objetos, evitando a repetição de código e facilitando a criação de relatórios dinâmicos e escaláveis.



**Design Modular e Flexível**

O sistema foi pensado para ser modular, o que traz várias vantagens, como:

-A possibilidade de incluir novos tipos de usuários, como professores, ou novos planos de assinatura sem grandes mudanças.

-Alterar a lógica de geração de relatórios sem impactar outras áreas, como matrículas ou suporte.

-Trocar o mecanismo de armazenamento de dados, por exemplo, migrar de uma solução em memória para um banco de dados, sem precisar modificar os serviços que usam esses dados.

