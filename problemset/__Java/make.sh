
#!/bin/bash

name="$*"

read -ra arr <<< "$name"
parts=()

for s in "${arr[@]}"; do
    parts+=("${s//./}")
done

dir="_$(IFS=_; echo "${parts[*]}")"

mkdir -p "src/$dir"

file_path="src/$dir/Solution.java"

if [ ! -f "$file_path" ]; then
    cat > "$file_path" <<EOF
package $dir;

class Solution {

}
EOF
fi

echo "$file_path"