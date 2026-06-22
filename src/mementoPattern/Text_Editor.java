package mementoPattern;
/* Isso é um editor de texto simples, onde a ideia é o usuário poder fazer e desfazer
 * mudanças internas no objeto, ultilizando a classe Text_Editor como base. E deve 
 * permitir o usuário a reverter o objeto atual a estados anteriores.
 */
public class Text_Editor {
	//uma string padrão para guardar o conteúdo do texto
	private String content;
    public void write(String text){
        this.content = text;
    }
    //Save the current state of editor
    public Editor_Memento save(){
        return new Editor_Memento(content);
    }

    //Restore (Memento->update the state of current content)
    public void restore(Editor_Memento memento){
        content = memento.getContent();
    }

    public String getContent(){
        return content;
    }
	
}
