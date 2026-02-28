package itson.presentacion.modelo;

public interface ISubject {
    void subscribe(IObserver observer);
    void notify(IObserver observer);
    void notifyObservers();
}
