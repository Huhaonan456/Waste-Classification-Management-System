-- 删除可能存在的临时表
DROP TABLE IF EXISTS garbage_station_temp;

-- 创建临时表存储数据
CREATE TABLE garbage_station_temp AS SELECT * FROM garbage_station;

-- 清空原表并重置自增
TRUNCATE TABLE garbage_station;

-- 先插入非科大生活小区的站点（ID 1-12）
INSERT INTO garbage_station (name, type, address, longitude, latitude, create_time)
SELECT name, type, address, longitude, latitude, create_time
FROM garbage_station_temp
WHERE name NOT LIKE '科大生活小区%'
ORDER BY id;

-- 再插入科大生活小区的站点（ID 13-18）
INSERT INTO garbage_station (name, type, address, longitude, latitude, create_time)
SELECT name, type, address, longitude, latitude, create_time
FROM garbage_station_temp
WHERE name LIKE '科大生活小区%'
ORDER BY id;

-- 删除临时表
DROP TABLE garbage_station_temp;

-- 查看排序结果
SELECT id, name, type FROM garbage_station ORDER BY id;