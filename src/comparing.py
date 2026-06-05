import os
import subprocess

def compare_files(file1, file2, directory=None):
    if directory:
        file1 = os.path.join(directory, file1)
        file2 = os.path.join(directory, file2)

    with open(file1, 'r') as f1, open(file2, 'r') as f2:
        f1_contents = f1.read()
        f2_contents = f2.read()
        if f1_contents == f2_contents:
            print("Files are identical")
        else:
            print("Files are different")

def find_file(filename, root_dir='.'):
    for root, dirs, files in os.walk(root_dir):
        if filename in files:
            return os.path.join(root, filename)
    return None

def run_and_compare(input_file, output_file, script='primrootcheck.py'):
    # Read the input file contents
    with open(input_file, 'r') as f:
        input_data = f.read()
    
    # Run the script with the input data
    result = subprocess.run(['python', script], input=input_data, capture_output=True, text=True)
    
    # Read the expected output
    with open(output_file, 'r') as f:
        expected_output = f.read()
    
    # Compare outputs
    if result.stdout == expected_output:
        print(f"{input_file} and {output_file} match")
    else:
        print(f"{input_file} and {output_file} do not match")

def main():
    # Example usage
    number_of_strings = 15  # Change this to however many strings you want
    list_of_in_names = [f"in{i}" for i in range(1, number_of_strings + 1)]
    list_of_out_names = [f"out{i}" for i in range(1, number_of_strings + 1)]
    
    for in_file, out_file in zip(list_of_in_names, list_of_out_names):
        file1 = find_file(in_file, '.')
        file2 = find_file(out_file, '.')
        if file1 and file2:
            run_and_compare(file1, file2)
        else:
            print(f"One or both files {in_file} and {out_file} not found")

if __name__ == "__main__":
    main()
