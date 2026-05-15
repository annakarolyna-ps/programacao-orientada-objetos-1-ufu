package spriteframework;

import java.util.LinkedList;

public class BadnessBoxSprite extends BadSprite {
    protected LinkedList<BadSprite> badnesses = new LinkedList<>();

    public void add(BadSprite b) {
        badnesses.add(b);
    }

    public LinkedList<BadSprite> getBadnesses() {
        return badnesses;
    }
}