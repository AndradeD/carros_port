import React,{useEffect,useState} from 'react';import {createRoot} from 'react-dom/client';
function App(){const [brands,setBrands]=useState([]);const [models,setModels]=useState([]);
 useEffect(()=>{fetch('http://localhost:8080/api/brands').then(r=>r.json()).then(setBrands)},[]);
 const open=id=>fetch(`http://localhost:8080/api/brands/${id}/models`).then(r=>r.json()).then(setModels);
 return <main style={{fontFamily:'sans-serif',maxWidth:800,margin:'2rem auto'}}><h1>Carros — marcas e origens</h1>
 {brands.map(b=><button key={b.id} onClick={()=>open(b.id)} style={{margin:4}}>{b.name} · {b.originCountry}</button>)}
 {models.map(m=><article key={m.id}><h2>{m.brand} {m.name}</h2><p>{m.segment} · {m.productionYears} · origem: {m.originCountry}</p><p>{m.description}</p></article>)}
 </main>}
createRoot(document.getElementById('root')).render(<App/>);
