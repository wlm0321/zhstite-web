/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.common.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.entity.Aa10;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.ConceitedMaintainDTO;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
/*    */ import java.sql.SQLException;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ public class ConceitedMaintainBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<?> query() {
/* 21 */     StringBuffer sql = new StringBuffer();
/* 22 */     sql.append("from Aa10 a where a.aaa100 = 'AKA065' and a.aae100 = '1'");
/* 23 */     HBSession sess = HBUtil.getHBSession();
/* 24 */     Query query = sess.createQuery(sql.toString());
/* 25 */     List<?> list = query.list();
/* 26 */     return list;
/*    */   }
/*    */   
/*    */   public void save(ConceitedMaintainDTO cmdto) throws NumberFormatException, AppException {
/* 30 */     HBSession sess = HBUtil.getHBSession();
/* 31 */     Aa10 aa10 = new Aa10();
/* 32 */     aa10.setAaz093(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ093"))));
/* 33 */     aa10.setAaa100("AKA065");
/* 34 */     aa10.setAaa102(cmdto.getAaa102());
/* 35 */     aa10.setAaa103(cmdto.getAaa103());
/* 36 */     aa10.setAaa104("1");
/* 37 */     aa10.setAaa105(cmdto.getAaa105());
/* 38 */     sess.save(aa10);
/*    */   }
/*    */   
/*    */   public void update(ConceitedMaintainDTO cmdto) throws SQLException, AppException {
/* 42 */     HBSession sess = HBUtil.getHBSession();
/* 43 */     Aa10 aa10 = (Aa10)sess.load(Aa10.class, cmdto.getAaz093());
/* 44 */     aa10.setAaa102(cmdto.getAaa102());
/* 45 */     aa10.setAaa103(cmdto.getAaa103());
/* 46 */     aa10.setAaa105(cmdto.getAaa105());
/* 47 */     sess.update(aa10);
/* 48 */     Connection conn = HBUtil.getHBSession().connection();
/* 49 */     String sxsj = cmdto.getSxsj().replace("-", "");
/* 50 */     CallableStatement proc = conn.prepareCall("{ call Sim_Medicare.P_UpdateZFBL(?,?,?,?,?,?) }");
/* 51 */     proc.setString(1, aa10.getAaa102());
/* 52 */     proc.setString(2, aa10.getAaa105());
/* 53 */     proc.setString(3, sxsj);
/* 54 */     proc.setString(4, 
/* 55 */         SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 56 */     proc.registerOutParameter(5, 4);
/* 57 */     proc.registerOutParameter(6, 12);
/* 58 */     proc.execute();
/* 59 */     if (proc.getInt(5) == -1) {
/* 60 */       throw new AppException(proc.getString(6));
/*    */     }
/* 62 */     if (proc != null)
/* 63 */       proc.close(); 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\common\bs\ConceitedMaintainBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
