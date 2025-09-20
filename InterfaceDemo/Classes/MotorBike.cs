using InterfaceDemo.Interfaces;

namespace InterfaceDemo.Classes
{
    public class MotorBike : Ivehicle
    {
        private string BikeName;

        public MotorBike(string Name)
        {
            this.BikeName = Name;
        }

        public void Start()
        {
            Console.WriteLine(this.BikeName + " is starting.");
        }

        public void Driving()
        {
            Console.WriteLine(this.BikeName + " is driving");
        }

        public void Stopping()
        {
            Console.WriteLine(this.BikeName + " is stopping");
        }


    }
}