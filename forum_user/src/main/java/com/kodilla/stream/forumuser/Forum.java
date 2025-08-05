package com.kodilla.stream.forumuser;

import java.util.ArrayList;
import java.util.List;

public class Forum {
    private List<ForumUser> listOfUser = new ArrayList<>();

    public Forum() {
        listOfUser.add(new ForumUser(154, "Patryk", 'M', 12, 6, 2002, 30));
        listOfUser.add(new ForumUser(155, "Anna", 'F', 23, 8, 1999, 0));
        listOfUser.add(new ForumUser(156, "John", 'M', 5, 3, 1995, 12));
        listOfUser.add(new ForumUser(157, "Monika", 'F', 14, 12, 2000, 20));
        listOfUser.add(new ForumUser(158, "Chris", 'M', 30, 1, 1988, 0));
        listOfUser.add(new ForumUser(159, "Laura", 'F', 9, 7, 1993, 18));
        listOfUser.add(new ForumUser(160, "Daniel", 'M', 1, 11, 2001, 10));
        listOfUser.add(new ForumUser(161, "Julia", 'F', 18, 5, 1996, 25));
        listOfUser.add(new ForumUser(162, "Robert", 'M', 20, 9, 1990, 35));
        listOfUser.add(new ForumUser(163, "Kasia", 'F', 7, 4, 1998, 27));
    }

    public List<ForumUser> getListOfUser() {
        return listOfUser;
    }
}
