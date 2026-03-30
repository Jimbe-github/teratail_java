package teratail_java.q_d4uj9s92c38byd;

import java.sql.*;
import java.util.*;

public class MasterReader {
  private static final String[] RESULT_COLUMNS = { "社員番号", "氏名", "支社", "支店名", "部名", "課名" };
  private String url, user, password;

  MasterReader(String url, String user, String password) {
    this.url = url;
    this.user = user;
    this.password = password;
  }

  /**
   * データベースから条件に一致するデータを読み込む
   * @param branchName 支社名(null=無し)
   * @param departmentName 部署名(null=無し)
   * @return 列毎のマップのリスト
   * @throws SQLException データベースアクセスに問題があった場合
   */
  List<Map<String,String>> select(String branchName, String departmentName) throws SQLException {
    //条件
    List<String> paramList = new ArrayList<>();
    StringJoiner where = new StringJoiner(" AND ");
    if(branchName != null) {
      where.add("TM.支社 = ?");
      paramList.add(branchName);
    } else {
      where.add("TM.支社 != ?");
      paramList.add("社外");
    }
    if(departmentName != null) {
      where.add("SH.部名 = ?");
      paramList.add(departmentName);
    }

    return execute(where.toString(), paramList);
  }

  private List<Map<String,String>> execute(String where, List<? extends Object> paramList) throws SQLException {
    //SQL組み立て
    StringBuilder sql = new StringBuilder("SELECT")
        .append(" TM.社員番号")
        .append(",TM.氏名")
        .append(",TM.所属")
        .append(",TM.支社")
        .append(",TM.所属コード")
        .append(",TM.経歴")
        .append(",SH.支店名")
        .append(",SH.部名")
        .append(",SH.課名")
        .append(" FROM t_社員マスタ AS TM INNER JOIN t_所属名称 AS SH ON TM.所属 = SH.所属")
        .append(" WHERE ").append(where)
        .append(" ORDER BY TM.所属コード ASC, TM.経歴 DESC, TM.社員番号 ASC");

    //DB接続・読み込み
    List<Map<String,String>> list = new ArrayList<>();
    try(Connection con = DriverManager.getConnection(url, user, password);
        PreparedStatement pstmt = con.prepareStatement(sql.toString());) {
      for(int i=0; i<paramList.size(); i++) {
        Object o = paramList.get(i);
        if(o instanceof Integer) pstmt.setInt(i+1, (Integer)o);
        else if(o instanceof String) pstmt.setString(i+1, (String)o);
        //More if necessary
      }
      try(ResultSet rs = pstmt.executeQuery();) {
        while(rs.next()) {
          Map<String,String> map = new HashMap<>();
          for(String resultColumn : RESULT_COLUMNS) {
            map.put(resultColumn, rs.getString(resultColumn));
          }
          list.add(map);
        }
      }
    }
    return list;
  }
}
