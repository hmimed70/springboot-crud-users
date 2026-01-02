import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router'; // <-- import this
import { UsersService, User } from '../users/users.service';
import { AuthService } from '../auth/auth.service';

@Component({
  selector: 'app-profile',
  standalone: true,
  imports: [CommonModule, RouterModule], // <-- add RouterModule here
  templateUrl: './profile.html',
  styleUrls: ['./profile.css']
})
export class Profile implements OnInit {
  user: User | null = null;

  constructor(
    private userService: UsersService,
    public authService: AuthService // needed in template
  ) {}

  ngOnInit() {
    this.userService.getme().subscribe(data => {
      this.user = data;
    });
  }
}
