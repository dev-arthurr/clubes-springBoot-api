package com.example.demo.controller;

import com.example.demo.model.Time;
import com.example.demo.service.TimeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/times")
public class TimeController {
    private final TimeService timeService;

    public TimeController(TimeService timeService) {
        this.timeService = timeService;
    }

    @GetMapping
    public List<Time> getTimes() {
        return timeService.getAllTimes();
    }

    @GetMapping("{id}")
    public Time getTimeById(@PathVariable Integer id) {
        return timeService.getTimeById(id);
    }

    @PostMapping
    public Time addNewTime(@RequestBody Time time) {
        return timeService.insertTime(time);
    }

    @PutMapping("{id}")
    public Time updateTime(@PathVariable Integer id, @RequestBody Time time) {
        return timeService.updateTime(id, time);
    }

    @DeleteMapping("{id}")
    public void deleteTime(@PathVariable Integer id) {
        timeService.deleteTimeById(id);
    }
}
