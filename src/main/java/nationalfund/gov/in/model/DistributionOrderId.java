package nationalfund.gov.in.model;

import java.sql.Date;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="distribution_orderid")

public class DistributionOrderId {

		@Id
		@GeneratedValue(strategy=GenerationType.IDENTITY)
		@Column(name="id")
		public Long distorderId;

		@Column(name="special_school_id")
		private Long specialschoolId;
		
		 @ManyToOne(fetch = FetchType.LAZY)
		    @JoinColumn(name = "student_id")
		    private StudentMaster studentId;
	
		@Column(name="created_at")
		private LocalDate createdAt;

		@Column(name="updated_at")
		private Date updatedAt;
		
		@ManyToOne
	    private StudentMaster studentMaster;
		
		public Long getSpecialschoolId() {
			return specialschoolId;
		}

		public void setSpecialschoolId(Long specialschoolId) {
			this.specialschoolId = specialschoolId;
		}


		public LocalDate getCreatedAt() {
			return createdAt;
		}

		public void setCreatedAt(LocalDate localDate) {
			this.createdAt = localDate;
		}

		public Date getUpdatedAt() {
			return updatedAt;
		}

		public void setUpdatedAt(Date updatedAt) {
			this.updatedAt = updatedAt;
		}

		public Long getDistorderId() {
			return distorderId;
		}

		public void setDistorderId(Long distorderId) {
			this.distorderId = distorderId;
		}
		public StudentMaster getStudentMaster() {
			return studentMaster;
		}

		public void setStudentMaster(StudentMaster studentMaster) {
			this.studentMaster = studentMaster;
		}
		

}
