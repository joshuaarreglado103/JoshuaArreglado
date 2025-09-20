using InterfaceDemo.Interfaces;

namespace InterfaceDemo.Classes
{
    public class Ship : Ivehicle
    {
        private string ShipName;

        public Ship(string Name)
        {
            this.ShipName = Name;
        }

        public void Start()
        {
            Console.WriteLine(this.ShipName + " is starting");
        }

        public void Driving()
        {
            Console.WriteLine(this.ShipName + " is sailing");
        }

        public void Stopping()
        {
            Console.WriteLine(this.ShipName + " is docking");
        }


    }
}