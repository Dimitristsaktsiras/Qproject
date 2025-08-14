import { Routes } from '@angular/router';

export const routes: Routes = [{
    path: '',
    loadComponent: () => import('./components/country-list.component/country-list.component').then(m => m.CountryListComponent),
  },];
