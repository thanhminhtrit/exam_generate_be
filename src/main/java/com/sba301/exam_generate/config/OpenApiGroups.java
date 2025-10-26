package com.sba301.exam_generate.config;

import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiGroups {
    @Bean
    public GroupedOpenApi all() {
        return GroupedOpenApi.builder()
                .group("all")
                .pathsToMatch("/**")
                .build();
    }

    @Bean
    public GroupedOpenApi authGroup() {
        return GroupedOpenApi.builder()
                .group("auth")
                .pathsToMatch("/api/v1/auth/**")
                .build();
    }

    @Bean
    public GroupedOpenApi examGroup() {
        return GroupedOpenApi.builder()
                .group("exam")
                .pathsToMatch(
                        "/api/v1/exams/**"
                )
                .build();
    }

    @Bean
    public GroupedOpenApi examSpecGroup() {
        return GroupedOpenApi.builder()
                .group("exam-spec")
                .pathsToMatch("/api/v1/exam-specs/**")
                .build();
    }

    @Bean
    public GroupedOpenApi examMatrixGroup() {
        return GroupedOpenApi.builder()
                .group("exam-matrix")
                .pathsToMatch("/api/v1/exam-matrices/**")
                .build();
    }

    @Bean
    public GroupedOpenApi matrixLessonGroup() {
        return GroupedOpenApi.builder()
                .group("matrix-lesson")
                .pathsToMatch("/api/v1/matrix-lessons/**")
                .build();
    }

    @Bean
    public GroupedOpenApi matrixObjectiveGroup() {
        return GroupedOpenApi.builder()
                .group("matrix-objective")
                .pathsToMatch("/api/v1/matrix-objectives/**")
                .build();
    }

    @Bean
    public GroupedOpenApi subjectGroup() {
        return GroupedOpenApi.builder()
                .group("subject")
                .pathsToMatch("/api/v1/subjects/**")
                .build();
    }

    @Bean
    public GroupedOpenApi gradeGroup() {
        return GroupedOpenApi.builder()
                .group("grade")
                .pathsToMatch("/api/v1/grades/**")
                .build();
    }

    @Bean
    public GroupedOpenApi lessonGroup() {
        return GroupedOpenApi.builder()
                .group("lesson")
                .pathsToMatch("/api/v1/lessons/**")
                .build();
    }

    @Bean
    public GroupedOpenApi levelGroup() {
        return GroupedOpenApi.builder()
                .group("level")
                .pathsToMatch("/api/v1/levels/**")
                .build();
    }

    @Bean
    public GroupedOpenApi objectiveGroup() {
        return GroupedOpenApi.builder()
                .group("objective")
                .pathsToMatch("/api/v1/objectives/**")
                .build();
    }

    @Bean
    public GroupedOpenApi questionGroup() {
        return GroupedOpenApi.builder()
                .group("question")
                .pathsToMatch("/api/v1/questions/**")
                .build();
    }

    @Bean
    public GroupedOpenApi questionTypeGroup() {
        return GroupedOpenApi.builder()
                .group("question-type")
                .pathsToMatch("/api/v1/question-types/**")
                .build();
    }

    @Bean
    public GroupedOpenApi questionOptionGroup() {
        return GroupedOpenApi.builder()
                .group("question-option")
                .pathsToMatch("/api/v1/question-options/**")
                .build();
    }

    @Bean
    public GroupedOpenApi resourceGroup() {
        return GroupedOpenApi.builder()
                .group("resource")
                .pathsToMatch("/api/v1/resources/**")
                .build();
    }

    @Bean
    public GroupedOpenApi teacherGroup() {
        return GroupedOpenApi.builder()
                .group("teacher")
                .pathsToMatch("/api/v1/teachers/**")
                .build();
    }
}
