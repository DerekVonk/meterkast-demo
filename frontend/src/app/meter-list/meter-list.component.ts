import { Component, OnInit } from '@angular/core';
import { MeterService } from '../meter.service';
import { MeterSummary } from '../models';

@Component({
  selector: 'app-meter-list',
  templateUrl: './meter-list.component.html'
})
export class MeterListComponent implements OnInit {

  meters: MeterSummary[] = [];
  postcode = '';
  error: string;

  constructor(private meterService: MeterService) {}

  ngOnInit(): void {
    this.load();
  }

  load(): void {
    this.meterService.getMeters().subscribe(
      meters => this.meters = meters,
      err => this.error = 'Could not load meters: ' + err.message
    );
  }

  search(): void {
    if (!this.postcode) {
      this.load();
      return;
    }
    this.meterService.search(this.postcode).subscribe(
      meters => this.meters = meters,
      err => this.error = 'Search failed: ' + err.message
    );
  }
}
