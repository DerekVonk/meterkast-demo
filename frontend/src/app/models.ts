export interface MeterSummary {
  ean: string;
  address: string;
  postcode: string;
  city: string;
  readingCount: number;
}

export interface DailyUsage {
  ean: string;
  date: string;
  intervals: number;
  expectedIntervals: number;
  totalKwh: number;
  status: string;
}
