package com.cdac.entities;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/*
 * ORM
 * Table --> Class (POJO)
 * Coloumns --> properties (non static data members)
 * Rows --> POJS's (instances)
 * 
 * with these columns id(PK) , created_on : date , 
 * last_updated : datetime first name , last name, email 
 * ,password , dob:date ,phone role:enum,reg_amount :int
 */
//lombok annotations
@NoArgsConstructor
//@AllArgsConstructor - parameterized constructor - with all fields
@Getter // all getters
@Setter //all setters
@ToString(exclude = "password")
@Entity //mandatory JPA annotation , to declare entity class 
@Table(name="users")//declares table name
public class User {
	@Id //to add PK constraint
	/*
	 * For automatic ID generation
	 * - @GeneratedValue
	 * - Uses default ID generation strategy - AUTO (typically for MySQL - creates another table sequence | hibernate_sequence & gets ids from it.)
	 * MySQL - auto increment
	 * @GeneratedValue(strategy=GenerationType.IDENTITY)
	 */
	@GeneratedValue(strategy = GenerationType.IDENTITY) //adds auto_increment
	@Column(name="user_id")//column name
	private Long userId;
	@CreationTimestamp //hibernate annotation to auto generate date | time | datetime - to specify when was the entity created (i.e rec inserted)
	@Column(name="created_on")
	private LocalDate createdOn;
	@UpdateTimestamp //hibernate annotation to auto generate date | time | datetime - to specify when was the entity last updated (i.e rec updated)
	@Column(name="last_updated")
	private LocalDateTime lastUpdated;
	@Column(name="full_name",nullable=false,length =100)//NOT NULL , varchar(100)
	private String fullName;
	@Column(length = 100,unique = true,nullable = false)//UNIQUE constraint
	private String email;
	@Column(length = 300,nullable = false)
	private String password;
	private LocalDate dob;
	@Column(length = 20,unique = true,nullable = false)
	private String phone;
	@Enumerated(EnumType.STRING) //col type - enum | varchar
	@Column(nullable = false)
	private UserRole role;
	@Column(name="reg_amount",nullable = false)
	private Integer regAmount;
	public User(String fullName, String email, String password, LocalDate dob, String phone, UserRole role,
			Integer regAmount) {
		super();
		this.fullName = fullName;
		this.email = email;
		this.password = password;
		this.dob = dob;
		this.phone = phone;
		this.role = role;
		this.regAmount = regAmount;
	}
	
	
	
	
}

	
	

