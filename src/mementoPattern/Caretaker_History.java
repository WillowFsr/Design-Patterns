package mementoPattern;

import java.util.Stack;
// O objetivo desta classe é gerir os mementos(snapshots de estados do TextEditor)
public class Caretaker_History {
	private final Stack<Editor_Memento> history = new Stack<>();

    public void saveState(Text_Editor editor){
        history.push(editor.save());
    }
    public void undo(Text_Editor editor){
        if(!history.empty()){
          history.pop();
          editor.restore(history.peek());
        }
    }
}
