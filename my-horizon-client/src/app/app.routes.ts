import { Routes } from '@angular/router';
import { Login } from './login/login';
import { Dashboard } from './layout/dashboard/dashboard';
import { Layout } from './layout/layout';

export const routes: Routes = [
{
    path: '',
    redirectTo: 'login',
    pathMatch: 'full'
  },
  {
    path: 'login',
    component: Login
  },
  {
    path: '',
    component: Layout,
    children: [
      { path: 'dashboard', component: Dashboard },
    ]
  },
  {
    path: '**',
    redirectTo: 'login'
  }

];
