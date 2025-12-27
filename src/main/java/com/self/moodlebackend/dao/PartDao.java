package com.self.moodlebackend.dao;

import com.self.moodlebackend.entities.DocumentEntity;
import com.self.moodlebackend.entities.ExamEntity;
import com.self.moodlebackend.entities.PartEntity;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public interface PartDao {
  PartEntity createPart(UUID courseId, UUID teacherId, String name, String description);

  List<PartEntity> getPartsInCourse(UUID courseId);

  PartEntity updatePart(UUID partId, UUID teacherId, String name, String description);

  void deletePart(UUID partId, UUID teacherId);

  Map.Entry<PartEntity, Map.Entry<List<DocumentEntity>, List<ExamEntity>>> getPartDetail(
      UUID partId);
}
