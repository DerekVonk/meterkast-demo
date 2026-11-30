import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { HttpClientModule } from '@angular/common/http';
import { FormsModule } from '@angular/forms';
import { RouterModule, Routes } from '@angular/router';

import { AppComponent } from './app.component';
import { MeterListComponent } from './meter-list/meter-list.component';
import { UsageComponent } from './usage/usage.component';

const routes: Routes = [
  { path: '', component: MeterListComponent },
  { path: 'meters/:ean', component: UsageComponent },
  { path: '**', redirectTo: '' }
];

@NgModule({
  declarations: [AppComponent, MeterListComponent, UsageComponent],
  imports: [BrowserModule, HttpClientModule, FormsModule, RouterModule.forRoot(routes)],
  providers: [],
  bootstrap: [AppComponent]
})
export class AppModule {}
