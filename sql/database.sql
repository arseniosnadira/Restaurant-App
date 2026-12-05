--
-- PostgreSQL database dump
--

\restrict 89gaAzr4n8LnJgaPqWhrjYDhwb0Ax7dccTYuWzZJ5pBKBkkgp6dbBIC5DLzMutr

-- Dumped from database version 16.2 (Debian 16.2-1.pgdg100+1)
-- Dumped by pg_dump version 17.12 (Debian 17.12-0+deb13u1)

-- Started on 2026-12-05 18:59:51 EET

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

--
-- TOC entry 6 (class 2615 OID 565378)
-- Name: iee2020245; Type: SCHEMA; Schema: -; Owner: iee2020245
--

CREATE SCHEMA iee2020245;


ALTER SCHEMA iee2020245 OWNER TO iee2020245;

--
-- TOC entry 241 (class 1255 OID 575317)
-- Name: cancel_a_reservation(integer); Type: FUNCTION; Schema: iee2020245; Owner: iee2020245
--

CREATE FUNCTION iee2020245.cancel_a_reservation(integer) RETURNS text
    LANGUAGE plpgsql
    AS $_$
DECLARE 
	reservation_to_cancel INTEGER := $1;
BEGIN
	PERFORM reservation_id FROM reservations WHERE reservation_id = reservation_to_cancel;
	IF NOT FOUND THEN
		RAISE EXCEPTION 'There is no reservation with that id!';
	ELSE
		DELETE FROM reservations WHERE reservation_id = reservation_to_cancel;
		RETURN 'The reservation has been canceled.';
	END IF;
END;
$_$;


ALTER FUNCTION iee2020245.cancel_a_reservation(integer) OWNER TO iee2020245;

--
-- TOC entry 240 (class 1255 OID 574830)
-- Name: database_log(); Type: FUNCTION; Schema: iee2020245; Owner: iee2020245
--

CREATE FUNCTION iee2020245.database_log() RETURNS trigger
    LANGUAGE plpgsql
    AS $$DECLARE
	record_id INTEGER := 0;
BEGIN 
	IF TG_OP = 'DELETE' THEN
		IF TG_TABLE_NAME = 'reservations' THEN
			record_id := OLD.reservation_id;
		ELSIF TG_TABLE_NAME = 'orders' THEN
			record_id := OLD.order_id;
		END IF;
		INSERT INTO audit_log (table_name, action_type, record_id, changed_by, changed_at) VALUES (TG_TABLE_NAME, 'DELETION', record_id, current_user, NOW() AT TIME ZONE 'Europe/Athens');
		RETURN OLD;
	ELSIF TG_OP = 'UPDATE' THEN
		IF TG_TABLE_NAME = 'reservations' THEN
			record_id := NEW.reservation_id;
		ELSIF TG_TABLE_NAME = 'orders' THEN
			record_id := NEW.order_id;
		END IF;
		INSERT INTO audit_log (table_name, action_type, record_id, changed_by, changed_at) VALUES (TG_TABLE_NAME, 'UPDATE', record_id, current_user, NOW() AT TIME ZONE 'Europe/Athens');
		RETURN NEW;
	ELSIF TG_OP = 'INSERT' THEN
		IF TG_TABLE_NAME = 'reservations' THEN
			record_id := NEW.reservation_id;
		ELSIF TG_TABLE_NAME = 'orders' THEN
			record_id := NEW.order_id;
		END IF;
		INSERT INTO audit_log (table_name, action_type, record_id, changed_by, changed_at) VALUES (TG_TABLE_NAME, 'INSERTION', record_id, current_user, NOW() AT TIME ZONE 'Europe/Athens');
		RETURN NEW;
	END IF;
END;
$$;


ALTER FUNCTION iee2020245.database_log() OWNER TO iee2020245;

--
-- TOC entry 242 (class 1255 OID 575359)
-- Name: order_an_item(integer, integer, integer); Type: FUNCTION; Schema: iee2020245; Owner: iee2020245
--

CREATE FUNCTION iee2020245.order_an_item(integer, integer, integer) RETURNS text
    LANGUAGE plpgsql
    AS $_$
DECLARE
	stock INTEGER := 0;
	item_price NUMERIC(10,2) DEFAULT 0.00;
	subtotal NUMERIC(10,2) DEFAULT 0.00;
	orderID INTEGER:= $1;
	menu_item INTEGER := $2;
	quantity INTEGER := $3;
	total NUMERIC(10,2) DEFAULT 0.00;
BEGIN
	SELECT stock_quantity, unit_price INTO stock, item_price FROM menu_items WHERE menu_id = menu_item;
	IF NOT FOUND THEN RAISE EXCEPTION 'Unavailable selection!'; END IF;
	IF quantity <= stock THEN
		UPDATE menu_items SET stock_quantity = stock_quantity - quantity WHERE menu_id = menu_item;
		subtotal := item_price * quantity;
		INSERT INTO order_items VALUES (orderID, menu_item, quantity, subtotal);
		SELECT total_amount INTO total FROM orders WHERE order_id = orderID;
		total = total + subtotal;
		UPDATE orders SET total_amount = total WHERE order_id = orderID;
	ELSE
		RAISE EXCEPTION 'There is not enough stock for your order!';
	END IF;
	RETURN 'The item has been added to the order.';
END;
$_$;


ALTER FUNCTION iee2020245.order_an_item(integer, integer, integer) OWNER TO iee2020245;

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- TOC entry 228 (class 1259 OID 574767)
-- Name: audit_log; Type: TABLE; Schema: iee2020245; Owner: iee2020245
--

CREATE TABLE iee2020245.audit_log (
    log_id integer NOT NULL,
    table_name character varying(50) NOT NULL,
    action_type character varying(10) NOT NULL,
    record_id integer,
    changed_by character varying(50) NOT NULL,
    changed_at timestamp without time zone DEFAULT (now() AT TIME ZONE 'Europe/Athens'::text) NOT NULL
);


ALTER TABLE iee2020245.audit_log OWNER TO iee2020245;

--
-- TOC entry 227 (class 1259 OID 574766)
-- Name: audit_log_log_id_seq; Type: SEQUENCE; Schema: iee2020245; Owner: iee2020245
--

CREATE SEQUENCE iee2020245.audit_log_log_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE iee2020245.audit_log_log_id_seq OWNER TO iee2020245;

--
-- TOC entry 3378 (class 0 OID 0)
-- Dependencies: 227
-- Name: audit_log_log_id_seq; Type: SEQUENCE OWNED BY; Schema: iee2020245; Owner: iee2020245
--

ALTER SEQUENCE iee2020245.audit_log_log_id_seq OWNED BY iee2020245.audit_log.log_id;


--
-- TOC entry 217 (class 1259 OID 574685)
-- Name: customers; Type: TABLE; Schema: iee2020245; Owner: iee2020245
--

CREATE TABLE iee2020245.customers (
    customer_id integer NOT NULL,
    full_name character varying(100) NOT NULL,
    phone character varying(20) NOT NULL,
    email character varying(100)
);


ALTER TABLE iee2020245.customers OWNER TO iee2020245;

--
-- TOC entry 216 (class 1259 OID 574684)
-- Name: customers_customer_id_seq; Type: SEQUENCE; Schema: iee2020245; Owner: iee2020245
--

CREATE SEQUENCE iee2020245.customers_customer_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE iee2020245.customers_customer_id_seq OWNER TO iee2020245;

--
-- TOC entry 3379 (class 0 OID 0)
-- Dependencies: 216
-- Name: customers_customer_id_seq; Type: SEQUENCE OWNED BY; Schema: iee2020245; Owner: iee2020245
--

ALTER SEQUENCE iee2020245.customers_customer_id_seq OWNED BY iee2020245.customers.customer_id;


--
-- TOC entry 221 (class 1259 OID 574705)
-- Name: menu_items; Type: TABLE; Schema: iee2020245; Owner: iee2020245
--

CREATE TABLE iee2020245.menu_items (
    menu_id integer NOT NULL,
    item_name character varying(100) NOT NULL,
    category character varying(50) NOT NULL,
    unit_price numeric(10,2) NOT NULL,
    stock_quantity integer NOT NULL,
    CONSTRAINT menu_items_stock_quantity_check CHECK ((stock_quantity >= 0)),
    CONSTRAINT menu_items_unit_price_check CHECK ((unit_price > (0)::numeric))
);


ALTER TABLE iee2020245.menu_items OWNER TO iee2020245;

--
-- TOC entry 220 (class 1259 OID 574704)
-- Name: menu_items_menu_id_seq; Type: SEQUENCE; Schema: iee2020245; Owner: iee2020245
--

CREATE SEQUENCE iee2020245.menu_items_menu_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE iee2020245.menu_items_menu_id_seq OWNER TO iee2020245;

--
-- TOC entry 3380 (class 0 OID 0)
-- Dependencies: 220
-- Name: menu_items_menu_id_seq; Type: SEQUENCE OWNED BY; Schema: iee2020245; Owner: iee2020245
--

ALTER SEQUENCE iee2020245.menu_items_menu_id_seq OWNED BY iee2020245.menu_items.menu_id;


--
-- TOC entry 226 (class 1259 OID 574749)
-- Name: order_items; Type: TABLE; Schema: iee2020245; Owner: iee2020245
--

CREATE TABLE iee2020245.order_items (
    order_id integer NOT NULL,
    menu_id integer NOT NULL,
    quantity integer NOT NULL,
    subtotal numeric(10,2) NOT NULL,
    CONSTRAINT order_items_quantity_check CHECK ((quantity > 0)),
    CONSTRAINT order_items_subtotal_check CHECK ((subtotal >= (0)::numeric))
);


ALTER TABLE iee2020245.order_items OWNER TO iee2020245;

--
-- TOC entry 225 (class 1259 OID 574735)
-- Name: orders; Type: TABLE; Schema: iee2020245; Owner: iee2020245
--

CREATE TABLE iee2020245.orders (
    order_id integer NOT NULL,
    reservation_id integer NOT NULL,
    order_time timestamp without time zone DEFAULT (now() AT TIME ZONE 'Europe/Athens'::text) NOT NULL,
    total_amount numeric(10,2) DEFAULT 0 NOT NULL,
    CONSTRAINT orders_total_amount_check CHECK ((total_amount >= (0)::numeric))
);


ALTER TABLE iee2020245.orders OWNER TO iee2020245;

--
-- TOC entry 224 (class 1259 OID 574734)
-- Name: orders_order_id_seq; Type: SEQUENCE; Schema: iee2020245; Owner: iee2020245
--

CREATE SEQUENCE iee2020245.orders_order_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE iee2020245.orders_order_id_seq OWNER TO iee2020245;

--
-- TOC entry 3381 (class 0 OID 0)
-- Dependencies: 224
-- Name: orders_order_id_seq; Type: SEQUENCE OWNED BY; Schema: iee2020245; Owner: iee2020245
--

ALTER SEQUENCE iee2020245.orders_order_id_seq OWNED BY iee2020245.orders.order_id;


--
-- TOC entry 223 (class 1259 OID 574716)
-- Name: reservations; Type: TABLE; Schema: iee2020245; Owner: iee2020245
--

CREATE TABLE iee2020245.reservations (
    reservation_id integer NOT NULL,
    customer_id integer NOT NULL,
    table_id integer NOT NULL,
    res_datetime timestamp without time zone NOT NULL
);


ALTER TABLE iee2020245.reservations OWNER TO iee2020245;

--
-- TOC entry 222 (class 1259 OID 574715)
-- Name: reservations_reservation_id_seq; Type: SEQUENCE; Schema: iee2020245; Owner: iee2020245
--

CREATE SEQUENCE iee2020245.reservations_reservation_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE iee2020245.reservations_reservation_id_seq OWNER TO iee2020245;

--
-- TOC entry 3382 (class 0 OID 0)
-- Dependencies: 222
-- Name: reservations_reservation_id_seq; Type: SEQUENCE OWNED BY; Schema: iee2020245; Owner: iee2020245
--

ALTER SEQUENCE iee2020245.reservations_reservation_id_seq OWNED BY iee2020245.reservations.reservation_id;


--
-- TOC entry 219 (class 1259 OID 574696)
-- Name: restaurant_tables; Type: TABLE; Schema: iee2020245; Owner: iee2020245
--

CREATE TABLE iee2020245.restaurant_tables (
    table_id integer NOT NULL,
    capacity integer NOT NULL,
    category character varying(20) NOT NULL,
    CONSTRAINT restaurant_tables_capacity_check CHECK ((capacity > 0)),
    CONSTRAINT restaurant_tables_category_check CHECK (((category)::text = ANY ((ARRAY['ECONOMY'::character varying, 'BUSINESS'::character varying])::text[])))
);


ALTER TABLE iee2020245.restaurant_tables OWNER TO iee2020245;

--
-- TOC entry 218 (class 1259 OID 574695)
-- Name: restaurant_tables_table_id_seq; Type: SEQUENCE; Schema: iee2020245; Owner: iee2020245
--

CREATE SEQUENCE iee2020245.restaurant_tables_table_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE iee2020245.restaurant_tables_table_id_seq OWNER TO iee2020245;

--
-- TOC entry 3383 (class 0 OID 0)
-- Dependencies: 218
-- Name: restaurant_tables_table_id_seq; Type: SEQUENCE OWNED BY; Schema: iee2020245; Owner: iee2020245
--

ALTER SEQUENCE iee2020245.restaurant_tables_table_id_seq OWNED BY iee2020245.restaurant_tables.table_id;


--
-- TOC entry 3179 (class 2604 OID 574770)
-- Name: audit_log log_id; Type: DEFAULT; Schema: iee2020245; Owner: iee2020245
--

ALTER TABLE ONLY iee2020245.audit_log ALTER COLUMN log_id SET DEFAULT nextval('iee2020245.audit_log_log_id_seq'::regclass);


--
-- TOC entry 3172 (class 2604 OID 574688)
-- Name: customers customer_id; Type: DEFAULT; Schema: iee2020245; Owner: iee2020245
--

ALTER TABLE ONLY iee2020245.customers ALTER COLUMN customer_id SET DEFAULT nextval('iee2020245.customers_customer_id_seq'::regclass);


--
-- TOC entry 3174 (class 2604 OID 574708)
-- Name: menu_items menu_id; Type: DEFAULT; Schema: iee2020245; Owner: iee2020245
--

ALTER TABLE ONLY iee2020245.menu_items ALTER COLUMN menu_id SET DEFAULT nextval('iee2020245.menu_items_menu_id_seq'::regclass);


--
-- TOC entry 3176 (class 2604 OID 574738)
-- Name: orders order_id; Type: DEFAULT; Schema: iee2020245; Owner: iee2020245
--

ALTER TABLE ONLY iee2020245.orders ALTER COLUMN order_id SET DEFAULT nextval('iee2020245.orders_order_id_seq'::regclass);


--
-- TOC entry 3175 (class 2604 OID 574719)
-- Name: reservations reservation_id; Type: DEFAULT; Schema: iee2020245; Owner: iee2020245
--

ALTER TABLE ONLY iee2020245.reservations ALTER COLUMN reservation_id SET DEFAULT nextval('iee2020245.reservations_reservation_id_seq'::regclass);


--
-- TOC entry 3173 (class 2604 OID 574699)
-- Name: restaurant_tables table_id; Type: DEFAULT; Schema: iee2020245; Owner: iee2020245
--

ALTER TABLE ONLY iee2020245.restaurant_tables ALTER COLUMN table_id SET DEFAULT nextval('iee2020245.restaurant_tables_table_id_seq'::regclass);


--
-- TOC entry 3372 (class 0 OID 574767)
-- Dependencies: 228
-- Data for Name: audit_log; Type: TABLE DATA; Schema: iee2020245; Owner: iee2020245
--

COPY iee2020245.audit_log (log_id, table_name, action_type, record_id, changed_by, changed_at) FROM stdin;
1	reservations	INSERTION	1	iee2020245	2026-12-02 19:20:05.459183
2	reservations	INSERTION	2	iee2020245	2026-12-02 19:20:05.459183
3	reservations	INSERTION	3	iee2020245	2026-12-02 19:20:05.459183
4	orders	INSERTION	1	iee2020245	2026-12-02 19:20:05.459183
5	orders	INSERTION	2	iee2020245	2026-12-02 19:20:05.459183
6	orders	UPDATE	1	iee2020245	2026-12-02 19:20:05.459183
7	orders	UPDATE	1	iee2020245	2026-12-02 19:20:05.459183
8	orders	UPDATE	2	iee2020245	2026-12-02 19:20:05.459183
9	reservations	INSERTION	4	iee2020245	2026-12-02 19:27:29.989181
10	reservations	INSERTION	5	iee2020245	2026-12-02 21:32:11.836449
\.


--
-- TOC entry 3361 (class 0 OID 574685)
-- Dependencies: 217
-- Data for Name: customers; Type: TABLE DATA; Schema: iee2020245; Owner: iee2020245
--

COPY iee2020245.customers (customer_id, full_name, phone, email) FROM stdin;
1	Γιώργος Παπαδόπουλος	6911111111	giorgos@example.com
2	Μαρία Κωνσταντίνου	6922222222	maria@example.com
3	Νίκος Δημητρίου	6933333333	nikos@example.com
4	Ελένη Αλεξίου	6944444444	eleni@example.com
5	Αρσένιος Ναντιρασβίλι	6987797494	arseniosnadira@gmail.com
6	Test	6999999999	test@test.gr
\.


--
-- TOC entry 3365 (class 0 OID 574705)
-- Dependencies: 221
-- Data for Name: menu_items; Type: TABLE DATA; Schema: iee2020245; Owner: iee2020245
--

COPY iee2020245.menu_items (menu_id, item_name, category, unit_price, stock_quantity) FROM stdin;
2	Τζατζίκι	Ορεκτικά	4.50	30
5	Μπριζόλα Tomahawk	Κυρίως	28.00	1
1	Χωριάτικη Σαλάτα	Ορεκτικά	7.50	18
3	Μουσακάς	Κυρίως	11.00	14
4	Κρασί Λευκό 500ml	Ποτά	8.00	24
\.


--
-- TOC entry 3370 (class 0 OID 574749)
-- Dependencies: 226
-- Data for Name: order_items; Type: TABLE DATA; Schema: iee2020245; Owner: iee2020245
--

COPY iee2020245.order_items (order_id, menu_id, quantity, subtotal) FROM stdin;
1	1	2	15.00
1	3	1	11.00
2	4	1	8.00
\.


--
-- TOC entry 3369 (class 0 OID 574735)
-- Dependencies: 225
-- Data for Name: orders; Type: TABLE DATA; Schema: iee2020245; Owner: iee2020245
--

COPY iee2020245.orders (order_id, reservation_id, order_time, total_amount) FROM stdin;
1	1	2026-12-06 20:45:00	26.00
2	2	2026-12-06 21:15:00	8.00
\.


--
-- TOC entry 3367 (class 0 OID 574716)
-- Dependencies: 223
-- Data for Name: reservations; Type: TABLE DATA; Schema: iee2020245; Owner: iee2020245
--

COPY iee2020245.reservations (reservation_id, customer_id, table_id, res_datetime) FROM stdin;
1	1	1	2026-12-06 20:30:00
2	2	3	2026-12-06 21:00:00
3	3	4	2026-12-07 21:30:00
4	5	1	2026-12-08 20:30:00
5	6	1	2026-12-12 20:30:00
\.


--
-- TOC entry 3363 (class 0 OID 574696)
-- Dependencies: 219
-- Data for Name: restaurant_tables; Type: TABLE DATA; Schema: iee2020245; Owner: iee2020245
--

COPY iee2020245.restaurant_tables (table_id, capacity, category) FROM stdin;
1	2	ECONOMY
2	4	ECONOMY
3	4	BUSINESS
4	6	BUSINESS
\.


--
-- TOC entry 3384 (class 0 OID 0)
-- Dependencies: 227
-- Name: audit_log_log_id_seq; Type: SEQUENCE SET; Schema: iee2020245; Owner: iee2020245
--

SELECT pg_catalog.setval('iee2020245.audit_log_log_id_seq', 10, true);


--
-- TOC entry 3385 (class 0 OID 0)
-- Dependencies: 216
-- Name: customers_customer_id_seq; Type: SEQUENCE SET; Schema: iee2020245; Owner: iee2020245
--

SELECT pg_catalog.setval('iee2020245.customers_customer_id_seq', 6, true);


--
-- TOC entry 3386 (class 0 OID 0)
-- Dependencies: 220
-- Name: menu_items_menu_id_seq; Type: SEQUENCE SET; Schema: iee2020245; Owner: iee2020245
--

SELECT pg_catalog.setval('iee2020245.menu_items_menu_id_seq', 5, true);


--
-- TOC entry 3387 (class 0 OID 0)
-- Dependencies: 224
-- Name: orders_order_id_seq; Type: SEQUENCE SET; Schema: iee2020245; Owner: iee2020245
--

SELECT pg_catalog.setval('iee2020245.orders_order_id_seq', 2, true);


--
-- TOC entry 3388 (class 0 OID 0)
-- Dependencies: 222
-- Name: reservations_reservation_id_seq; Type: SEQUENCE SET; Schema: iee2020245; Owner: iee2020245
--

SELECT pg_catalog.setval('iee2020245.reservations_reservation_id_seq', 5, true);


--
-- TOC entry 3389 (class 0 OID 0)
-- Dependencies: 218
-- Name: restaurant_tables_table_id_seq; Type: SEQUENCE SET; Schema: iee2020245; Owner: iee2020245
--

SELECT pg_catalog.setval('iee2020245.restaurant_tables_table_id_seq', 4, true);


--
-- TOC entry 3209 (class 2606 OID 574773)
-- Name: audit_log audit_log_pkey; Type: CONSTRAINT; Schema: iee2020245; Owner: iee2020245
--

ALTER TABLE ONLY iee2020245.audit_log
    ADD CONSTRAINT audit_log_pkey PRIMARY KEY (log_id);


--
-- TOC entry 3189 (class 2606 OID 574694)
-- Name: customers customers_email_key; Type: CONSTRAINT; Schema: iee2020245; Owner: iee2020245
--

ALTER TABLE ONLY iee2020245.customers
    ADD CONSTRAINT customers_email_key UNIQUE (email);


--
-- TOC entry 3191 (class 2606 OID 574692)
-- Name: customers customers_phone_key; Type: CONSTRAINT; Schema: iee2020245; Owner: iee2020245
--

ALTER TABLE ONLY iee2020245.customers
    ADD CONSTRAINT customers_phone_key UNIQUE (phone);


--
-- TOC entry 3193 (class 2606 OID 574690)
-- Name: customers customers_pkey; Type: CONSTRAINT; Schema: iee2020245; Owner: iee2020245
--

ALTER TABLE ONLY iee2020245.customers
    ADD CONSTRAINT customers_pkey PRIMARY KEY (customer_id);


--
-- TOC entry 3197 (class 2606 OID 574714)
-- Name: menu_items menu_items_item_name_key; Type: CONSTRAINT; Schema: iee2020245; Owner: iee2020245
--

ALTER TABLE ONLY iee2020245.menu_items
    ADD CONSTRAINT menu_items_item_name_key UNIQUE (item_name);


--
-- TOC entry 3199 (class 2606 OID 574712)
-- Name: menu_items menu_items_pkey; Type: CONSTRAINT; Schema: iee2020245; Owner: iee2020245
--

ALTER TABLE ONLY iee2020245.menu_items
    ADD CONSTRAINT menu_items_pkey PRIMARY KEY (menu_id);


--
-- TOC entry 3207 (class 2606 OID 574755)
-- Name: order_items order_items_pkey; Type: CONSTRAINT; Schema: iee2020245; Owner: iee2020245
--

ALTER TABLE ONLY iee2020245.order_items
    ADD CONSTRAINT order_items_pkey PRIMARY KEY (order_id, menu_id);


--
-- TOC entry 3205 (class 2606 OID 574743)
-- Name: orders orders_pkey; Type: CONSTRAINT; Schema: iee2020245; Owner: iee2020245
--

ALTER TABLE ONLY iee2020245.orders
    ADD CONSTRAINT orders_pkey PRIMARY KEY (order_id);


--
-- TOC entry 3201 (class 2606 OID 574721)
-- Name: reservations reservations_pkey; Type: CONSTRAINT; Schema: iee2020245; Owner: iee2020245
--

ALTER TABLE ONLY iee2020245.reservations
    ADD CONSTRAINT reservations_pkey PRIMARY KEY (reservation_id);


--
-- TOC entry 3203 (class 2606 OID 574723)
-- Name: reservations reservations_table_id_res_datetime_key; Type: CONSTRAINT; Schema: iee2020245; Owner: iee2020245
--

ALTER TABLE ONLY iee2020245.reservations
    ADD CONSTRAINT reservations_table_id_res_datetime_key UNIQUE (table_id, res_datetime);


--
-- TOC entry 3195 (class 2606 OID 574703)
-- Name: restaurant_tables restaurant_tables_pkey; Type: CONSTRAINT; Schema: iee2020245; Owner: iee2020245
--

ALTER TABLE ONLY iee2020245.restaurant_tables
    ADD CONSTRAINT restaurant_tables_pkey PRIMARY KEY (table_id);


--
-- TOC entry 3216 (class 2620 OID 574831)
-- Name: orders orders_audit; Type: TRIGGER; Schema: iee2020245; Owner: iee2020245
--

CREATE TRIGGER orders_audit AFTER INSERT OR DELETE OR UPDATE ON iee2020245.orders FOR EACH ROW EXECUTE FUNCTION iee2020245.database_log();


--
-- TOC entry 3215 (class 2620 OID 574832)
-- Name: reservations reservations_audit; Type: TRIGGER; Schema: iee2020245; Owner: iee2020245
--

CREATE TRIGGER reservations_audit AFTER INSERT OR DELETE OR UPDATE ON iee2020245.reservations FOR EACH ROW EXECUTE FUNCTION iee2020245.database_log();


--
-- TOC entry 3213 (class 2606 OID 574761)
-- Name: order_items order_items_menu_id_fkey; Type: FK CONSTRAINT; Schema: iee2020245; Owner: iee2020245
--

ALTER TABLE ONLY iee2020245.order_items
    ADD CONSTRAINT order_items_menu_id_fkey FOREIGN KEY (menu_id) REFERENCES iee2020245.menu_items(menu_id);


--
-- TOC entry 3214 (class 2606 OID 574756)
-- Name: order_items order_items_order_id_fkey; Type: FK CONSTRAINT; Schema: iee2020245; Owner: iee2020245
--

ALTER TABLE ONLY iee2020245.order_items
    ADD CONSTRAINT order_items_order_id_fkey FOREIGN KEY (order_id) REFERENCES iee2020245.orders(order_id) ON DELETE CASCADE;


--
-- TOC entry 3212 (class 2606 OID 574744)
-- Name: orders orders_reservation_id_fkey; Type: FK CONSTRAINT; Schema: iee2020245; Owner: iee2020245
--

ALTER TABLE ONLY iee2020245.orders
    ADD CONSTRAINT orders_reservation_id_fkey FOREIGN KEY (reservation_id) REFERENCES iee2020245.reservations(reservation_id) ON DELETE CASCADE;


--
-- TOC entry 3210 (class 2606 OID 574724)
-- Name: reservations reservations_customer_id_fkey; Type: FK CONSTRAINT; Schema: iee2020245; Owner: iee2020245
--

ALTER TABLE ONLY iee2020245.reservations
    ADD CONSTRAINT reservations_customer_id_fkey FOREIGN KEY (customer_id) REFERENCES iee2020245.customers(customer_id);


--
-- TOC entry 3211 (class 2606 OID 574729)
-- Name: reservations reservations_table_id_fkey; Type: FK CONSTRAINT; Schema: iee2020245; Owner: iee2020245
--

ALTER TABLE ONLY iee2020245.reservations
    ADD CONSTRAINT reservations_table_id_fkey FOREIGN KEY (table_id) REFERENCES iee2020245.restaurant_tables(table_id);


-- Completed on 2026-12-05 18:59:51 EET

--
-- PostgreSQL database dump complete
--

\unrestrict 89gaAzr4n8LnJgaPqWhrjYDhwb0Ax7dccTYuWzZJ5pBKBkkgp6dbBIC5DLzMutr

