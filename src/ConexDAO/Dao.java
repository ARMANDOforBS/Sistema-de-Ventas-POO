package ConexDAO;

import java.util.List;  

public interface Dao<T,ID> {
   List<T> select();
   T get(ID id);
   String insert(T dato);
   String update(T dato);
   String delete(ID id);
   String getMessage();
   
}
    

