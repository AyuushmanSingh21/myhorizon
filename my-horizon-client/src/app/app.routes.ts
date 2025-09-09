import { Routes } from '@angular/router';
import { Login } from './login/login';
import { Dashboard } from './layout/dashboard/dashboard';
import { Layout } from './layout/layout';
import { Centers } from './layout/centers/centers';
import { AddCenter } from './layout/centers/add-center/add-center';
import { Exploreskill } from './layout/exploreskill/exploreskill';
import { AddSkill } from './layout/exploreskill/add-skill/add-skill';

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
      {
        path: 'centers',
        component: Centers
      },
      {
        path: 'centers/add-center',
        component: AddCenter
      },
      {
        path: 'skills',
        component: Exploreskill
      },
      {
        path: "skills/add-skill",
        component: AddSkill
      }
    ]
  },
  {
    path: '**',
    redirectTo: 'login'
  }

];
