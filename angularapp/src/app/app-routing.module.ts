import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AdminviewordersComponent } from './components/adminvieworders/adminvieworders.component';
import { UserviewproductComponent } from './components/userviewproduct/userviewproduct.component';
import { UserviewordersComponent } from './components/uservieworders/uservieworders.component';
import { AdminviewproductComponent } from './components/adminviewproduct/adminviewproduct.component';
import { AdminaddproductComponent } from './components/adminaddproduct/adminaddproduct.component';
import { AdminviewfeedbackComponent } from './components/adminviewfeedback/adminviewfeedback.component';
import { UserviewfeedbackComponent } from './components/userviewfeedback/userviewfeedback.component';
import { UseraddfeedbackComponent } from './components/useraddfeedback/useraddfeedback.component';
import { AdminviewuserdetailsComponent } from './components/adminviewuserdetails/adminviewuserdetails.component';
import { HomeComponent } from './components/home/home.component';
import { ErrorComponent } from './components/error/error.component';
import { RegistrationComponent } from './components/registration/registration.component';
import { LoginComponent } from './components/login/login.component';
import { AdminnavbarComponent } from './components/adminnavbar/adminnavbar.component';
import { UsernavbarComponent } from './components/usernavbar/usernavbar.component';
import { UseraddcartComponent } from './components/useraddcart/useraddcart.component';
import { AboutUsComponent } from './components/about-us/about-us.component';
import { AdminAuthGuard } from './authguards/admin-auth.guard';
import { UserAuthGuard } from './authguards/user-auth.guard';

const routes: Routes = [
  { path: '', redirectTo: 'home', pathMatch: 'full' },
  { path: 'home', component: HomeComponent },
  { path: 'login', component: LoginComponent },
  { path: 'register', component: RegistrationComponent },
  { path: 'about-us', component: AboutUsComponent },

  {
    path: 'admin', component: AdminnavbarComponent,
    canActivate: [AdminAuthGuard],
    canActivateChild: [AdminAuthGuard],
    children: [
      { path: '', redirectTo: 'products', pathMatch: 'full' },
      { path: 'orders', component: AdminviewordersComponent },
      { path: 'products', component: AdminviewproductComponent },
      { path: 'addProduct', component: AdminaddproductComponent },
      { path: 'feedbacks', component: AdminviewfeedbackComponent },
      { path: 'requested-users', component: AdminviewuserdetailsComponent }
    ]
  },

  {
    path: "user", component: UsernavbarComponent,
    canActivate: [UserAuthGuard],
    canActivateChild: [UserAuthGuard],
    children: [
      { path: '', redirectTo: 'products', pathMatch: 'full' },
      { path: 'orders', component: UserviewordersComponent },
      { path: 'feedbacks', component: UserviewfeedbackComponent },
      { path: "add-feedback", component: UseraddfeedbackComponent },
      { path: "user-add-cart", component: UseraddcartComponent },
      { path: 'products', component: UserviewproductComponent }
    ]
  },
  { path: 'error', component: ErrorComponent },
  { path: '**', redirectTo: '/error', pathMatch: 'full' }
]

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
