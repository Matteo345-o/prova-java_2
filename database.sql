create table proprietario (
                              id serial primary key,
                              nome text not null ,
                              cognome text not null

);


create table veicolo (
                         id serial primary key,
                         proprietario int not null references proprietario(id),
                         targa text not null unique

);


create table servizio (
                          id serial primary key,
                          veicolo int not null references veicolo(id),
                          stato text not null default 'arrivato'
                              check (stato in ('arrivato', 'accettato', 'in_lavorazione', 'pronto', 'ritirato' )),
                          data_ingresso timestamp not null default now(),
                          data_inizio_lavorazione timestamp,
                          data_fine_lavorazione timestamp,
                          data_ritiro timestamp
);