import { ChangeDetectorRef, Component } from '@angular/core';
import { EmployeeList } from '../employee-list/employee-list';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { Navbar } from '../navbar/navbar';
import { FormsModule } from '@angular/forms';
import { EmployeeService } from '../employee-service/employee-service';

@Component({
  selector: 'app-update-employee',
  imports: [Navbar,FormsModule,RouterLink],
  templateUrl: './update-employee.html',
  styleUrl: './update-employee.css',
})
export class UpdateEmployee {
  id:any
  employee:any ={}
  image!:File
 constructor(private employeeService:EmployeeService,private route:ActivatedRoute,private cdr : ChangeDetectorRef,private router:Router)


  
 {
 this.id =  this.route.snapshot.params['id']
 this.loadEmployee()
 
 }
 loadEmployee(){
  this.employeeService.getById(this.id).subscribe(emp=>{
    
    
    this.employee = emp
     this.cdr.detectChanges()
   
  })
 }
 onFileChange(event:any){
   this.image =  event.target.files[0]
  }
 updateEmployee(){
  let formData = new FormData()
  formData.append("name",this.employee.Employee.name)
   formData.append("dob",this.employee.Employee.dob)
    formData.append("mobileNo",this.employee.Employee.mobileNo)
     formData.append("address",this.employee.Employee.address)
      formData.append("email",this.employee.Employee.email)
       formData.append("dep",this.employee.Employee.dep)
        formData.append("gender",this.employee.Employee.gender)
         formData.append("file",this.image)
        this.employeeService.updateEmployee(this.id,formData).subscribe(res=>{
          alert("updated Success...")
          this.router.navigate(['/employees'])
        })
         
  
 }
  }

