package uppgift1;
import java.util.Date;

public class Blog {
    private final String title;
    private String text;
    private Date datum;
    private final User user;

    public Blog(String title,String text, User user){
        this.title = title;
        this.text = text;
        this.datum =new Date();
        this.user = user;
        user.addBlog(this);
    }
    public String getTitle() {
        return title;
    }

    public Date getDatum(){
        return (Date) datum.clone();
    }

    public User getUser(){
        return user;
    }
    public String getText(){
        return text;
    }

    public void setText(String text){
        this.text=text;
    }

    public void addtext(String text){
        this.text=this.text+"\n "+text;
        this.datum=new Date();
    }

    @Override
    public String toString(){
        return "Blog [title=" + title + ", datum=" + datum + " ,user=" + user +" ,text: "+text+ "]";
    }





}
