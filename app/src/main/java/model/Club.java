package boatclub.model;

import java.util.ArrayList;

public class Club {
      private ArrayList<Member> members = new ArrayList<Member>();

      public Iterable<Member> getMembers() {
            return members;
      }

      public void addMember(String name, String email) {
            if (!isUniqueEmail(email)) {
                  throw new IllegalArgumentException("Email must be unique.");
            }

            members.add(new Member(getUniqueID(), name, email));
      }

      private boolean isUniqueEmail(String email) {            
            for (Member member : members) {
                  if (member.getEmail().equalsIgnoreCase(email)) {
                        return false;
                  }
            }

            return true;
      }

      private String getUniqueID() {
            String ID;
            boolean IDTaken = false;
            do {
                  // Create a random alphanumeric string of length 6.
                  StringBuilder sb = new StringBuilder();
                  for (int i = 0; i < 6; i++) {
                        int rand = (int) (Math.random() * 36);
                        char c = (rand < 10) ? (char) ('0' + rand) : (char) ('a' + rand - 10);
                        sb.append(c);
                  }

                  // Append the alphanumeric ID.
                  ID = sb.toString();

                  // Check if the ID is taken.
                  for (Member member : members) {
                        if (member.getID().equals(ID)) {
                              IDTaken = true;
                              break;
                        }
                  }
            // If the ID is taken, generate a new one.
            } while (IDTaken);
            return ID;
      }
}
