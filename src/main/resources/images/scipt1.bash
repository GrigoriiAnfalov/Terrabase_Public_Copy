#!/bin/bash

input_file="items.tsv"
failed_file="failedId.txt"

# Clear failed file at start (optional)
> "$failed_file"

while IFS=$'\t' read -r item_name id; do
    # Skip empty lines
    [[ -z "$item_name" || -z "$id" ]] && continue

    # Replace spaces with underscores for URL
    #formatted_name=$(echo "$item_name" | tr ' ' '_')
    url="https://terraria.wiki.gg/images/${item_name}.png"
    id=$(echo "$id" | tr -d '\r')

    # Attempt download
    for attempt in 1 2 3; do
    http_code=$(curl -s -w "%{http_code}" -o "${id}.png" "$url")

    if [[ "$http_code" == "200" ]]; then
        echo "Downloaded ${id}.png"
        break
    elif [[ "$http_code" == "429" ]]; then
        echo "Rate limited, retrying..."
        rm -f "${id}.png"
        sleep $((attempt * 3))
    else
        echo "Failed ($http_code): $id"
        echo "$id" >> failedId.txt
        rm -f "${id}.png"
        break
    fi
    done
    sleep 3
done < "$input_file"
