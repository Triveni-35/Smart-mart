import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from 'src/app/services/auth.service';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent implements OnInit {

  loginForm: FormGroup;
  errorMessage: string = '';
  isLoading: boolean = false; 

  constructor(private fb: FormBuilder, private authService: AuthService, private router: Router) { }

  onSubmit(): void {
    this.errorMessage = '';
    if(this.loginForm.valid){
      this.isLoading=true; 
      this.authService.login(this.loginForm.value).subscribe(
        result => {
          localStorage.setItem('userId', result.userId);
          localStorage.setItem('username', result.username);
          localStorage.setItem('userRole', result.userRole);
          localStorage.setItem('token', result.token);
          if(localStorage.getItem('userRole') == 'ADMIN')
               this.router.navigate(['/admin']);
          else if(localStorage.getItem('userRole') == 'USER')
               this.router.navigate(['/user']);
          else
              this.router.navigate(['/home'])
        },
        errors => {
          this.errorMessage = errors?.error?.error;
          console.log(this.errorMessage);
          this.isLoading=false;
        }
      );
    }
  }

  ngOnInit(): void {
    this.loginForm = this.fb.group({
      username: ['', [Validators.required]],
      password: ['', [Validators.required, Validators.minLength(6)]]
    });
  }

}
