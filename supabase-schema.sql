-- Brainverse Stage 7: run this in Supabase Dashboard > SQL Editor.
-- One private progress row per authenticated user. Row Level Security is mandatory.
create table if not exists public.brainverse_profiles (
  id uuid primary key references auth.users(id) on delete cascade,
  progress jsonb not null default '{}'::jsonb,
  updated_at timestamptz not null default now()
);

alter table public.brainverse_profiles enable row level security;

drop policy if exists "Users can read their own Brainverse progress" on public.brainverse_profiles;
create policy "Users can read their own Brainverse progress"
  on public.brainverse_profiles for select
  to authenticated using (auth.uid() = id);

drop policy if exists "Users can create their own Brainverse progress" on public.brainverse_profiles;
create policy "Users can create their own Brainverse progress"
  on public.brainverse_profiles for insert
  to authenticated with check (auth.uid() = id);

drop policy if exists "Users can update their own Brainverse progress" on public.brainverse_profiles;
create policy "Users can update their own Brainverse progress"
  on public.brainverse_profiles for update
  to authenticated using (auth.uid() = id) with check (auth.uid() = id);

grant select, insert, update on public.brainverse_profiles to authenticated;
