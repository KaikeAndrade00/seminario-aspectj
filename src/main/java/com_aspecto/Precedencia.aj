package com_aspecto;

public aspect Precedencia {
    declare precedence: AuditoriaAspect, PerformanceAspect, SegurancaAspect;
}
