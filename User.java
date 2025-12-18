package uppgift1;
import java.util.ArrayList;

public class User {
    private final int id;
    private final String userName;
    private String displayName;
    private String password;
    private ArrayList<Blog> blogs;

    public User(int id, String userName, String displayName, String password){
        this.id = id;
        this.userName = userName;
        setDisplayName(displayName);
        setPassword(password);
        this.blogs=new ArrayList<>();
    }

    public int getId() {
        return id;
    }
    public String getUserName() {
        return userName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName.toUpperCase();
    }

    public void setPassword(String password){
        if(password==null || password.length()<8){
            throw new IllegalArgumentException("Password must be at least 8 characters");
        }
        this.password = password;

    }

    public boolean iscorrectpassword(String password){
       return this.password.equals(password);
    }


    public ArrayList<Blog> getBlogs() {
        return new ArrayList<>(blogs);
    }

    void addBlog(Blog blog){
        for(Blog blogar:blogs){
            if(blogar.equals(blog)){
                throw new IllegalArgumentException("Blog already exists");
            }
        }
        blogs.add(blog);
    }

    @Override
    public String toString(){
        return "name: "+userName+", id:"+id+", displayName: "+displayName;
    }
}
