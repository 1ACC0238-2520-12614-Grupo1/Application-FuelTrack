package com.fueltrack.core.common
interface UseCase<I, O> { suspend operator fun invoke(input: I): O }
