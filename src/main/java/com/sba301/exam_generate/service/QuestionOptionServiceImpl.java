package com.sba301.exam_generate.service;

import com.sba301.exam_generate.entity.Question;
import com.sba301.exam_generate.entity.QuestionOption;
import com.sba301.exam_generate.exception.DataNotFoundException;
import com.sba301.exam_generate.payloads.request.CreateQuestionOptionRequest;
import com.sba301.exam_generate.payloads.request.UpdateQuestionOptionRequest;
import com.sba301.exam_generate.reporitory.QuestionOptionRepository;
import com.sba301.exam_generate.reporitory.QuestionRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class QuestionOptionServiceImpl implements QuestionOptionService{
    @Autowired
    private QuestionOptionRepository questionOptionRepo;
    @Autowired
    private QuestionRepository questionRepo;
    @Override
    public List<QuestionOption> findByQuestion(UUID questionId) {
        return questionOptionRepo.findByQuestionId(questionId);
    }

    @Override
    public QuestionOption getById(UUID id) {
        return questionOptionRepo.findById(id)
                .orElseThrow(() -> new DataNotFoundException("QuestionOption not found"));
    }

    @Override
    @Transactional
    public QuestionOption create(CreateQuestionOptionRequest req) {
        Question question = questionRepo.findById(req.getQuestionId())
                .orElseThrow(() -> new DataNotFoundException("Question not found"));
        QuestionOption o = QuestionOption.builder()
                .question(question)
                .content(req.getContent())
                .isCorrect(Boolean.TRUE.equals(req.getIsCorrect()))
                .orderNo(req.getOrderNo())
                .rationale(req.getRationale())
                .build();
        return questionOptionRepo.save(o);
    }

    @Override
    @Transactional
    public QuestionOption createUnderQuestion(UUID questionId, CreateQuestionOptionRequest req) {
        req.setQuestionId(questionId);
        return create(req);
    }

    @Override
    @Transactional
    public QuestionOption update(UUID id, UpdateQuestionOptionRequest req) {
        QuestionOption o = getById(id);
        if (req.getContent() != null) o.setContent(req.getContent());
        if (req.getIsCorrect() != null) o.setIsCorrect(req.getIsCorrect());
        if (req.getOrderNo() != null) o.setOrderNo(req.getOrderNo());
        if (req.getRationale() != null) o.setRationale(req.getRationale());
        return o;
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        if (!questionOptionRepo.existsById(id)) throw new DataNotFoundException("QuestionOption not found");
        questionOptionRepo.deleteById(id);
        questionOptionRepo.flush();
    }

    @Override
    @Transactional
    public void deleteByQuestion(UUID questionId) {
        questionOptionRepo.deleteByQuestionId(questionId);
    }
}
