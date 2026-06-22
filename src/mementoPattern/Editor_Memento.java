package mementoPattern;

public class Editor_Memento {
	// uma string padrão para guardar o conteúdo do texto
	private String content;


    public Editor_Memento(String content) {
        this.content = content;
    }

    public String getContent(){
        return content;
    }
	
}
