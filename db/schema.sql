
pragma foreign_keys = on;



create table series (
    series_id integer primary key,
    series_number text not null uniques
);

create table template (
    template_id integer primary key,
    name text not null
);

create table blister (
    blister_id integer primary key,
    series_id integer not null,
    template_id integer not null,
    foreign key (series_id) references series(series_id),
    foreign key (template_id) references template(template_id)
);

create table template_cell (
    cell_id integer primary key,
    template_id integer not null,
    position_number integer not null check (position_number > 0),
    x integer not null check (x >= 0),
    y integer not null check (y >= 0),
    width integer not null check (width > 0),
    height integer not null check (height > 0),
    foreign key (template_id) references template(template_id),
    unique (template_id, position_number)
);

create table inspection_image (
    image_id integer primary key,
    blister_id integer not null,
    file_path text not null,
    captured_at text not null,
    foreign key (blister_id) references blister(blister_id)
);


create table operator (
    operator_id integer primary key,
    display_name text not null
);

create table inspection (
    inspection_id integer primary key,
    image_id integer not null,
    operator_id integer not null,
    created_at text not null,
    automatic_status text check (
        automatic_status in (
            'full', 'empty_cell',
            'recheck', 'unsuitable_image'
        )
    ),
    final_status text check (
        final_status in (
            'full', 'empty_cell',
            'recheck', 'unsuitable_image'
        )
    ),
    confirmed_at text,
    foreign key (image_id) references inspection_image(image_id),
    foreign key (operator_id) references operator(operator_id)
);


create table cell_result (
    inspection_id integer not null,
    cell_id integer not null,
    automatic_state text not null check (
        automatic_state in ('empty', 'filled', 'uncertain')
    ),
    primary key (inspection_id, cell_id),
    foreign key (inspection_id) references inspection(inspection_id),
    foreign key (cell_id) references template_cell(cell_id)
);



create index idx_blister_series
    on blister(series_id);

create index idx_blister_template
    on blister(template_id);

create index idx_image_blistera
    on inspection_image(blister_id);

create index idx_inspection_image
    on inspection(image_id);

create index idx_inspection_operator
    on inspection(operator_id);

create index idx_result_cell
    on cell_result(cell_id);

