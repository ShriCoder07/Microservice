package com.shricode.service.impl;

import com.shricode.entity.Company;
import com.shricode.exception.ResourceNotFoundException;
import com.shricode.repo.CompanyRepository;
import com.shricode.service.CompanyService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository companyRepository;

    public CompanyServiceImpl(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    @Override
    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }

    @Override
    public Company getCompanyById(Long id) {
        return companyRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException(
                        "Company not found with id : "+id
                ));
    }

    @Override
    public Company createCompany(Company company) {
        return companyRepository.save(company);
    }

    @Override
    public Company updateCompany(Long id, Company company) {

        Company existingCompany = companyRepository.findById(id)
                .orElseThrow(()->
                        new ResourceNotFoundException("Company not found with id : "+ id)
                );

        existingCompany.setName(company.getName());
        existingCompany.setDescription(company.getDescription());
        existingCompany.setLocation(company.getLocation());

        return companyRepository.save(existingCompany);
    }

    @Override
    public void deleteCompany(Long id) {

        Company company = companyRepository.findById(id)
                .orElseThrow(()->
                        new ResourceNotFoundException("Company not found with id : "+id)
                        );

        companyRepository.delete(company);

    }
}
