public static void main(String[] args) {

    YouTubeChannel channel = new YouTubeChannel();

    Observer s1 = new Subscriber("Егор");
    Observer s2 = new Subscriber("Анна");
    Observer s3 = new Subscriber("Іван");

    channel.addObserver(s1);
    channel.addObserver(s2);
    channel.addObserver(s3);

    channel.uploadVideo("Патерн Спостерігач у Java");
}
