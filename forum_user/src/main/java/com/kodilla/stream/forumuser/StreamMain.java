package com.kodilla.stream.forumuser;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamMain {
    public static void main(String[] args) {
        Forum forum = new Forum();
        Map<Integer, ForumUser> resultMap = forum.getListOfUser().stream()
                .filter(user -> user.getBirthDay().getYear() >20)
                .filter(user -> user.getNumberOfPosts() >= 1)
                .collect(Collectors.toMap(ForumUser::getIdentifier,
                        user -> user
                ));
        resultMap.entrySet().forEach(entry ->
                System.out.println(entry.getKey() + ": " + entry.getValue()));
    }

}
