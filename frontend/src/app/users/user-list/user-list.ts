import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';        // ✅ Needed for *ngFor, *ngIf
import { RouterModule } from '@angular/router';        // ✅ Needed for routerLink
import { UsersService, User } from '../users.service';

@Component({
  selector: 'app-user-list',
  //standalone: true,                                     // ✅ Standalone component
  imports: [CommonModule, RouterModule],                // ✅ Import dependencies
  templateUrl: `./user-list.html`
})
export class UserListComponent implements OnInit {
  users: User[] = [];

  constructor(private userService: UsersService) {}

  ngOnInit() {
    this.loadUsers();
  }
confirmDelete(userId: number) {
  if (confirm('Are you sure you want to delete this user?')) {
    this.deleteUser(userId);
  }
}

  loadUsers() {
    this.userService.getAll().subscribe(data => (this.users = data));
  }

  deleteUser(id: number) {
    this.userService.delete(id).subscribe(() => this.loadUsers());
  }
}
