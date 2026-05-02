import 'dart:io';

void main() {

  print("Enter numbers separated by spaces:");
  String? input = stdin.readLineSync();

  List<int> numbers = input!
      .split(' ')
      .map((e) => int.tryParse(e) ?? 0)
      .toList();


  for (int i = 0; i < numbers.length - 1; i++) {
    for (int j = 0; j < numbers.length - i - 1; j++) {
      if (numbers[j] < numbers[j + 1]) {
        int temp = numbers[j];
        numbers[j] = numbers[j + 1];
        numbers[j + 1] = temp;
      }
    }
  }


  print("Sorted list in descending order: $numbers");
}
