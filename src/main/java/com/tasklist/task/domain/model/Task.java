    package com.tasklist.task.domain.model;


    import com.tasklist.task.domain.model.enums.Priority;
    import jakarta.persistence.*;
    import jakarta.validation.constraints.NotBlank;
    import lombok.AllArgsConstructor;
    import lombok.Data;
    import lombok.NoArgsConstructor;

    import java.time.LocalDateTime;

    @Entity
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public class Task {

        @Id
        @GeneratedValue(strategy= GenerationType.AUTO)
        private Long id;

        @NotBlank(message = "The Title Can Not be Blank")
        private String title;

        private String description;

        @Enumerated(EnumType.STRING)
        private Priority priority;

        private Boolean completed;

        private LocalDateTime createdAt;

        public void onCreate() {
            this.createdAt = LocalDateTime.now();
        }
    }
