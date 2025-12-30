package hh.inpt.smet.user.dto;

public class UserDTO {

    public static class PostInput {
        private String email;
        private String fullName;
        private String hidden;
        
        // Constructors
        public PostInput() {}
        
        public PostInput(String email, String fullName, String hidden) {
            this.email = email;
            this.fullName = fullName;
            this.hidden = hidden;
        }
        
        // Builder
        public static Builder builder() {
            return new Builder();
        }
        
        public static class Builder {
            private String email;
            private String fullName;
            private String hidden;
            
            public Builder email(String email) {
                this.email = email;
                return this;
            }
            
            public Builder fullName(String fullName) {
                this.fullName = fullName;
                return this;
            }
            
            public Builder hidden(String hidden) {
                this.hidden = hidden;
                return this;
            }
            
            public PostInput build() {
                return new PostInput(email, fullName, hidden);
            }
        }
        
        // Getters and Setters
        public String getEmail() {
            return email;
        }
        
        public void setEmail(String email) {
            this.email = email;
        }
        
        public String getFullName() {
            return fullName;
        }
        
        public void setFullName(String fullName) {
            this.fullName = fullName;
        }
        
        public String getHidden() {
            return hidden;
        }
        
        public void setHidden(String hidden) {
            this.hidden = hidden;
        }
    }
    
    public static class PostOutput {
        private Long id;
        private String email;
        private String fullName;
        
        // Constructors
        public PostOutput() {}
        
        public PostOutput(Long id, String email, String fullName) {
            this.id = id;
            this.email = email;
            this.fullName = fullName;
        }
        
        // Builder
        public static Builder builder() {
            return new Builder();
        }
        
        public static class Builder {
            private Long id;
            private String email;
            private String fullName;
            
            public Builder id(Long id) {
                this.id = id;
                return this;
            }
            
            public Builder email(String email) {
                this.email = email;
                return this;
            }
            
            public Builder fullName(String fullName) {
                this.fullName = fullName;
                return this;
            }
            
            public PostOutput build() {
                return new PostOutput(id, email, fullName);
            }
        }
        
        // Getters and Setters
        public Long getId() {
            return id;
        }
        
        public void setId(Long id) {
            this.id = id;
        }
        
        public String getEmail() {
            return email;
        }
        
        public void setEmail(String email) {
            this.email = email;
        }
        
        public String getFullName() {
            return fullName;
        }
        
        public void setFullName(String fullName) {
            this.fullName = fullName;
        }
    }
}