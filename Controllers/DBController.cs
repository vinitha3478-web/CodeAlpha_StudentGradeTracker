using Microsoft.AspNetCore.Mvc;
using System.Data;
using Microsoft.Data.SqlClient;

namespace ApiProject.Controllers
{
    public class DBController : Controller
    {
     
        [HttpGet]
        [Route("api/DB/Employe1proc")]
       
        public string Employe1proc()
        {
            //DataTable dt = new DataTable();
            SqlConnection con = new SqlConnection(
         "Data Source=.\\SQLEXPRESS;" +
         "Initial Catalog=master;" +
         "Integrated Security=True;" +
         "TrustServerCertificate=True" 
     );

            SqlCommand cmd = new SqlCommand("Employe1proc", con);
            cmd.CommandType = CommandType.StoredProcedure;

            
            cmd.Parameters.AddWithValue("@id", 6);
            cmd.Parameters.AddWithValue("@name", "kumar");
            cmd.Parameters.AddWithValue("@age", 30);

           
            con.Open();
            cmd.ExecuteNonQuery();
            con.Close();

            return "Data Inserted Successfully!";
        }
    }
}