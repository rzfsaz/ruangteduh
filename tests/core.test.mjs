import test from 'node:test';import assert from 'node:assert/strict';import {zoneFor,localDay,dayKey,prayerDay,nextPrayer,bearing} from '../core.mjs';
const m={lat:-5.1477,lon:119.4327,zone:'Asia/Makassar'};
test('coordinates select Indonesian time zones',()=>{assert.equal(zoneFor(-6.2,106.8),'Asia/Jakarta');assert.equal(zoneFor(m.lat,m.lon),'Asia/Makassar');assert.equal(zoneFor(-2.53,140.71),'Asia/Jayapura')});
test('location date crosses midnight independently of device zone',()=>assert.equal(dayKey(localDay(new Date('2026-10-30T17:00:00Z'),m.zone)),'2026-10-31'));
test('countdown after Isha uses next Subuh',()=>{const next=nextPrayer(m,new Date('2026-10-30T15:00:00Z'),'Singapore',0);assert.equal(next.key,'fajr');assert.equal(dayKey(localDay(next.time,m.zone)),'2026-10-31')});
test('changing date recalculates, not a fixed timetable',()=>{const a=prayerDay(m,new Date(2026,9,30),'Singapore'),b=prayerDay(m,new Date(2026,10,30),'Singapore');assert.notEqual(a[0].time.getUTCHours()*60+a[0].time.getUTCMinutes(),b[0].time.getUTCHours()*60+b[0].time.getUTCMinutes())});
test('qibla from Makassar points northwest',()=>assert.ok(bearing(m)>292&&bearing(m)<293));
test('qibla bearing matches the independent great-circle bearing at different latitudes',()=>{
  const sites=[m,{lat:-8.65,lon:115.2167},{lat:51.5074,lon:-.1278},{lat:35.6762,lon:139.6503}];
  for(const site of sites){
    const lat1=site.lat*Math.PI/180,lat2=21.4225*Math.PI/180,dlon=(39.8262-site.lon)*Math.PI/180;
    const expected=(Math.atan2(Math.sin(dlon)*Math.cos(lat2),Math.cos(lat1)*Math.sin(lat2)-Math.sin(lat1)*Math.cos(lat2)*Math.cos(dlon))*180/Math.PI+360)%360;
    assert.ok(Math.abs(((bearing(site)-expected+540)%360)-180)<.01,`bearing mismatch at ${site.lat}, ${site.lon}`);
  }
});

test("PNG east of Jayapura keeps its timezone",()=>assert.equal(zoneFor(-2.7,141.2),"Pacific/Port_Moresby"));
