add_library(
    burnout3
    SHARED
    native-lib.cpp
)

find_library(
    log-lib
    log
)

target_link_libraries(
    burnout3
    ${log-lib}
)
