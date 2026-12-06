import {PRAYERS,dayKey} from './core.mjs';
export function parseOfficial(j,region,year){
 if(j.official!==true||j.authority?.id!=='kemenag'||j.region?.id!==region.id||j.region?.tz!==region.tz||j.year!==year)throw Error('Identitas jadwal tidak cocok');
 const f=j.fields,cols=PRAYERS.map(([k])=>f.indexOf(k)),di=f.indexOf('date');if(di<0||cols.some(i=>i<0))throw Error('Kolom jadwal tidak lengkap');
 const expected=(Date.UTC(year+1,0,1)-Date.UTC(year,0,1))/86400000;if(j.days.length!==expected)throw Error('Tahun tidak lengkap');
 const result=new Map();j.days.forEach((row,i)=>{const date=new Date(Date.UTC(year,0,1+i)).toISOString().slice(0,10);if(row[di]!==date)throw Error('Tanggal salah');const times=cols.map(c=>row[c]);if(times.some(t=>!/^([01]\d|2[0-3]):[0-5]\d$/.test(t))||times.some((t,k)=>k>0&&t<=times[k-1]))throw Error('Waktu tidak valid');result.set(date,times);});return result;
}
export function officialRows(table,region,day){const times=table.get(dayKey(day));if(!times)return [];const offset=`+${String(region.utcOffset).padStart(2,'0')}:00`;return PRAYERS.map(([key,name,icon],i)=>({key,name,icon,time:new Date(`${dayKey(day)}T${times[i]}:00${offset}`)}));}
