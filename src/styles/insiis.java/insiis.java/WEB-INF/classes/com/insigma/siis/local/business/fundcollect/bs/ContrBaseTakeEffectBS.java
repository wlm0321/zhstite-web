/*    */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*    */ import java.sql.CallableStatement;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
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
/*    */ public class ContrBaseTakeEffectBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<KeyAndValueDTO<Long, String>> getOrgIns(Long year) throws AppException {
/* 28 */     HBSession sess = HBUtil.getHBSession();
/* 29 */     Query queryAc04 = sess.createQuery("select distinct a.aaz001 from Ac04 a where eac108=:eac108");
/* 30 */     queryAc04.setString("eac108", "1");
/* 31 */     List<Long> aaz001list = queryAc04.list();
/* 32 */     if (aaz001list.size() <= 0) {
/* 33 */       throw new AppException(year + "骞村害娌℃湁宸插鏍哥殑缂磋垂鍩烘暟鐢虫姤鍙惎鍔?);
/*    */     }
/* 35 */     List<KeyAndValueDTO<Long, String>> list = new ArrayList<KeyAndValueDTO<Long, String>>();
/* 36 */     for (Long i : aaz001list) {
/* 37 */       Query queryAae044 = sess.createQuery("select b.aae044 from Ae10 b where b.aaz001=:aaz001");
/* 38 */       queryAae044.setLong("aaz001", i.longValue());
/* 39 */       List<String> aae044list = queryAae044.list();
/* 40 */       if (aae044list.size() <= 0) {
/* 41 */         throw new AppException("鏈壘鍒扮浉鍏崇殑鍗曚綅淇℃伅");
/*    */       }
/* 43 */       String aae044 = ((String)aae044list.get(0)).toString();
/* 44 */       KeyAndValueDTO<Long, String> dto = new KeyAndValueDTO();
/* 45 */       dto.setKey(i);
/* 46 */       dto.setValue(aae044);
/* 47 */       list.add(dto);
/*    */     } 
/* 49 */     return list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void takeeffectContrBase(Long year, Long aaz001) throws AppException {
/* 59 */     HBSession sess = HBUtil.getHBSession();
/*    */     try {
/* 61 */       CallableStatement proc = sess.connection().prepareCall(
/* 62 */           "{call SBP_FUNDCOLLECT.p_Contrbaseorgtakeeffect(?,?,?,?)}");
/* 63 */       proc.setLong(1, year.longValue());
/* 64 */       proc.setLong(2, aaz001.longValue());
/* 65 */       proc.registerOutParameter(3, 4);
/* 66 */       proc.registerOutParameter(4, 12);
/* 67 */       proc.execute();
/* 68 */       int return_ret = proc.getInt(3);
/* 69 */       String return_msg = proc.getString(4);
/* 70 */       proc.close();
/* 71 */       if (return_ret == -1) {
/* 72 */         throw new AppException(return_msg);
/*    */       }
/* 74 */     } catch (Exception e) {
/* 75 */       throw new AppException("璋冪敤瀛樺偍杩囩▼寮傚父", e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\ContrBaseTakeEffectBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
