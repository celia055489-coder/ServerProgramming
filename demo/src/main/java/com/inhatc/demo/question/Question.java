package com.inhatc.demo.question;

import java.time.LocalDateTime;
//import java.util.ArrayList;
import java.util.List;

import com.inhatc.demo.answer.Answer;
import com.inhatc.demo.user.User;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
//import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Question {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(length = 100)
	private String subject;
	
	@Column(columnDefinition = "TEXT")
	private String content;
	
	private LocalDateTime createDate;
	
//	@ManyToOne(cascade = CascadeType.REMOVE)
//	private List<Answer> answers = new ArrayList<>();
	@OneToMany(mappedBy = "question", cascade = CascadeType.REMOVE)
	private List<Answer> answers;
	
	@ManyToOne
	private User author;
	
	private LocalDateTime modifyDate;
}
