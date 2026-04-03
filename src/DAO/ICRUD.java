package DAO;

import java.util.List;
/*
Interface de tipo generica:
<T> indica que es generica y puede trabajar con cualquier tipo de datos (Clase Cliente, Producto, etc)
Define un conjunto de metodos que las clases implementan sin definir como funcionan
*/
public interface ICRUD<T> {
    public void registrar(T t) throws Exception;

    public void modificar(T t) throws Exception;

    public void eliminar(String codigo) throws Exception;

    public List<T> listar() throws Exception;

    public T buscarCodigo(String codigo) throws Exception;
}
