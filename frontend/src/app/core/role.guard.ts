import { Injectable } from '@angular/core';
import { CanActivate, ActivatedRouteSnapshot, RouterStateSnapshot, UrlTree, Router } from '@angular/router';
import { Observable } from 'rxjs';
import { AuthService } from '../auth/auth.service';

@Injectable({
  providedIn: 'root'
})
export class RoleGuard implements CanActivate {
  constructor(private authService: AuthService, private router: Router) {}

canActivate(next: ActivatedRouteSnapshot, state: RouterStateSnapshot): boolean {
  const requiredRoles = next.data['role']; // can be string or array
  const userRole = this.authService.getRole();

  console.log('Required role(s):', requiredRoles, 'User role:', userRole);

  const hasAccess = this.authService.isLoggedIn() &&
    (Array.isArray(requiredRoles)
      ? requiredRoles.includes(userRole) // check in array
      : userRole === requiredRoles);     // single string case

  if (!hasAccess) {
    this.router.navigate(['/login']);
  }

  return hasAccess;
}


}
