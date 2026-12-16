import { describe, expect, it } from 'vitest';
import { androidReleaseUrl, DEFAULT_SOURCE_REPO_URL, normalizeRepoUrl, sourceRepoUrl } from '@bitchord/shared';

describe('source repository links', () => {
  it('defaults to the ReChord-Play fork repository', () => {
    expect(DEFAULT_SOURCE_REPO_URL).toBe('https://github.com/jaewhanseries/ReChord-Play');
    expect(sourceRepoUrl(undefined)).toBe(DEFAULT_SOURCE_REPO_URL);
    expect(sourceRepoUrl('')).toBe(DEFAULT_SOURCE_REPO_URL);
    expect(sourceRepoUrl('   ')).toBe(DEFAULT_SOURCE_REPO_URL);
  });

  it('uses an explicit repository URL and strips trailing slashes', () => {
    expect(sourceRepoUrl('https://github.com/owner/repo/')).toBe('https://github.com/owner/repo');
    expect(normalizeRepoUrl('https://github.com/owner/repo///')).toBe('https://github.com/owner/repo');
  });

  it('points the Android app link at the latest release of that repository', () => {
    expect(androidReleaseUrl('https://github.com/owner/repo/')).toBe(
      'https://github.com/owner/repo/releases/latest',
    );
    expect(androidReleaseUrl(DEFAULT_SOURCE_REPO_URL)).toBe(
      'https://github.com/jaewhanseries/ReChord-Play/releases/latest',
    );
  });
});
