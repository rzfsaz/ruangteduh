export const DAILY_HADITHS = Object.freeze([
  Object.freeze({
    text: 'Amal yang paling dicintai Allah ialah yang dilakukan terus-menerus, walau sedikit.',
    source: 'Sahih al-Bukhari 6464',
    url: 'https://sunnah.com/bukhari:6464',
  }),
  Object.freeze({
    text: 'Mudahkanlah, jangan mempersulit; sampaikan kabar gembira, jangan membuat orang menjauh.',
    source: 'Sahih al-Bukhari 69',
    url: 'https://sunnah.com/bukhari:69',
  }),
  Object.freeze({
    text: 'Jangan marah.',
    source: 'Sahih al-Bukhari 6116',
    url: 'https://sunnah.com/bukhari:6116',
  }),
  Object.freeze({
    text: 'Orang yang kuat ialah yang mampu mengendalikan diri saat marah.',
    source: 'Sahih al-Bukhari 6114',
    url: 'https://sunnah.com/bukhari:6114',
  }),
  Object.freeze({
    text: 'Allah tidak melihat rupa dan harta kalian, tetapi Dia melihat hati dan amal kalian.',
    source: 'Sahih Muslim 2564c',
    url: 'https://sunnah.com/muslim:2564c',
  }),
  Object.freeze({
    text: 'Dua nikmat yang banyak manusia tertipu karenanya: kesehatan dan waktu luang.',
    source: 'Sahih al-Bukhari 6412',
    url: 'https://sunnah.com/bukhari:6412',
  }),
  Object.freeze({
    text: 'Setiap kebaikan adalah sedekah.',
    source: 'Riyad as-Salihin 134',
    url: 'https://sunnah.com/riyadussalihin/introduction/134',
  }),
]);

export function dailyHadith(dateKey) {
  const parsed = new Date(`${dateKey}T00:00:00Z`);
  if (!/^\d{4}-\d{2}-\d{2}$/.test(dateKey) || !Number.isFinite(parsed.getTime()) || parsed.toISOString().slice(0, 10) !== dateKey) {
    throw new TypeError('Tanggal renungan harus tanggal valid berformat YYYY-MM-DD.');
  }
  const timestamp = parsed.getTime();
  const day = Math.floor(timestamp / 86_400_000);
  return DAILY_HADITHS[((day % DAILY_HADITHS.length) + DAILY_HADITHS.length) % DAILY_HADITHS.length];
}
