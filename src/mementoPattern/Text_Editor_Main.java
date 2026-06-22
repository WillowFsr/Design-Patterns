package mementoPattern;
public class Text_Editor_Main {
	public static void main(String[] args) {
        Text_Editor editor = new Text_Editor();
        Caretaker_History caretaker = new Caretaker_History(); //History / StateMgmt

        editor.write("A");
        caretaker.saveState(editor);

        editor.write("B");
        caretaker.saveState(editor);
        //Problem - > Undo the last write!
        editor.write("C");
        caretaker.saveState(editor);

        //CareTaker Undo
        caretaker.undo(editor);

        System.out.println(editor.getContent());
    }
}
