package linkedstack;

import java.util.function.Predicate;

/**
 * A predicate that tests if a string starts with a specified character.
 */
public class StringStartsWith implements Predicate<String> {

    private final char t;

    public StringStartsWith(char t){
        this.t = t;
    }

    public boolean test(String u){
        if (!u.isEmpty() && u.charAt(0) == t){
            return true;
        } else {
            return false;
        }
    }
}