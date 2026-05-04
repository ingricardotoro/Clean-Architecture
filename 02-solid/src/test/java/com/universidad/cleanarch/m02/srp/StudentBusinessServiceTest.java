package com.universidad.cleanarch.m02.srp;

import com.universidad.cleanarch.m02.srp.correcto.StudentBusinessService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

@DisplayName("SRP — StudentBusinessService (Solo reglas de negocio)")
class StudentBusinessServiceTest {

    private final StudentBusinessService service = new StudentBusinessService();

    @Test
    @DisplayName("Un estudiante con GPA >= 3.5 y asistencia >= 90% es elegible para beca")
    void eligible_when_gpa_and_attendance_meet_requirements() {
        assertThat(service.isEligibleForScholarship(3.5, 0.90)).isTrue();
        assertThat(service.isEligibleForScholarship(3.8, 0.95)).isTrue();
    }

    @Test
    @DisplayName("Un estudiante con GPA < 3.5 no es elegible para beca")
    void not_eligible_when_gpa_below_threshold() {
        assertThat(service.isEligibleForScholarship(3.4, 0.95)).isFalse();
    }

    @Test
    @DisplayName("Un estudiante con asistencia < 90% no es elegible para beca")
    void not_eligible_when_attendance_below_threshold() {
        assertThat(service.isEligibleForScholarship(3.8, 0.89)).isFalse();
    }

    @Test
    @DisplayName("GPA >= 3.8 clasifica como EXCELLENT")
    void gpa_3_8_classifies_as_excellent() {
        assertThat(service.classifyPerformance(3.8))
                .isEqualTo(StudentBusinessService.AcademicStatus.EXCELLENT);
    }

    @Test
    @DisplayName("GPA < 2.0 clasifica como AT_RISK")
    void gpa_below_2_classifies_as_at_risk() {
        assertThat(service.classifyPerformance(1.9))
                .isEqualTo(StudentBusinessService.AcademicStatus.AT_RISK);
    }
}
