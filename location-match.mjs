export function normalizeRegion(s){return String(s||'').toLowerCase().replace(/administrasi\s+/g,'').replace(/kab\.\s*/g,'kabupaten ').replace(/^(.+) regency$/,'kabupaten $1').replace(/^(.+) city$/,'kota $1').replace(/\s+/g,' ').trim();}
export function matchAdministrativeRegion(address,regions){
 if(address.country&&address.country!=='ID')return null;
 const city=normalizeRegion(address.city);if(!city)return null;
 if(/jakarta/.test(city)&&!city.includes('kepulauan'))return regions.find(r=>r.id==='kota-jakarta')||null;
 const exact=regions.find(r=>normalizeRegion(r.name)===city||normalizeRegion(r.nameOfficial)===city);if(exact)return exact;
 const bare=s=>normalizeRegion(s).replace(/^(kabupaten|kota) /,'');
 const candidates=regions.filter(r=>bare(r.name)===bare(city));
 // Ambiguous names such as Bandung require explicit district/city selection.
 return candidates.length===1?candidates[0]:null;
}
