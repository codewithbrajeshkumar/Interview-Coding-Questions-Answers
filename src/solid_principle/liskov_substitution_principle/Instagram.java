package solid_principle.liskov_substitution_principle;

public class Instagram extends SocialMedia{
    @Override
    public void chatWithFriends() {

    }

    @Override
    public void publishPost() {

    }

    @Override
    public void sendPhotoAndVideo() {

    }

    @Override
    public void groupVideoCall(String... user) {
        //Not applicable
    }
}
