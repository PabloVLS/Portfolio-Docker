import { bootstrapApplication } from '@angular/platform-browser';
import { importProvidersFrom } from '@angular/core';
import { provideHttpClient } from '@angular/common/http';
import { AppComponent } from './app/app.component';
import { LucideAngularModule } from 'lucide-angular';

bootstrapApplication(AppComponent, {
  providers: [
    importProvidersFrom(LucideAngularModule),
    provideHttpClient(),
  ],
}).catch(err => console.error(err));
