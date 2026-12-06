import {Coordinates, CalculationMethod, PrayerTimes, Qibla, HighLatitudeRule, Rounding} from 'adhan';
import tzlookup from '@photostructure/tz-lookup';
export const PRAYERS=[['fajr','Subuh','sunrise'],['dhuhr','Zuhur','sun'],['asr','Asar','sunset'],['maghrib','Maghrib','sunset'],['isha','Isya','moon']];
// The compressed timezone grid misclassifies Jayapura's Indonesian coast as PNG.
// This landward strip is west of the international boundary at 141° E.
export const zoneFor=(lat,lon)=>lat>=-3&&lat<=-1&&lon>=138&&lon<141?'Asia/Jayapura':tzlookup(lat,lon);
export function localDay(now,zone){const p=new Intl.DateTimeFormat('en-CA',{timeZone:zone,year:'numeric',month:'2-digit',day:'2-digit'}).formatToParts(now);const g=t=>+p.find(x=>x.type===t).value;return new Date(g('year'),g('month')-1,g('day'),12);}
export const dayKey=d=>`${d.getFullYear()}-${String(d.getMonth()+1).padStart(2,'0')}-${String(d.getDate()).padStart(2,'0')}`;
export function prayerDay(loc,day,method='Singapore',offset=0){const c=new Coordinates(loc.lat,loc.lon);const p=CalculationMethod[method]();p.highLatitudeRule=Math.abs(loc.lat)>48?HighLatitudeRule.SeventhOfTheNight:HighLatitudeRule.MiddleOfTheNight;p.rounding=Rounding.Nearest;for(const [key] of PRAYERS)p.adjustments[key]=offset;const t=new PrayerTimes(c,day,p);return PRAYERS.map(([key,name,icon])=>({key,name,icon,time:t[key]}));}
export function nextPrayer(loc,now,method,offset){const day=localDay(now,loc.zone);for(let i=0;i<3;i++){const d=new Date(day);d.setDate(d.getDate()+i);const p=prayerDay(loc,d,method,offset).find(p=>p.time>now);if(p)return p;}return null;}
export const bearing=loc=>Qibla(new Coordinates(loc.lat,loc.lon));
export function distance(a,b){const r=Math.PI/180,dLat=(b.lat-a.lat)*r,dLon=(b.lon-a.lon)*r;const n=Math.sin(dLat/2)**2+Math.cos(a.lat*r)*Math.cos(b.lat*r)*Math.sin(dLon/2)**2;return 6371*2*Math.atan2(Math.sqrt(n),Math.sqrt(1-n));}
