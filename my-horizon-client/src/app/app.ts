import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { Login } from './login/login';
import { Dashboard } from './layout/dashboard/dashboard';
import { Layout } from './layout/layout';


@Component({
  selector: 'app-root',
  imports: [RouterOutlet, Login, Layout, Dashboard],
  templateUrl: './app.html',
  styleUrl: './app.scss'
})
export class App {
  protected readonly title = signal('my-horizon-client');
}
