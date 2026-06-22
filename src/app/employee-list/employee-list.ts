import { ChangeDetectorRef, Component } from '@angular/core';
import { Navbar } from '../navbar/navbar';
import { EmployeeService } from '../employee-service/employee-service';
import { Router, RouterLink } from '@angular/router';

@Component({
  selector: 'app-employee-list',
  imports: [Navbar,RouterLink],
  templateUrl: './employee-list.html',
  styleUrl: './employee-list.css',
})
export class EmployeeList {

  employees : any[]=[]
  totalPages = 0
  page =0
  size = 5
  constructor(private employeeService:EmployeeService,private cdr:ChangeDetectorRef,private router:Router){
    this.loadEmployees()
  }

    loadEmployees(){
      this.employeeService.getAllEmployees(this.page,this.size).subscribe((data:any)=>{
       this.employees =  data.content
       console.log(this.employees)
       this.cdr.detectChanges()
       this.totalPages = data.totalPages
      });
    }
    priviousPage(){
      if(this.page>0){
        this.page--
        this.loadEmployees()
      }
    }
    nextPage(){
      if(this.page < this.totalPages-1){
        this.page++
        this.loadEmployees()
      }
    }
gotoUpdatePage(id:any){
  this.router.navigate(['/update',id])
}
  
}
