import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { CountryListComponent } from './components/country-list.component/country-list.component';


@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet,CountryListComponent],
  templateUrl: './app.html',
  styleUrls: ['./app.css']
})
export class App {
  protected readonly title = signal('nations-client');
}

