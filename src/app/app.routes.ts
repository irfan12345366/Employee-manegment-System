import { Routes } from '@angular/router';
import { Home } from './home/home';
import { RegisterEmployee } from './register-employee/register-employee';
import { EmployeeList } from './employee-list/employee-list';
import { UpdateEmployee } from './update-employee/update-employee';

export const routes: Routes = [
    {
        path:'',
        component:Home
    },
    {
        path:'register-employee',
        component:RegisterEmployee
    },
    {
        path:'employees',
        component:EmployeeList
    },
    {
        path:'update/:id',
        component:UpdateEmployee
    }
];
