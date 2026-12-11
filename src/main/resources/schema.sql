CREATE EXTENSION IF NOT EXISTS pgcrypto;

CREATE TABLE IF NOT EXISTS departement (
         id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
         departement_name VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS employee (
      id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
      first_name VARCHAR(100) NOT NULL,
      last_name VARCHAR(100) NOT NULL,
      email VARCHAR(100) NOT NULL UNIQUE,
      phone_number VARCHAR(15) NOT NULL UNIQUE,
      hire_date DATE NOT NULL,
      position VARCHAR(255) NOT NULL,
      is_verified BOOLEAN NOT NULL DEFAULT FALSE,
      token VARCHAR(255),

      departement_id UUID NOT NULL,

      CONSTRAINT fk_employee_departement
          FOREIGN KEY (departement_id)
              REFERENCES departement(id)
              ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS user_account (
          id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
          user_name VARCHAR(255) NOT NULL UNIQUE,
          password VARCHAR(255) NOT NULL,
          role VARCHAR(50) NOT NULL DEFAULT 'USER',

          employee_id UUID NOT NULL UNIQUE,

          CONSTRAINT fk_user_account_employee
              FOREIGN KEY (employee_id)
                  REFERENCES employee(id)
                  ON DELETE CASCADE ON UPDATE CASCADE
);

CREATE TABLE IF NOT EXISTS password_reset_token (
                  id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                  token VARCHAR(512) NOT NULL UNIQUE,

                  user_id UUID NOT NULL,

                  expiry_date TIMESTAMP NOT NULL,

                  is_expired BOOLEAN NOT NULL DEFAULT FALSE,

                  CONSTRAINT fk_password_reset_token_user
                      FOREIGN KEY (user_id)
                          REFERENCES user_account(id)
                          ON DELETE CASCADE ON UPDATE CASCADE
);

CREATE TABLE IF NOT EXISTS leave_request (
           id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

           start_date DATE NOT NULL,
           end_date DATE NOT NULL,

           reason TEXT NOT NULL,

           status VARCHAR(20) NOT NULL,

           employee_id UUID NOT NULL,

           CONSTRAINT fk_leave_request_employee
               FOREIGN KEY (employee_id)
                   REFERENCES employee(id)
                   ON DELETE CASCADE ON UPDATE CASCADE
);