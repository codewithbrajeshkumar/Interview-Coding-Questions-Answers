package solid_principle.liskov_substitution_principle;

public class WhatsApp extends SocialMedia{

    @Override
    public void chatWithFriends() {

    }

    @Override
    public void publishPost() {
    //Not applicable
    }

    @Override
    public void sendPhotoAndVideo() {

    }

    @Override
    public void groupVideoCall(String... user) {

    }
}
