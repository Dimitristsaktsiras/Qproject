import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { CountryService } from '../../services/country.service';
import { Country } from '../../models/country';
import { HttpClientModule } from '@angular/common/http';

@Component({
  selector: 'app-country-list',
  standalone: true,
  imports: [CommonModule,HttpClientModule],
  templateUrl: './country-list.component.html',
  styleUrls: ['./country-list.component.css']
})
export class CountryListComponent implements OnInit {
  countries: Country[] = [];
  loading = true;
  error: string | null = null; // ✅ φτιάχνει το error

  constructor(private countryService: CountryService) {}

  ngOnInit(): void {
    this.countryService.getCountries().subscribe({
      next: (data: Country[]) => { // ✅ explicit type
        this.countries = data;
        this.loading = false;
      },
      error: () => {
        this.error = 'Error loading countries';
        this.loading = false;
      }
    });
  }
}
