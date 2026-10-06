package fr.univangers.mashup.model;

public class MovieModelFactory {

    private final static String MODEL_CLASS_NAME = "fr.univangers.mashup.model.MovieModelImpl";

    private static MovieModel service = null;

    private MovieModelFactory(){}

    private static MovieModel getInstance()
    {
        try {
            Class<? extends MovieModel> serviceClass = Class.forName(MODEL_CLASS_NAME).asSubclass(MovieModel.class);
            return  serviceClass.getDeclaredConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(
                    "Impossible de créer le modèle",
                    e
            );
        }
    }

    public synchronized static MovieModel getModel()
    {
        if(service == null)
        {
            service = getInstance();
        }
        return service;
    }
}
