
-- просмотр всех блистеров
select * from blister;

-- просмотр всех проверок
select * from inspection;

-- просмотр результатов проверки ячеек
select * from cell_result;

-- получение информации о блистерах и сериях
select
    b.blister_id,
    s.series_number,
    t.name as template_name
from blister b
join series s on b.series_id = s.series_id
join template t on b.template_id = t.template_id;

-- подсчет результатов проверки по каждому блистеру
select
    img.blister_id,
    count(cr.cell_id) as total_cells,
    sum(case when cr.automatic_state = 'filled'
        then 1 else 0 end) as filled_cells,
    sum(case when cr.automatic_state = 'empty'
        then 1 else 0 end) as empty_cells,
    sum(case when cr.automatic_state = 'uncertain'
        then 1 else 0 end) as uncertain_cells
from inspection i
join inspection_image img on i.image_id = img.image_id
join cell_result cr on i.inspection_id = cr.inspection_id
group by img.blister_id
order by img.blister_id;

-- проверка ссылочной целостности
pragma foreign_key_check;


