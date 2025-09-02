package com.academiadev;

import com.academiadev.data.InitialData;
import com.academiadev.exceptions.AuthException;
import com.academiadev.exceptions.BusinessException;
import com.academiadev.exceptions.EnrollmentException;
import com.academiadev.model.*;
import com.academiadev.services.*;
import com.academiadev.util.GenericCsvExporter;

import java.util.*;

public class Main {
    private static final Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {

        InitialData seed = new InitialData();
        CourseService courseService = new CourseService(seed.coursesByTitle);
        UserService userService = new UserService(seed.usersByEmail);
        EnrollmentService enrollmentService = new EnrollmentService(seed.enrollments);
        SupportService supportService = new SupportService();
        ReportService reportService = new ReportService(courseService, userService, enrollmentService);
        AuthService auth = new AuthService();

        System.out.println("=== AcademiaDev – Plataforma de Cursos (Protótipo) ===\n");

        while (true) {
            try {
                System.out.print("Login por e-mail: ");
                String email = SC.nextLine().trim();
                AuthService.Session session = auth.login(email, userService::findAdmin, userService::findStudent);
                if (session.role == AuthService.Role.ADMIN) adminMenu((Admin) session.user, courseService, userService, enrollmentService, supportService, reportService);
                else studentMenu((Student) session.user, courseService, enrollmentService, supportService);
            } catch (AuthException e) {
                System.out.println("Erro: " + e.getMessage());
            }
            System.out.print("\nDeseja sair? (s/N): ");
            if (SC.nextLine().trim().equalsIgnoreCase("s")) break;
        }
        System.out.println("Até logo!");
    }

    private static void adminMenu(Admin admin, CourseService courseService, UserService userService,
                                  EnrollmentService enrollmentService, SupportService supportService, ReportService reportService) {
        while (true) {
            System.out.println("\n-- Menu Admin -- ("+admin.getEmail()+")");
            System.out.println("1) Gerenciar status de cursos (ativar/inativar)");
            System.out.println("2) Alterar plano de aluno");
            System.out.println("3) Atender próximo ticket de suporte (FIFO)");
            System.out.println("4) Relatórios");
            System.out.println("5) Exportar CSV");
            System.out.println("0) Sair do menu Admin");
            System.out.print("Opção: ");
            String op = SC.nextLine();
            switch (op) {
                case "1" -> toggleCourseStatus(courseService);
                case "2" -> changeStudentPlan(userService);
                case "3" -> processTicket(supportService);
                case "4" -> reports(reportService, enrollmentService);
                case "5" -> exportCsvMenu(courseService, userService, enrollmentService, supportService);
                case "0" -> { return; }
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    private static void studentMenu(Student student, CourseService courseService, EnrollmentService enrollmentService, SupportService supportService) {
        while (true) {
            System.out.println("\n-- Menu Student -- ("+student.getEmail()+")");
            System.out.println("Plano: "+student.getSubscriptionPlan().name());
            System.out.println("1) Consultar catálogo de cursos ativos");
            System.out.println("2) Matricular-se em curso");
            System.out.println("3) Consultar matrículas");
            System.out.println("4) Atualizar progresso");
            System.out.println("5) Cancelar matrícula");
            System.out.println("6) Abrir ticket de suporte");
            System.out.println("0) Sair do menu Student");
            System.out.print("Opção: ");
            String op = SC.nextLine();
            try {
                switch (op) {
                    case "1" -> courseService.listActive().forEach(System.out::println);
                    case "2" -> enrollFlow(student, courseService, enrollmentService);
                    case "3" -> enrollmentService.listByStudent(student.getEmail()).forEach(System.out::println);
                    case "4" -> updateProgressFlow(student, enrollmentService);
                    case "5" -> cancelFlow(student, enrollmentService);
                    case "6" -> openTicketFlow(student, supportService);
                    case "0" -> { return; }
                    default -> System.out.println("Opção inválida.");
                }
            } catch (BusinessException | IllegalArgumentException e) {
                System.out.println("Erro: "+e.getMessage());
            }
        }
    }

    private static void toggleCourseStatus(CourseService courseService) {
        System.out.print("Título do curso: ");
        String title = SC.nextLine();
        Optional<Course> c = courseService.findByTitle(title);
        if (c.isEmpty()) { System.out.println("Curso não encontrado."); return; }
        Course course = c.get();
        course.setStatus(course.isActive() ? Status.INACTIVE : Status.ACTIVE);
        System.out.println("Novo status: "+course.getStatus());
    }

    private static void changeStudentPlan(UserService userService) {
        System.out.print("E-mail do aluno: ");
        String email = SC.nextLine();
        Optional<Student> sOpt = userService.findStudent(email);
        if (sOpt.isEmpty()) { System.out.println("Aluno não encontrado."); return; }
        Student st = sOpt.get();
        System.out.print("Plano (BASIC/PREMIUM): ");
        String plan = SC.nextLine();
        if (plan.equalsIgnoreCase("BASIC")) st.setSubscriptionPlan(new BasicPlan());
        else if (plan.equalsIgnoreCase("PREMIUM")) st.setSubscriptionPlan(new PremiumPlan());
        else { System.out.println("Plano inválido."); return; }
        System.out.println("Plano atualizado para "+st.getSubscriptionPlan().name());
    }

    private static void processTicket(SupportService supportService) {
        supportService.peek().ifPresentOrElse(
                t -> System.out.println("Próximo: "+t),
                () -> System.out.println("Fila vazia."));
        supportService.processNext().ifPresent(t -> System.out.println("Atendido: "+t));
    }

    private static void reports(ReportService reportService, EnrollmentService enrollmentService) {
        System.out.println("\nRelatórios:");
        System.out.println("1) Cursos por nível");
        System.out.println("2) Instrutores únicos (ACTIVE)"); 
        System.out.println("3) Alunos agrupados por plano");
        System.out.println("4) Média geral de progresso");
        System.out.println("5) Aluno com mais matrículas ativas");
        System.out.print("Opção: ");
        String op = SC.nextLine();
        switch (op) {
            case "1" -> {
                System.out.print("Nível (BEGINNER/INTERMEDIATE/ADVANCED): ");
                DifficultyLevel lv = DifficultyLevel.valueOf(SC.nextLine().trim().toUpperCase());
                reportService.coursesByLevel(lv).forEach(System.out::println);
            }
            case "2" -> reportService.uniqueActiveInstructors().forEach(System.out::println);
            case "3" -> reportService.studentsGroupedByPlan().forEach((plan, list) -> {
                System.out.println("Plan " + plan + ":");
                list.forEach(s -> System.out.println("  - "+s));
            });
            case "4" -> System.out.println("Média geral de progresso: " + String.format(Locale.US, "%.2f", reportService.overallAverageProgress()) + "%");
            case "5" -> System.out.println("Top aluno: " + reportService.studentWithMostActiveEnrollments().map(User::toString).orElse("N/A"));
            default -> System.out.println("Opção inválida.");
        }
    }

    private static void exportCsvMenu(CourseService courseService, UserService userService, EnrollmentService enrollmentService, SupportService supportService) {
        System.out.println("Exportar qual entidade? (COURSE/STUDENT/ENROLLMENT/TICKET)");
        String what = SC.nextLine().trim().toUpperCase();
        List<?> data;
        switch (what) {
            case "COURSE" -> data = new ArrayList<>(courseService.getStore().values());
            case "STUDENT" -> data = userService.getStore().values().stream().filter(u -> u instanceof Student).toList();
            case "ENROLLMENT" -> data = enrollmentService.getStore();
            case "TICKET" -> data = new ArrayList<>(supportService.getQueue());
            default -> { System.out.println("Tipo inválido."); return; }
        }
        System.out.println("Informe os nomes dos campos (separados por vírgula). Exemplos:\n"+
                "COURSE: title,description,instructorName,durationInHours,difficultyLevel,status\n"+
                "STUDENT: name,email,subscriptionPlan\n"+
                "ENROLLMENT: student,course,progress,active,createdAt\n"+
                "TICKET: id,userEmail,title,message,createdAt");
        String cols = SC.nextLine();
        List<String> columns = Arrays.stream(cols.split(",")).map(String::trim).filter(s -> !s.isEmpty()).toList();
        try {
            String csv = GenericCsvExporter.export((List) data, columns);
            System.out.println("\n=== CSV ===\n" + csv);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao gerar CSV: "+e.getMessage());
        }
    }

    private static void enrollFlow(Student s, CourseService courseService, EnrollmentService enrollmentService) {
        System.out.print("Curso (title): ");
        String title = SC.nextLine();
        Course c = courseService.findByTitle(title).orElseThrow(() -> new EnrollmentException("Curso não encontrado."));
        Enrollment e = enrollmentService.enroll(s, c);
        System.out.println("Matriculado: "+e);
    }

    private static void updateProgressFlow(Student s, EnrollmentService enrollmentService) {
        System.out.print("Curso (title): ");
        String title = SC.nextLine();
        System.out.print("Novo progresso (0..100): ");
        int p = Integer.parseInt(SC.nextLine());
        enrollmentService.updateProgress(s, title, p);
        System.out.println("Progresso atualizado.");
    }

    private static void cancelFlow(Student s, EnrollmentService enrollmentService) {
        System.out.print("Curso (title): ");
        String title = SC.nextLine();
        enrollmentService.cancel(s, title);
        System.out.println("Matrícula cancelada.");
    }

    private static void openTicketFlow(User u, SupportService supportService) {
        System.out.print("Título do ticket: ");
        String t = SC.nextLine();
        System.out.print("Mensagem: ");
        String m = SC.nextLine();
        supportService.open(new com.academiadev.model.SupportTicket(u.getEmail(), t, m));
        System.out.println("Ticket aberto. Posição na fila: "+supportService.size());
    }
}
