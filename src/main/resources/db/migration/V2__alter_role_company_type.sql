ALTER TABLE public.company_roles
    ALTER COLUMN role TYPE VARCHAR(50);

ALTER TABLE public.company_roles
    ALTER COLUMN role SET NOT NULL;