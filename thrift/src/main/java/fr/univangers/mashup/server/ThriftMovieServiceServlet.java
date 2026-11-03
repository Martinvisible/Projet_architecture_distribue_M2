package fr.univangers.mashup.server;

import org.apache.thrift.TProcessor;
import org.apache.thrift.protocol.TBinaryProtocol;
import org.apache.thrift.protocol.TProtocolFactory;
import fr.univangers.mashup.thrift.MovieService;
public class ThriftMovieServiceServlet extends ThriftHttpServletTemplate{


    public ThriftMovieServiceServlet() {
        super(createProcessor(), createProtocolFactory());
    }

    private static TProcessor createProcessor() {

        return new MovieService.Processor<MovieService.Iface>(
                new MovieServiceThriftImpl());

    }

    private static TProtocolFactory createProtocolFactory() {
        return new TBinaryProtocol.Factory();
    }

}