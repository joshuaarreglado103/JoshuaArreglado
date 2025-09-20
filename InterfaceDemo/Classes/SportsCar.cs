using InterfaceDemo.Interfaces;

namespace InterfaceDemo.Classes
{
    public class SportsCar : Ivehicle
    {
        private string CarName;

        public SportsCar(string Name)
        {
            this.CarName = Name;
        }

        public void Start()
        {
            Console.WriteLine(this.CarName + " is starting.");
        }

        public void Driving()
        {
            Console.WriteLine(this.CarName + " is driving");
        }

        public void Stopping()
        {
            Console.WriteLine(this.CarName + " is stopping");
        }


    }
}