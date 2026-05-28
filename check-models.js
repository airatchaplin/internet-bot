fetch('https://ai-test.develonica.group/api/models', {
    headers: { 'Authorization': 'Bearer sk-6d361e0e3b7148bfa477c4dcf624baec' }
})
    .then(res => res.ok ? res.json() : res.text().then(t => Promise.reject(`${res.status} ${res.statusText}\n${t}`)))
    .then(data => console.log(JSON.stringify(data, null, 2)))
    .catch(err => console.error('Ошибка:', err));
