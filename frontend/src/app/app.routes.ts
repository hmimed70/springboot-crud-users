import { Routes } from '@angular/router';
import { LoginComponent } from './auth/login/login';
import { UserDetailComponent } from './users/user-detail/user-detail';
import { RoleGuard } from './core/role.guard';
import { Profile } from './profile/profile';

export const routes: Routes = [
  { path: 'login', component: LoginComponent },

  // Admin-only route
  {
    path: 'users',
    loadChildren: () => import('./users/users-module').then(m => m.UsersModule),
    canActivate: [RoleGuard],
    data: { role: 'ADMIN' }
  },

  // User profile route
  {
    path: 'profile',
    component: Profile,
    canActivate: [RoleGuard],
    data: { role: ['USER', 'ADMIN'] } // match your user role exactly
  },

  { path: '', redirectTo: 'login', pathMatch: 'full' },
  { path: '**', redirectTo: 'login' }
];
