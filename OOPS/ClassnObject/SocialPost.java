public class SocialPost {
    String username;
    String content;
    int likes;

    SocialPost(String username, String content) {
        this.username = username;
        this.content = content;
    }

    SocialPost(String username, String content, int likes) {
        this.username = username;
        this.content = content;
        this.likes = likes;
    }

    void showPost()
    {
        System.out.println("Username:"+username+" "+"Content:"+content+" "+"Likes:"+likes);
    }

    public static void main(String[] args) {
        SocialPost post1 = new SocialPost("Aditya","Reel");
        SocialPost post2 = new SocialPost("Pournima", "FitCheck Reel", 1000);

        post1.showPost();
        post2.showPost();
    }
}
