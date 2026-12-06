import test from 'node:test';import assert from 'node:assert/strict';import fs from 'node:fs';import {matchAdministrativeRegion} from '../location-match.mjs';
const r=JSON.parse(fs.readFileSync(new URL('../dist/data/regions.json',import.meta.url)));const match=city=>matchAdministrativeRegion({city,country:'ID'},r);
test('GPS Badung and Denpasar select their distinct official regions',()=>{assert.equal(match('Kabupaten Badung').id,'kabupaten-badung');assert.equal(match('Denpasar').id,'kota-denpasar')});
test('English geocoder labels normalize without nearest-city guessing',()=>assert.equal(match('Badung Regency').id,'kabupaten-badung'));
test('Bandung regency and city are never conflated',()=>{assert.equal(match('Kab. Bandung').id,'kabupaten-bandung');assert.equal(match('Kota Bandung').id,'kota-bandung');assert.equal(match('Bandung'),null)});
test('Jakarta mainland and islands use separate timetable zones',()=>{assert.equal(match('Kota Administrasi Jakarta Selatan').id,'kota-jakarta');assert.equal(match('Kabupaten Kepulauan Seribu').id,'kabupaten-kepulauan-seribu')});
test('missing or foreign admin label does not guess a timetable',()=>{assert.equal(match(''),null);assert.equal(match('Tidak diketahui'),null);assert.equal(matchAdministrativeRegion({city:'Denpasar',country:'US'},r),null)});
