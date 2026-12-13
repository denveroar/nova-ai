
cmake_minimum_required(VERSION 3.22.1)

project("nova")

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

# llama.cpp source will be downloaded during the APK build.
add_subdirectory(llama.cpp)

add_library(
    nova_jni
    SHARED
    native-lib.cpp
)

find_library(
    android-lib
    android
)

find_library(
    log-lib
    log
)

target_link_libraries(
    nova_jni
    llama
    ${android-lib}
    ${log-lib}
)
