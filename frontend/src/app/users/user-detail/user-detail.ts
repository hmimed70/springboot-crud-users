import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, RouterModule } from '@angular/router';
import { UsersService, User } from '../users.service';

@Component({
  selector: 'app-user-detail',
  //standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: `./user-detail.html`
})
export class UserDetailComponent implements OnInit {
  user?: User;

  constructor(private route: ActivatedRoute, private userService: UsersService) {}

  ngOnInit() {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    this.userService.getById(id).subscribe(data => (this.user = data));
  }
}
