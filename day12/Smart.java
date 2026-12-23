class Smart {
    void camera() {
        System.out.println("taking photo");
    }
    void music() {
        System.out.println("playing music");
    }
    void whatsapp() {
        System.out.println("sending message");
    }
    void youtube() {
        System.out.println("playing video");
    }
    public static void main(String[] args) {
        Smart s = new Smart();
        s.camera();
        s.music();
        s.whatsapp();
        s.youtube();
    }
}