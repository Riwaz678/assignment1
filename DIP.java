

    interface Switchable {
        void turnOn();
        void turnOff();
    }

    class Bulb implements Switchable {

        @Override
        public void turnOn() {
            System.out.println("Bulb is ON");
        }

        @Override
        public void turnOff() {
            System.out.println("Bulb is OFF");
        }
    }

    class Fan implements Switchable {

        @Override
        public void turnOn() {
            System.out.println("Fan is ON");
        }

        @Override
        public void turnOff() {
            System.out.println("Fan is OFF");
        }
    }

    class Switch {

        private Switchable device;

        public Switch(Switchable device) {
            this.device = device;
        }

        public void operate() {
            device.turnOn();
        }
    }

    public class DIP {

        public static void main(String[] args) {

            Switch bulbSwitch = new Switch(new Bulb());
            bulbSwitch.operate();

            Switch fanSwitch = new Switch(new Fan());
            fanSwitch.operate();
        }
    }

