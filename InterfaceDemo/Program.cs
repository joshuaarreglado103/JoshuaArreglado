using InterfaceDemo.Classes;
using InterfaceDemo.Interfaces;
namespace InterfaceDemo
{
    public class Program
    {
        public static void Main(String[] args)
        {
            Ivehicle[] ride = new Ivehicle[3];
            ride[0] = new SportsCar("A292 GR Supr 2019");
            ride[1] = new MotorBike("CRF 150CC");
            ride[2] = new Ship("RMS Titanic");

            for (int i = 0; i < 3; i++)
            {
                Console.WriteLine("--------------------------------");
                ride[i].Start();
                ride[i].Driving();
                ride[i].Stopping();
            }
        }
    }
}