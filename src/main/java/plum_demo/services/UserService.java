package plum_demo.services;

import java.util.List;

import com.appslandia.common.base.Out;
import com.appslandia.common.jpa.JpaEntityManager;
import com.appslandia.common.jpa.JpaQuery;
import com.appslandia.common.utils.Asserts;
import com.appslandia.common.utils.ModelUtils;
import com.appslandia.plum.base.PagerState;
import com.appslandia.plum.base.SortState;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import plum_demo.entities.User;

/**
 *
 * @author Loc Ha
 *
 */
@ApplicationScoped
public class UserService {

  @Inject
  private JpaEntityManager em;

  public User getByPk(int userId) {
    return em.find(User.class, userId);
  }

  public User getByUsername(String username) {
    return em.createQuery("""
        SELECT u FROM User u
        WHERE u.username = :username
        """, User.class).setParameter("username", username).getSingleResultOrNull();
  }

  private static final String WHERE_USERS = """
      FROM User u
      WHERE (:divisionId IS NULL OR u.divisionId = :divisionId)
        AND (:username IS NULL OR u.username LIKE :username)
      """;

  private static final String QUERY_USERS = "SELECT u " + WHERE_USERS;

  private static final JpaQuery COUNT_USERS = new JpaQuery("SELECT COUNT(u) " + WHERE_USERS).initialize();

  public List<User> queryUsers(Integer divisionId, String username, PagerState paging, SortState sorting,
      Out<Integer> recordCount) {

    // recordCount
    if (recordCount.value == null || recordCount.value < 0) {
      recordCount.value = em.createQuery(COUNT_USERS, Long.class).setParameter("divisionId", divisionId)
          .setLike("username", username).getSingleResult().intValue();
    }

    // Sorting
    String orderBy;

    if (sorting.isSortBy("username")) {
      orderBy = sorting.isSortAsc() ? "u.username ASC" : "u.username DESC";

    } else if (sorting.isSortBy("dob")) {
      orderBy = sorting.isSortAsc() ? "u.dob ASC" : "u.dob DESC";

    } else {
      orderBy = "u.username ASC";
    }
    var query = QUERY_USERS + " ORDER BY " + orderBy + ", u.userId ASC";

    return em.createQuery(query, User.class).asReadonly().setParameter("divisionId", divisionId)
        .setLike("username", username).setFirstResult(paging.getSkipCount()).setMaxResults(paging.getPageSize())
        .getResultList();
  }

  @Transactional
  public int save(User user) {
    if (user.getUserId() == null) {
      em.persistAndFlush(user);
      return user.getUserId();
    }

    var dbUser = em.find(User.class, user.getUserId());

    Asserts.notNull(dbUser);
    Asserts.isTrue(!"admin".equalsIgnoreCase(dbUser.getUsername()), "The 'admin' user cannot be modified.");

    ModelUtils.copyProps(dbUser, user, "roles", "active", "dob", "divisionId", "notes");
    return dbUser.getUserId();
  }

  @Transactional
  public void remove(int userId) {
    var dbUser = em.find(User.class, userId);

    Asserts.notNull(dbUser);
    Asserts.isTrue(!"admin".equalsIgnoreCase(dbUser.getUsername()), "The 'admin' user cannot be modified.");

    em.remove(dbUser);
  }
}
