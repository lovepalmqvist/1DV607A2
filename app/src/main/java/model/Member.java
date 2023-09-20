package boatclub.model;

public class Member {
      private String id;
      private String name;
      private String email;

      public Member(String id, String name, String email) {
            // Must be unique.
            this.id = id;
            setName(name);
            setEmail(email);
      }

      public String getID() {
            return id;
      }

      public String getName() {
            return name;
      }

      public String getEmail() {
            return email;
      }

      private void setName(String name) {
            if (!(name instanceof String)) {
                  throw new IllegalArgumentException("Name must be a string.");
            }

            if (name.length() < 2) {
                  throw new IllegalArgumentException("Name must be at least 2 characters long.");
            }

            if (name.length() > 100) {
                  throw new IllegalArgumentException("Name must be at most 20 characters long.");
            }
            
            this.name = name;
      }

      private void setEmail(String email) {
            if (!(email instanceof String)) {
                  throw new IllegalArgumentException("Email must be a string.");
            }

            if (email.length() < 2) {
                  throw new IllegalArgumentException("Email must be at least 2 characters long.");
            }

            if (email.length() > 100) {
                  throw new IllegalArgumentException("Email must be at most 100 characters long.");
            }

            if (!email.contains("@")) {
                  throw new IllegalArgumentException("Email must contain @.");
            }

            // Convert email to lowercase.
            this.email = email.toLowerCase();
      }
}
