
pragma foreign_keys = on;

insert into series (series_id, series_number)
values (1, 'SER-001');

insert into template (template_id, name)
values (1, 'Блистер на 3 таблетки');

insert into blister (blister_id, series_id, template_id)
values
    (1, 1, 1),
    (2, 1, 1),
    (3, 1, 1);

insert into template_cell
    (cell_id, template_id, position_number, x, y, width, height)
values
    (1, 1, 1, 10, 10, 50, 50),
    (2, 1, 2, 70, 10, 50, 50),
    (3, 1, 3, 130, 10, 50, 50);

insert into operator (operator_id, display_name)
values (1, 'Оператор 1');

insert into inspection_image
    (image_id, blister_id, file_path, captured_at)
values
    (1, 1, 'images/blister_1.jpg', '2026-12-12 10:00:00'),
    (2, 2, 'images/blister_2.jpg', '2026-12-12 10:01:00'),
    (3, 3, 'images/blister_3.jpg', '2026-12-12 10:02:00');

insert into inspection
    (inspection_id, image_id, operator_id, created_at)
values
    (1, 1, 1, '2026-12-12 10:00:01'),
    (2, 2, 1, '2026-12-12 10:01:01'),
    (3, 3, 1, '2026-12-12 10:02:01');

insert into cell_result
    (inspection_id, cell_id, automatic_state)
values
    (1, 1, 'filled'),
    (1, 2, 'filled'),
    (1, 3, 'filled'),
    (2, 1, 'filled'),
    (2, 2, 'empty'),
    (2, 3, 'filled'),
    (3, 1, 'filled'),
    (3, 2, 'uncertain'),
    (3, 3, 'filled');


