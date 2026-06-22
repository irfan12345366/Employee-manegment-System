import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

@Injectable({
  providedIn:'root',
})
export class EmployeeService {
  private URL = "http://localhost:8080/employee"
  constructor(private http:HttpClient){

  }
  saveEmployee(data:FormData){
    return this.http.post(this.URL +'/save',data)
  }
  getAllEmployees(page:number,size:number){
    return this.http.get(this.URL +`/all?page=${page}&size=${size}`)
  }
  getById(id:number){
    return this.http.get(this.URL+'/'+id)
  }
  updateEmployee(id:number,data:FormData){
    return this.http.put(this.URL+'/update/'+id , data)
  }
}
