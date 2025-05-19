package com.mobylab.springbackend.service;

import com.mobylab.springbackend.dto.feedback.FeedbackRequestDto;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.mail.*;
//import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.logging.Logger;


@Service
public class FeedbackService {

//    @Autowired
//    private JavaMailSender emailSender;

    private Logger logger = Logger.getLogger(FeedbackService.class.getName());

    public void sendFeedback(FeedbackRequestDto feedbackRequestDto) {
//        SimpleMailMessage message = new SimpleMailMessage();
//        message.setTo("feedback@example.com"); // Replace with recipient email
//        message.setSubject("New Feedback Received");
//        message.setText(feedbackRequestDto.getMessage());
//
//        emailSender.send(message);
        logger.info("Sending Feedback Request:" + feedbackRequestDto.getMessage());
    }
} 