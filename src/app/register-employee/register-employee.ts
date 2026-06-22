import { Component } from '@angular/core';
import { Navbar } from '../navbar/navbar';
import { FormsModule } from '@angular/forms';
import { EmployeeService } from '../employee-service/employee-service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-register-employee',
  imports: [Navbar,FormsModule],
  templateUrl: './register-employee.html',
  styleUrl: './register-employee.css',
})
export class RegisterEmployee {
  image! : File
  employee:any={}
  onFileChange(event:any){
   this.image =  event.target.files[0]
  }

  constructor(private employeeService:EmployeeService,private router:Router){}
  saveEmployee(){
    let formData = new FormData()
     formData.append("name",this.employee.name)
      formData.append("dep",this.employee.dep)
       formData.append("dob",this.employee.dob)
        formData.append("gender",this.employee.gender)
         formData.append("address",this.employee.address)
          formData.append("email",this.employee.email)
           formData.append("mobileNo",this.employee.mobileNo)
            formData.append("file",this.image)
            this.employeeService.saveEmployee(formData).subscribe({
              next:(res:any)=>{
                alert(res.message);
                this.router.navigate(['/employees'])
                console.log(res);
              },
              error:(err)=>{
                console.log(err);
                alert(err.error.message);
              }

              
            });
  }
}
