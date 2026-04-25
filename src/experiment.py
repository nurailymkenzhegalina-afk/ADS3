import time
from sorter import Sorter
from searcher import Searcher

class Experiment:
    def __init__(self):
        self.sorter = Sorter()
        self.searcher = Searcher()

    def measure_sort_time(self, arr, sort_type):
        start = time.perf_counter_ns()

        if sort_type == "basic":
            self.sorter.basic_sort(arr)
        elif sort_type == "advanced":
            self.sorter.advanced_sort(arr)

        end = time.perf_counter_ns()
        return end - start

    def measure_search_time(self, arr, target):
        start = time.perf_counter_ns()
        result = self.searcher.search(arr, target)
        end = time.perf_counter_ns()

        return end - start, result

    def run_all_experiments(self):
        sizes = [10, 100, 1000]

        for size in sizes:
            print("\nArray size:", size)

            random_array = self.sorter.generate_random_array(size)
            sorted_array = sorted(random_array)

            basic_array = random_array.copy()
            advanced_array = random_array.copy()

            basic_time = self.measure_sort_time(basic_array, "basic")
            advanced_time = self.measure_sort_time(advanced_array, "advanced")

            target = sorted_array[size // 2]
            search_time, index = self.measure_search_time(sorted_array, target)

            print("Selection Sort time:", basic_time, "ns")
            print("Merge Sort time:", advanced_time, "ns")
            print("Binary Search time:", search_time, "ns")
            print("Target found at index:", index)