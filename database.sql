
desc users;-- Active: 1757729605104@@127.0.0.1@3306@rest-api-java-spring

desc contacs;

desc addresses;

ALTER TABLE addresses
ADD CONSTRAINT FK_address_contact
FOREIGN KEY (contact_id) REFERENCES contacts(id);
ALTER TABLE addresses DROP FOREIGN KEY FK4cshku2xdjhgqeh1rm02iubx0;


DELETE FROM addresses;

DELETE FROM contacts;

DELETE FROM users;

SELECT * FROM users WHERE token = '11b9528d-9d2b-4d75-a68c-185dbb888c89';
