package com.finance.FinanceDashboard.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FinancialRecord {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private Double amount;

        @Enumerated(EnumType.STRING)
        private RecordType type;

        private String category;

        private LocalDate date;

        private String description;

        @ManyToOne
        @JoinColumn(name = "user_id")
        private User createdBy;

        public void setId(Long id) {
                this.id = id;
        }

        public void setAmount(Double amount) {
                this.amount = amount;
        }

        public void setType(RecordType type) {
                this.type = type;
        }

        public void setCategory(String category) {
                this.category = category;
        }

        public void setDate(LocalDate date) {
                this.date = date;
        }

        public void setDescription(String description) {
                this.description = description;
        }

        public void setCreatedBy(User createdBy) {
                this.createdBy = createdBy;
        }
}
