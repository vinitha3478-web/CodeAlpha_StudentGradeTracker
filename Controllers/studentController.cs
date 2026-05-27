using Microsoft.AspNetCore.Mvc;

namespace FirstApi.Controllers
{
    [Route("api/[controller]")]
    [ApiController]
    public class StudentController : ControllerBase
    {
        [HttpGet]
        public IActionResult GetStudents()
        {
            var students = new[]
            {
                new
                {
                    Id = 1,
                    Name = "vinitha",
                    Department = "CSE"
                },
                new
                {
                    Id = 2,
                    Name = "sam",
                    Department = "mech"
                }
            };

            return Ok(students);
        }
    }
}