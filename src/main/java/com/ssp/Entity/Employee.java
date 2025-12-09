package com.ssp.Entity;

import io.micrometer.common.lang.NonNull;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Rest_Emp")
@Data
@NoArgsConstructor
public class Employee {
    
	@Id
	@SequenceGenerator(name = "gen1",sequenceName = "emp_seq_rest",initialValue = 100,allocationSize = 1)
	@GeneratedValue(generator = "gen1",strategy = GenerationType.SEQUENCE)
	private Integer id;
	
	@NotBlank(message = "name Can't Be Null")
	@Size(min = 3,max = 20,message = "Name must be 3–20 characters")
	private String name;
	
	@Email(message = "Invalid email format")
	@NotBlank(message = "Email Can't Be Null")
	private String email;
	
	@NotBlank(message = "Department Can't Be Blank")
	private String department;
	
	@NotNull(message = "Salary Cannot Be Null")
//	@Min(value = 1,message = "Salary must be greater than zero")
	@Positive(message = "Salary must be greater than zero")
	private Double salary;
}
