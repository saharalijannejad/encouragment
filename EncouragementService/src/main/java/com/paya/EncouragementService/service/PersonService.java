package com.paya.EncouragementService.service;

import com.paya.EncouragementService.dto.PersonSpecialDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PersonService {

    // متد برای گرفتن افراد با آیدی‌های مختلف
    public List<PersonSpecialDTO> getPersonsByIds(List<String> ids) {
        // منطق بازیابی داده‌ها از پایگاه داده یا منابع دیگر
        return new ArrayList<>();
    }
}
