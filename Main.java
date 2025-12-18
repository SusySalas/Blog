package uppgift1;

public class Main {
    public static void main(String[] args) {
        User user=new User(1,"susy","supe","dehjeh12ju");
        System.out.println(user.toString());

        Blog blog=new Blog("housework","wellcome",user);
        System.out.println(blog.toString());
        blog.addtext("to my blog");
        System.out.println(blog.toString());
        System.out.println(blog.getText());

    }
}