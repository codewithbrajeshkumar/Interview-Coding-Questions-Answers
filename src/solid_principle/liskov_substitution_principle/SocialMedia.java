package solid_principle.liskov_substitution_principle;

public abstract class SocialMedia {

    //@supports whatsApp , Facebook, Instagram
    public abstract void chatWithFriends();

    //@supports whatsApp , Facebook, Instagram
    public abstract void publishPost();

    //@supports whatsApp , Facebook, Instagram
    public abstract void sendPhotoAndVideo();

    //@supports whatsApp , Facebook,   //Not_Support-> Instagram
    public abstract void groupVideoCall(String... user);

}
