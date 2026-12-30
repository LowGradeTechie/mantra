INSERT INTO preferred_source_v3(work_i,edition_key,intent_edition_i,listing_i,stamp)
SELECT work_i,0,edition_i,listing_i,stamp FROM read_preference;
INSERT INTO reader_position_choice_v3(edition_i,stamp,reset)
SELECT edition_i,stamp,0 FROM reader_progress;
INSERT INTO stats_dirty_v3(day,generation) SELECT DISTINCT day,1 FROM stats_day;
