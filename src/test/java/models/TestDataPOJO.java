package models;

public class TestDataPOJO {
    private Posts posts;
    private Users users;

    public Posts getPosts() {
        return posts;
    }

    public void setPosts(Posts posts) {
        this.posts = posts;
    }

    public Users getUsers() {
        return users;
    }

    public void setUsers(Users users) {
        this.users = users;
    }

    public static class Posts {
        private PostPOJO createPost;
        private PostPOJO updatePost;
        private PostPOJO patchPost;

        public PostPOJO getCreatePost() {
            return createPost;
        }

        public PostPOJO getUpdatePost() {
            return updatePost;
        }

        public PostPOJO getPatchPost() {
            return patchPost;
        }

        public void setCreatePost(PostPOJO createPost) {
            this.createPost = createPost;
        }

        public void setUpdatePost(PostPOJO updatePost) {
            this.updatePost = updatePost;
        }

        public void setPatchPost(PostPOJO patchPost) {
            this.patchPost = patchPost;
        }
    }

    public static class Users {
        private int validUserId;

        public int getValidUserId() {
            return validUserId;
        }

        public void setValidUserId(int validUserId) {
            this.validUserId = validUserId;
        }
    }
}
