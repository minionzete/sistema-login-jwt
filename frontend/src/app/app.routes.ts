import { Routes, CanActivateFn } from '@angular/router';

const authGuard: CanActivateFn = () => {
  return !!localStorage.getItem('token');
};

export const routes: Routes = [
  {
    path: 'usuarios',
    canActivate: [authGuard],
    redirectTo: ''
  }
];
