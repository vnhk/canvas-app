package com.bervan.canvas;

import com.bervan.common.search.SearchService;
import com.bervan.common.service.AuthService;
import com.bervan.common.service.BaseService;
import org.springframework.security.access.prepost.PostFilter;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.UUID;

@Service
public class CanvasService extends BaseService<UUID, Canvas> {
    private final CanvasRepository repository;
    private final HistoryCanvasRepository historyRepository;

    public CanvasService(CanvasRepository repository,
                         HistoryCanvasRepository historyRepository,
                         SearchService searchService) {
        super(repository, searchService);
        this.repository = repository;
        this.historyRepository = historyRepository;
    }

    @Override
    public void save(List<Canvas> data) {
        repository.saveAll(data);
    }

    @PostFilter("(T(com.bervan.common.service.AuthService).hasAccess(filterObject.owners))")
    public List<Canvas> loadByName(String canvasName) {
        return repository.findByNameAndDeletedFalseAndOwnersId(canvasName, AuthService.getLoggedUserId());
    }

    @PostFilter("(T(com.bervan.common.service.AuthService).hasAccess(filterObject.owners))")
    public List<HistoryCanvas> loadHistory() {
        return historyRepository.findAll();
    }

    public Set<String> findAllCategories() {
        return repository.findAllCategories();
    }
}
