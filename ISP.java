

    interface Callable {
        void makeCall();
    }

    interface SMSable {
        void sendSMS();
    }

    interface VideoCallable {
        void videoCall();
    }

    class BasicPhone implements Callable {

        @Override
        public void makeCall() {
            System.out.println("Making a call...");
        }
    }

    class SmartPhone implements Callable, SMSable, VideoCallable {

        @Override
        public void makeCall() {
            System.out.println("Making a call...");
        }

        @Override
        public void sendSMS() {
            System.out.println("Sending SMS...");
        }

        @Override
        public void videoCall() {
            System.out.println("Starting video call...");
        }
    }
    public class ISP {
        public static void main(String[] args) {

            Callable phone = new BasicPhone();
            phone.makeCall();

            SmartPhone smartPhone = new SmartPhone();
            smartPhone.makeCall();
            smartPhone.sendSMS();
            smartPhone.videoCall();
        }
    }

