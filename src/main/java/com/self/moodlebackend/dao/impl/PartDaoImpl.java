package com.self.moodlebackend.dao.impl;

import com.self.moodlebackend.dao.PartDao;
import com.self.moodlebackend.entities.CourseEntity;
import com.self.moodlebackend.entities.DocumentEntity;
import com.self.moodlebackend.entities.ExamEntity;
import com.self.moodlebackend.entities.PartEntity;
import com.self.moodlebackend.exceptions.course.CourseNotFoundException;
import com.self.moodlebackend.exceptions.part.PartNotFoundException;
import com.self.moodlebackend.exceptions.user.InvalidTeacherPermissionException;
import com.self.moodlebackend.repositories.*;
import com.self.moodlebackend.shared.constants.MessageConstant;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class PartDaoImpl implements PartDao {
  private final PartRepository partRepository;
  private final CourseRepository courseRepository;
  private final DocumentRepository documentRepository;
  private final ExamRepository examRepository;
  private final TeacherCourseRepository teacherCourseRepository;

  @Override
  public PartEntity createPart(UUID courseId, UUID teacherId, String name, String description) {
    if (!this.isTeacherOfCourse(courseId, teacherId)) {
      throw new InvalidTeacherPermissionException(MessageConstant.INVALID_TEACHER_PERMISSION);
    }
    CourseEntity courseEntity =
        courseRepository
            .findById(courseId)
            .orElseThrow(
                () ->
                    new CourseNotFoundException(
                        String.format(MessageConstant.COURSE_NOT_FOUND, courseId)));

    return partRepository.save(
        PartEntity.builder()
            .course(courseEntity)
            .name(name)
            .description(description)
            .createdBy(teacherId)
            .modifiedBy(teacherId)
            .build());
  }

  @Override
  public List<PartEntity> getPartsInCourse(UUID courseId) {
    courseRepository
        .findById(courseId)
        .orElseThrow(
            () ->
                new CourseNotFoundException(
                    String.format(MessageConstant.COURSE_NOT_FOUND, courseId)));
    return partRepository.findAllByCourse_Id(courseId);
  }

  @Override
  public PartEntity updatePart(UUID partId, UUID teacherId, String name, String description) {
    PartEntity partEntity =
        partRepository
            .findById(partId)
            .orElseThrow(
                () ->
                    new PartNotFoundException(
                        String.format(MessageConstant.PART_NOT_FOUND, partId)));

    if (!this.isTeacherOfCourse(partEntity.getCourse().getId(), teacherId)) {
      throw new InvalidTeacherPermissionException(MessageConstant.INVALID_TEACHER_PERMISSION);
    }

    partEntity.setName(name);
    partEntity.setDescription(description);
    partEntity.setModifiedBy(teacherId);
    return partRepository.save(partEntity);
  }

  @Override
  public void deletePart(UUID partId, UUID teacherId) {
    PartEntity partEntity =
        partRepository
            .findById(partId)
            .orElseThrow(
                () ->
                    new PartNotFoundException(
                        String.format(MessageConstant.PART_NOT_FOUND, partId)));

    if (!this.isTeacherOfCourse(partEntity.getCourse().getId(), teacherId)) {
      throw new InvalidTeacherPermissionException(MessageConstant.INVALID_TEACHER_PERMISSION);
    }

    partEntity.setDeleted(true);
    partEntity.setModifiedBy(teacherId);
    partRepository.save(partEntity);
  }

  @Override
  public Map.Entry<PartEntity, Map.Entry<List<DocumentEntity>, List<ExamEntity>>> getPartDetail(
      UUID partId) {
    PartEntity partEntity =
        partRepository
            .findById(partId)
            .orElseThrow(
                () ->
                    new PartNotFoundException(
                        String.format(MessageConstant.PART_NOT_FOUND, partId)));
    List<DocumentEntity> documentEntities = documentRepository.findAllByPart_Id(partId);
    List<ExamEntity> examEntities = examRepository.findAllByPart_Id(partId);
    return Map.entry(partEntity, Map.entry(documentEntities, examEntities));
  }

  private boolean isTeacherOfCourse(UUID courseId, UUID teacherId) {
    return teacherCourseRepository.findByCourse_IdAndTeacher_Id(courseId, teacherId).isPresent();
  }
}
