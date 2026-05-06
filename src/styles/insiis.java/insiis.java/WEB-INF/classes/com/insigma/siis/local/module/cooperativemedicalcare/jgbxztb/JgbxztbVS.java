/*    */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.jgbxztb;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.jgbxztb.JgbxztbDTO;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.jgbxztb.JgbxztbForm;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JgbxztbVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<JgbxztbDTO> jgbxx(String aac147) throws AppException {
/* 20 */     String sql = "select c.aac001,b.aab069,(select AAE180    from JGB_SV_AC04   WHERE AAZ189 = (select MAX(AAZ189)                     from JGB_SV_AC04                    WHERE AAC001 = c.aac001                      AND AAE140 = '120')) aae180 from JGB_SV_AB01 a, JGB_SV_AE10 b, JGB_SV_AC01 c, JGB_SV_AC20 d where a.aab001 = b.aaz001 and c.aac001 = d.aac001 and d.aae140 = 120 and a.aab001 = d.aab001 and d.aac031 = 1 ";
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 34 */     if (!"".equals(aac147) && aac147 != null) {
/* 35 */       sql = String.valueOf(sql) + "and c.aac147 ='" + aac147 + "' ";
/*    */     }
/* 37 */     HBSession sess = HBUtil.getHBSession();
/* 38 */     List<JgbxztbDTO> quert = sess.createSQLQuery(sql).list();
/*    */     
/* 40 */     return quert;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(JgbxztbForm form) throws AppException {
/* 47 */     String msg = "";
/* 48 */     Integer ret = Integer.valueOf(0);
/* 49 */     HBSession session = HBUtil.getHBSession();
/* 50 */     Connection connection = session.connection();
/* 51 */     CallableStatement proc = null;
/*    */     try {
/* 53 */       proc = connection.prepareCall("{ call Sbp_Jgb_Interface_jx.p_SaveUpdateAc04(?,?,?,?,?,?) }");
/* 54 */       proc.setString(1, form.getS_aac001());
/* 55 */       proc.setString(2, form.getP_aac001());
/* 56 */       proc.registerOutParameter(3, 4);
/* 57 */       proc.registerOutParameter(4, 12);
/* 58 */       proc.execute();
/* 59 */       ret = Integer.valueOf(proc.getInt(3));
/* 60 */       msg = proc.getString(4);
/* 61 */     } catch (Exception e) {
/* 62 */       throw new AppException(msg, e);
/*    */     } finally {
/*    */       
/*    */       try {
/* 66 */         if (proc != null) {
/* 67 */           proc.close();
/* 68 */           proc = null;
/*    */         }
/*    */       
/* 71 */       } catch (Exception e) {
/* 72 */         System.out.println(e);
/*    */       } 
/*    */     } 
/* 75 */     if (ret.intValue() < 0)
/* 76 */       throw new AppException(msg); 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\jgbxztb\JgbxztbVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
