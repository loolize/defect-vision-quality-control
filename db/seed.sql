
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

    
insert into template(template_id, name)
    values (2, 'Блистер на 18 ячеек');

insert into template_cell(cell_id, template_id, position_number, x, y, width, height)
values
    (4,  2, 1,  35,  38,  30, 30),
    (5,  2, 2,  114, 38,  30, 30),
    (6,  2, 3,  217, 38,  30, 30),
    (7,  2, 4,  295, 38,  30, 30),
    (8,  2, 5,  39,  151, 30, 30),
    (9,  2, 6,  115, 151, 30, 30),
    (10, 2, 7,  215, 149, 30, 30),
    (11, 2, 8,  296, 149, 30, 30),
    (12, 2, 9,  39,  269, 30, 30),
    (13, 2, 10, 294, 269, 30, 30),
    (14, 2, 11, 37,  382, 30, 30),
    (15, 2, 12, 115, 382, 30, 30),
    (16, 2, 13, 214, 382, 30, 30),
    (17, 2, 14, 293, 382, 30, 30),
    (18, 2, 15, 38,  492, 30, 30),
    (19, 2, 16, 114, 492, 30, 30),
    (20, 2, 17, 214, 492, 30, 30),
    (21, 2, 18, 293, 492, 30, 30);


