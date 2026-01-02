import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterModule } from '@angular/router';
import { UsersService, User } from '../users.service';

@Component({
  selector: 'app-user-form',
 // standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],   // ✅ Required imports
  templateUrl: `./user-form.html`
})
export class UserFormComponent {
  user: User = { name: '', email: '', password: '', role: 'USER' };

  constructor(private userService: UsersService, private router: Router) {}

  createUser() {
    this.userService.create(this.user).subscribe(() => {
      this.router.navigate(['/users']);   // ✅ Redirect after save
    });
  }
}
