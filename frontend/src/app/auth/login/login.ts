import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { AuthService } from '../auth.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [FormsModule, CommonModule],
  templateUrl: `./login.html`
})
export class LoginComponent {
  username = '';
  password = '';
  errorMessage = '';

  constructor(private auth: AuthService, private router: Router) {}

  onLogin() {
    this.auth.login(this.username, this.password).subscribe({
      next: () => {
              const role = this.auth.getRole(); // get logged-in user role

         if (role === 'ADMIN') {
        this.router.navigate(['/users']);
      } else if (role === 'USER') {
        this.router.navigate(['/profile']);
      }
      },
      error: () => {
        this.errorMessage = 'Invalid email or password';
      }
    });
  }
}
