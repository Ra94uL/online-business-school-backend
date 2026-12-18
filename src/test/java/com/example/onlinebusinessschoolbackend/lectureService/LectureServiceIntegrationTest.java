
package com.example.onlinebusinessschoolbackend.lectureService;

import com.example.onlinebusinessschoolbackend.model.Lecture;
import com.example.onlinebusinessschoolbackend.service.LectureService;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class LectureServiceIntegrationTest {

    @Autowired
    private LectureService lectureService;

    @Test
    @Sql("/sql/test-database-data.sql")
    @Transactional
    public void lecturesAreSortedCorrectly() {

        List<Lecture> lectures =
                lectureService.getLecturesByModuleId(100);

        assertEquals(3, lectures.size());

        assertEquals(1, lectures.get(0).getLecture_sequence_number());
        assertEquals(2, lectures.get(1).getLecture_sequence_number());
        assertEquals(3, lectures.get(2).getLecture_sequence_number());
    }

    @Test
    @Sql("/sql/test-database-data.sql")
    @Transactional
    public void lecturesFromOtherModulesAreExcluded() {

        List<Lecture> lectures =
                lectureService.getLecturesByModuleId(100);

        assertEquals(3, lectures.size());

        assertTrue(lectures.stream().allMatch(
                lecture -> lecture.getCourseModule().getModule_id() == 100
        ));
    }

    @Test
    @Sql("/sql/test-database-data.sql")
    @Transactional
    public void moduleWithoutLecturesReturnsEmptyList() {

        List<Lecture> lectures =
                lectureService.getLecturesByModuleId(102);

        assertTrue(lectures.isEmpty());
    }
    @Test
    @Sql("/sql/test-lecture-data.sql")
    @Transactional
    public void returnsLecturesFromAllModulesInCourse() {

        List<Lecture> lectures =
                lectureService.getLecturesByCourseId(100);

        assertEquals(4, lectures.size());

        assertTrue(lectures.stream().anyMatch(
                lecture -> lecture.getCourseModule().getModule_id() == 100
        ));

        assertTrue(lectures.stream().anyMatch(
                lecture -> lecture.getCourseModule().getModule_id() == 101
        ));
    }

    @Test
    @Sql("/sql/test-lecture-data.sql")
    @Transactional
    public void courseLecturesAreSortedCorrectly() {

        List<Lecture> lectures =
                lectureService.getLecturesByCourseId(100);

        List<Integer> lectureIds = lectures.stream()
                .map(Lecture::getLecture_id)
                .toList();

        assertEquals(List.of(103, 101, 102, 100), lectureIds);
    }

    @Test
    @Sql("/sql/test-lecture-data.sql")
    @Transactional
    public void courseWithoutLecturesReturnsEmptyList() {

        List<Lecture> lectures =
                lectureService.getLecturesByCourseId(101);

        assertTrue(lectures.isEmpty());
    }

    @Test
    @Sql("/sql/test-lecture-data.sql")
    @Transactional
    public void lecturesFromOtherCoursesAreExcluded() {

        List<Lecture> lectures =
                lectureService.getLecturesByCourseId(100);

        assertEquals(4, lectures.size());

        assertTrue(lectures.stream().allMatch(
                lecture -> lecture.getCourseModule()
                        .getCourse().getCourse_id() == 100
        ));


    }


}
