using ApiProject.Entity;
using Microsoft.AspNetCore.Mvc;

namespace ApiProject.Controllers
{
    [Route("api/[controller]")]
    [ApiController]
    public class FirstController : Controller
    {
        [HttpGet]
        public string myFirstMethod(string order)
        {
            Mobile obj = new Mobile();
            obj.order = order;
            return obj.brands();
            
        }
    }
}
