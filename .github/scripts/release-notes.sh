#!/usr/bin/env bash
# Prints the release notes for a tag: the list of commits since the previous tag, each linked to GitHub.
#
# usage: release-notes.sh <tag> <owner/repo> <github|discord>
#   github   markdown for the GitHub release body
#   discord  plain text message for the Discord #changelog channel (kept under Discord's 2000 chars limit)
set -euo pipefail

tag="$1"
repo="$2"
format="$3"
base="https://github.com/$repo"

previous=$(git describe --tags --abbrev=0 "$tag^" 2>/dev/null || true)
range="$tag"
[ -n "$previous" ] && range="$previous..$tag"

if [ "$format" = discord ]; then
  # short hashes and <> around the links (no previews) to fit more commits in a Discord message
  log_format="- [\`%h\`](<$base/commit/%h>) %s"
else
  log_format="- [\`%h\`]($base/commit/%H) %s"
fi
mapfile -t commits < <(git log --no-merges --format="$log_format" "$range")

if [ -n "$previous" ]; then
  full="$base/compare/$previous...$tag"
else
  full="$base/commits/$tag"
fi

case "$format" in
  github)
    echo "## Changes"
    echo
    if [ ${#commits[@]} -eq 0 ]; then echo "No changes."; else printf '%s\n' "${commits[@]}"; fi
    echo
    echo "**Full changelog**: $full"
    ;;
  discord)
    header="**ASA Server Manager $tag** is out: <$base/releases/tag/$tag>"
    footer="Full changelog: <$full>"
    out="$header"$'\n\n'
    shown=0
    for line in "${commits[@]}"; do
      # leave room for the "...and N more" line and the footer
      if [ $(( ${#out} + ${#line} + ${#footer} + 40 )) -gt 2000 ]; then break; fi
      out+="$line"$'\n'
      shown=$((shown + 1))
    done
    remaining=$(( ${#commits[@]} - shown ))
    [ "$remaining" -gt 0 ] && out+="...and $remaining more"$'\n'
    [ ${#commits[@]} -eq 0 ] && out+="No changes."$'\n'
    out+=$'\n'"$footer"
    printf '%s' "$out"
    ;;
  *)
    echo "unknown format: $format" >&2
    exit 1
    ;;
esac
