create table brand(id bigint generated always as identity primary key,name varchar(80) not null unique,origin_country varchar(60) not null,origin_currency varchar(3) not null,founded_year int,history text);
create table car_model(id bigint generated always as identity primary key,brand_id bigint not null references brand(id),name varchar(100) not null,segment varchar(60),production_years varchar(40),description text,fipe_brand_code varchar(20),fipe_model_code varchar(20),unique(brand_id,name));
create table price_snapshot(id bigint generated always as identity primary key,model_id bigint not null references car_model(id),source varchar(30) not null,currency varchar(3) not null,amount numeric(14,2) not null,captured_at timestamptz not null default now());
insert into brand(name,origin_country,origin_currency,founded_year,history) values
('Toyota','Japão','JPY',1937,'Montadora japonesa fundada por Kiichiro Toyoda.'),
('Volkswagen','Alemanha','EUR',1937,'Montadora alemã fundada em Wolfsburg.'),
('Ford','Estados Unidos','USD',1903,'Montadora americana fundada por Henry Ford.'),
('Fiat','Itália','EUR',1899,'Montadora italiana fundada em Turim.');
insert into car_model(brand_id,name,segment,production_years,description) select id,'Corolla','Sedã','1966–','Sedã médio global da Toyota.' from brand where name='Toyota';
insert into car_model(brand_id,name,segment,production_years,description) select id,'Golf','Hatch','1974–','Hatch médio referência da Volkswagen.' from brand where name='Volkswagen';
insert into car_model(brand_id,name,segment,production_years,description) select id,'Mustang','Esportivo','1964–','Muscle car clássico da Ford.' from brand where name='Ford';
insert into car_model(brand_id,name,segment,production_years,description) select id,'500','Compacto','1957–','Ícone compacto italiano.' from brand where name='Fiat';
