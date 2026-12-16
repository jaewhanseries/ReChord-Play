/**
 * The public repository the web build publishes its source and releases from.
 *
 * Kept in the shared package so the site (`web/app`) and the extension
 * (`web/extension`) cannot drift apart. Both can override it at build time:
 * the site through `VITE_SOURCE_REPO_URL`, the extension through
 * `BITCHORD_SOURCE_REPO_URL`.
 */
export const DEFAULT_SOURCE_REPO_URL = 'https://github.com/jaewhanseries/ReChord-Play';

/** Normalises a repository URL: trimmed, no trailing slashes. */
export function normalizeRepoUrl(raw: string | undefined | null): string {
  const value = (raw ?? '').trim().replace(/\/+$/, '');
  return value || DEFAULT_SOURCE_REPO_URL;
}

/** Every outbound link to the project itself is built from this. */
export function sourceRepoUrl(override?: string | null): string {
  return normalizeRepoUrl(override);
}

/** The Android app's latest release page for a repository URL. */
export function androidReleaseUrl(repo: string): string {
  return `${normalizeRepoUrl(repo)}/releases/latest`;
}
