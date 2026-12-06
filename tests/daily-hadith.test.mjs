import test from 'node:test';
import assert from 'node:assert/strict';
import {DAILY_HADITHS, dailyHadith} from '../daily-hadith.mjs';

test('hadis hari ini konsisten untuk tanggal yang sama dan berganti setiap hari',()=>{
  assert.equal(dailyHadith('2026-12-06'),dailyHadith('2026-12-06'));
  assert.notEqual(dailyHadith('2026-12-06'),dailyHadith('2026-12-07'));
});

test('renungan berputar tanpa internet dan mencakup tujuh sumber yang berbeda',()=>{
  const cycle=Array.from({length:DAILY_HADITHS.length},(_,i)=>dailyHadith(`2026-12-${String(6+i).padStart(2,'0')}`));
  assert.equal(new Set(cycle.map(entry=>entry.source)).size,7);
  assert.ok(cycle.every(entry=>entry.url.startsWith('https://sunnah.com/')));
});

test('tanggal renungan yang tidak valid ditolak',()=>{
  assert.throws(()=>dailyHadith('not-a-date'),TypeError);
  assert.throws(()=>dailyHadith('2026-02-31'),TypeError);
});
