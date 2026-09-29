package org.example.server;

import org.apache.thrift.TException;
import org.example.thrift.MovieDto;
import org.example.thrift.MovieService;
import org.example.thrift.ServiceMovieNotFoundException;

import java.util.ArrayList;
import java.util.List;

public class MovieServiceImpl implements MovieService.Iface {

    private final List<Movie> movies = new ArrayList<>();
    @Override
    public void addMovie(MovieDto movie) throws TException {

    }

    @Override
    public MovieDto findMovieByTitle(String title) throws ServiceMovieNotFoundException, TException {
        return null;
    }

    @Override
    public List<MovieDto> findMoviesByYear(int year) throws TException {
        return List.of();
    }
}
