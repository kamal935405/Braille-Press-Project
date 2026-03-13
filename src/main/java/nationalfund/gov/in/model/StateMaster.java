package nationalfund.gov.in.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "states_master")
public class StateMaster {

		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		@Column(name = "id")
		private Long stateId;

		@Column(name = "lgd_code")
		private Long lgdCodeState;

		@Column(name = "states_name")
		private String 	statesName;

		public Long getStateId() {
			return stateId;
		}

		public void setStateId(Long stateId) {
			this.stateId = stateId;
		}

		public Long getLgdCodeState() {
			return lgdCodeState;
		}

		public void setLgdCodeState(Long lgdCodeState) {
			this.lgdCodeState = lgdCodeState;
		}

		public String getStatesName() {
			return statesName;
		}

		public void setStatesName(String statesName) {
			this.statesName = statesName;
		}


//		@Override
//		public String toString() {
//			return "StateMaster [stateId=" + stateId + ", stateCodeLgd=" + stateCodeLgd + ", stateName=" + stateName + "]";
//		}
}
