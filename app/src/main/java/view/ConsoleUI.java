package boatclub.view;

import boatclub.model.Member;

public class ConsoleUI {
      public void listMembersByName(Member member) {
            System.out.println(member.getName() + " " + member.getEmail());
      }

      public void listMembersByEmail(Member member) {
            System.out.println(member.getEmail() + " " + member.getName());
      }
}
