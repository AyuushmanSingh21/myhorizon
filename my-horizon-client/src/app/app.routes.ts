import { Routes } from '@angular/router';
import { Login } from './auth/components/login/login';
import { Dashboard } from './layout/dashboard/dashboard';
import { Layout } from './layout/layout';
import { Centers } from './layout/centers/centers';
import { AddCenter } from './layout/centers/add-center/add-center';
import { Exploreskill } from './layout/exploreskill/exploreskill';
import { AddSkill } from './layout/exploreskill/add-skill/add-skill';
import { ExploreOrganisation } from './layout/explore-organisation/explore-organisation';
import { AddOrganisation } from './layout/explore-organisation/add-organisation/add-organisation';
import { ForgotPasswordEmail } from './auth/components/forgot-password-email/forgot-password-email';
import { ForgotPasswordOtp } from './auth/components/forgot-password-otp/forgot-password-otp';
import { ResetPassword } from './auth/components/reset-password/reset-password';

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
    path: 'forgot-password',
    component: ForgotPasswordEmail
  },
  {
    path: 'otp',
    component: ForgotPasswordOtp
  },
  {
    path: 'create-password',
    component: ResetPassword
  },
  {
    path: '',
    component: Layout,
    children: [
      { path: 'dashboard', component: Dashboard },
      {
        path: 'master-data-management/centers',
        component: Centers
      },
      {
        path: 'master-data-management/centers/manage-center',
        component: AddCenter
      },
      {
        path: 'master-data-management/centers/manage-center/:id',
        component: AddCenter
      },
      {
        path: 'master-data-management/skills',
        component: Exploreskill
      },
      {
        path: "master-data-management/skills/manage-skill",
        component: AddSkill
      },
      {
        path: 'master-data-management/organisation',
        component: ExploreOrganisation
      },
      {
        path: 'master-data-management/organisation/manage-organisation',
        component: AddOrganisation
      },
      {
        path: 'master-data-management/organisation/manage-organisation/:id',
        component: AddOrganisation
      }
    ]
  },
  {
    path: '**',
    redirectTo: 'login'
  }

];
