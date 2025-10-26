package com.sba301.exam_generate.service;

import com.sba301.exam_generate.entity.Lesson;
import com.sba301.exam_generate.entity.Level;
import com.sba301.exam_generate.entity.Question;
import com.sba301.exam_generate.entity.QuestionType;
import com.sba301.exam_generate.exception.DataNotFoundException;
import com.sba301.exam_generate.payloads.request.CreateQuestionRequest;
import com.sba301.exam_generate.payloads.request.UpdateQuestionRequest;
import com.sba301.exam_generate.reporitory.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.UUID;

@Service
public class QuestionServiceImpl implements QuestionService {
    @Autowired
    private QuestionRepository questionRepo;
    @Autowired
    private LessonRepository lessonRepo;
    @Autowired
    private QuestionTypeRepository questionTypeRepo;
    @Autowired
    private LevelRepository levelRepo;

    @Override
    public List<Question> findAll() {
        return questionRepo.findAll();
    }

    @Override
    public List<Question> findByLesson(UUID lessonId) {
        return questionRepo.findByLessonId(lessonId);
    }

    @Override
    public Question getById(UUID id) {
        return questionRepo.findById(id)
                .orElseThrow(() -> new DataNotFoundException("Question not found"));
    }

    @Override
    @Transactional
    public Question create(CreateQuestionRequest req) {
        Lesson lesson = lessonRepo.findById(req.getLessonId())
                .orElseThrow(() -> new DataNotFoundException("Lesson not found"));
        Level level = levelRepo.findById(req.getLevelId())
                .orElseThrow(() -> new DataNotFoundException("Level not found"));
        QuestionType type = questionTypeRepo.findById(req.getTypeId())
                .orElseThrow(() -> new DataNotFoundException("QuestionType not found"));

        Question q = Question.builder()
                .lesson(lesson)
                .level(level)
                .type(type)
                .stem(req.getStem())
                .metadata(req.getMetadata() == null ? null : new HashMap<>(req.getMetadata()))
                .explanation(req.getExplanation())
                .isPublic(req.getIsPublic() == null ? Boolean.TRUE : req.getIsPublic())
                .timesUsed(0)
                .build();
        return questionRepo.save(q);
    }

    @Override
    @Transactional
    public Question update(UUID id, UpdateQuestionRequest req) {
        Question q = getById(id);

        if (req.getLessonId() != null) {
            Lesson lesson = lessonRepo.findById(req.getLessonId())
                    .orElseThrow(() -> new DataNotFoundException("Lesson not found"));
            q.setLesson(lesson);
        }
        if (req.getLevelId() != null) {
            Level level = levelRepo.findById(req.getLevelId())
                    .orElseThrow(() -> new DataNotFoundException("Level not found"));
            q.setLevel(level);
        }
        if (req.getTypeId() != null) {
            QuestionType type = questionTypeRepo.findById(req.getTypeId())
                    .orElseThrow(() -> new DataNotFoundException("QuestionType not found"));
            q.setType(type);
        }
        if (req.getStem() != null) q.setStem(req.getStem());
        if (req.getMetadata() != null) q.setMetadata(new HashMap<>(req.getMetadata()));
        if (req.getExplanation() != null) q.setExplanation(req.getExplanation());
        if (req.getIsPublic() != null) q.setIsPublic(req.getIsPublic());

        return q;
    }

    @Override
    public void delete(UUID id) {
        if (!questionRepo.existsById(id)) throw new DataNotFoundException("Question not found");
        questionRepo.deleteById(id);
        questionRepo.flush();
    }
}
