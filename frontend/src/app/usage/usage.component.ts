import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { MeterService } from '../meter.service';
import { DailyUsage } from '../models';

@Component({
  selector: 'app-usage',
  templateUrl: './usage.component.html'
})
export class UsageComponent implements OnInit {

  ean: string;
  date = '2026-10-25';
  usage: DailyUsage;
  error: string;

  constructor(private route: ActivatedRoute, private meterService: MeterService) {}

  ngOnInit(): void {
    this.ean = this.route.snapshot.paramMap.get('ean');
    this.load();
  }

  async load() {
    this.error = null;
    try {
      this.usage = await this.meterService.getUsage(this.ean, this.date);
    } catch (e) {
      this.error = 'Could not load usage';
    }
  }
}
