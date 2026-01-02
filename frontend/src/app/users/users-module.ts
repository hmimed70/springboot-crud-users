import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { CommonModule } from '@angular/common';

// Import standalone components
import { UserListComponent } from './user-list/user-list';
import { UserFormComponent } from './user-form/user-form';
import { UserDetailComponent } from './user-detail/user-detail';

// 👇 Define child routes for this module
const routes: Routes = [
  { path: '', component: UserListComponent },        // /users → list
  { path: 'new', component: UserFormComponent },     // /users/new → create form,
  { path: ':id', component: UserDetailComponent }    // /users/:id → user detail
];

@NgModule({
  imports: [
    CommonModule,
    RouterModule.forChild(routes), // ✅ register child routes
    UserListComponent,
    UserFormComponent,
    UserDetailComponent
  ]
})
export class UsersModule {}
