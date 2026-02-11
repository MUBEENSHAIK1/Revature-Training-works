package com.example.demo.dto;

public class EmployeeCreateRequest {
	 private String name;
	    private String email;
	    private ProfileDto profile;
	    
	    
	    public static class ProfileDto {
	        private String phone;
	        private String address;
	        
	      //getters setters
	        
			public String getPhone() {
				return phone;
			}
			public void setPhone(String phone) {
				this.phone = phone;
			}
			public String getAddress() {
				return address;
			}
			public void setAddress(String address) {
				this.address = address;
			}
	        }


	  //getters setters 
	    
		public String getName() {
			return name;
		}


		public void setName(String name) {
			this.name = name;
		}


		public String getEmail() {
			return email;
		}


		public void setEmail(String email) {
			this.email = email;
		}


		public ProfileDto getProfile() {
			return profile;
		}


		public void setProfile(ProfileDto profile) {
			this.profile = profile;
		}

	    
	    
	    
		    
}



/* Because:

Controller should NOT take Entity directly

DTO is used to accept request data from UI/Postman

👉 Human explanation:

“DTO is a safe box. Client data comes inside this, not directly into Entity.”*/