package solid_principle.liskov_substitution_principle.solution;

public class Facebook implements SocialVideoCallManager,PostMediaManager,SocialMedia{
    @Override
    public void publishPost() {

    }

    @Override
    public void chatWithFriends() {

    }

    @Override
    public void sendPhotoAndVideo() {

    }

    @Override
    public void groupVideoCall(String... user) {

    }
}
