import React, { useState } from 'react'; import { createRoot } from 'react-dom/client';
import './styles/theme.css';
const API = import.meta.env.VITE_API_URL || '/api';
const fmt = (v, c) => new Intl.NumberFormat('pt-BR', { style: 'currency', currency: c }).format(v);
function App() {
  const [step, setStep] = useState(0); //0 inicio 1 marcas 2 modelos 3 anos 4 valor
  const [brands, setBrands] = useState([]); const [models, setModels] = useState([]); const [years, setYears] = useState([]);
  const [brand, setBrand] = useState(null); const [model, setModel] = useState(null); const [year, setYear] = useState(null);
  const [preferred, setPreferred] = useState('USD'); const [price, setPrice] = useState(null); const [err, setErr] = useState('');
  const loadBrands = async () => { setErr(''); const r = await fetch(API + '/fipe/brands'); setBrands(await r.json()); setStep(1); };
  const pickBrand = async b => { setBrand(b); setErr(''); const r = await fetch(`${API}/fipe/brands/${b.codigo}/models`); const d = await r.json(); setModels(d.modelos || []); setStep(2); };
  const pickModel = async m => { setModel(m); setErr(''); const r = await fetch(`${API}/fipe/brands/${brand.codigo}/models/${m.codigo}/years`); setYears(await r.json()); setStep(3); };
  const pickYear = y => { setYear(y); setPrice(null); setErr(''); setStep(4); };
  const loadPrice = async () => {
    setErr(''); setPrice(null);
    const r = await fetch(`${API}/fipe/price?brand=${brand.codigo}&model=${model.codigo}&year=${year.codigo}&preferred=${preferred}`);
    const data = await r.json(); if (!r.ok) { setErr(data.error || 'Erro ao buscar preço'); return; } setPrice(data);
  };
  return <main className="app"><h1>Carros — valor de mercado FIPE</h1>
    <p className="muted">{brand ? brand.nome : 'Marca'} {model ? '› ' + model.nome : ''} {year ? '› ' + year.nome : ''}</p>
    {step === 0 && <button className="btn btn-primary" onClick={loadBrands}>Marcas</button>}
    {step >= 1 && <button className="btn" onClick={loadBrands}>Marcas</button>}
    {step === 1 && <section><h2>Selecione a marca</h2>{brands.map(b => <button className="btn" key={b.codigo} onClick={() => pickBrand(b)}>{b.nome}</button>)}</section>}
    {step === 2 && <section><h2>{brand.nome} — selecione o modelo</h2>{models.map(m => <button className="btn" key={m.codigo} onClick={() => pickModel(m)}>{m.nome}</button>)}</section>}
    {step === 3 && <section><h2>{model.nome} — selecione o ano</h2>{years.map(y => <button className="btn" key={y.codigo} onClick={() => pickYear(y)}>{y.nome}</button>)}</section>}
    {step === 4 && <section className="card"><h2>{brand.nome} {model.nome} {year.nome} — valor FIPE</h2>
      <label>Moeda de preferência<select value={preferred} onChange={e => setPreferred(e.target.value)}><option>USD</option><option>EUR</option><option>JPY</option><option>BRL</option></select></label>{' '}
      <button className="btn btn-primary" onClick={loadPrice}>Validar valor FIPE</button>
      {err && <p className="error">{err}</p>}
      {price && <div><p>FIPE Brasil: <b>{fmt(price.converted.priceBrl, 'BRL')}</b> ({price.fipe.MesReferencia})</p>
        <p>Sua preferência ({price.converted.preferred.currency}): <b>{fmt(price.converted.preferred.amount, price.converted.preferred.currency)}</b> — {price.converted.preferred.note}</p></div>}
    </section>}
  </main>
}
createRoot(document.getElementById('root')).render(<App />);
