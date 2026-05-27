namespace ApiProject.Entity
{
    public class Mobile
    {
        //variable declare
        public string Brand;
        public string Model;

        //properties
        public string Price { get; set; }
        public string Color { get; set; }


        public string order { get; set; }

        //method
        public string brands()
        {
            return " launched"+this.order;
        }
       


    }
}
