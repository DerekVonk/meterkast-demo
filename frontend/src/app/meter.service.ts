import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../environments/environment';
import { DailyUsage, MeterSummary } from './models';

@Injectable({
  providedIn: 'root'
})
export class MeterService {

  constructor(private http: HttpClient) {}

  getMeters(): Observable<MeterSummary[]> {
    return this.http.get<MeterSummary[]>(environment.apiUrl + '/meters');
  }

  search(postcode: string): Observable<MeterSummary[]> {
    return this.http.get<MeterSummary[]>(environment.apiUrl + '/meters/search?postcode=' + postcode);
  }

  getUsage(ean: string, date: string): Promise<DailyUsage> {
    return this.http.get<DailyUsage>(environment.apiUrl + '/meters/' + ean + '/usage?date=' + date).toPromise();
  }
}
