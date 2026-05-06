/*    */ package WEB.com.insigma.siis.local.business.ruralmedmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureDTO;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac06;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac47;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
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
/*    */ public class RuralMedTypeAlterBS
/*    */   extends BSSupport
/*    */ {
/*    */   public RuralMedInsureDTO getRuralMedInfo(Long aac001, Long aae001) throws AppException {
/* 29 */     HBSession sess = HBUtil.getHBSession();
/* 30 */     Query query = sess.createQuery("from Ac47 a where a.aac001=:aac001 and a.aae001=:aae001");
/* 31 */     query.setLong("aac001", aac001.longValue());
/*    */     
/* 33 */     query.setLong("aae001", aae001.longValue());
/* 34 */     if (query.list().size() <= 0) {
/* 35 */       throw new AppException("鏈壘鍒拌浜哄憳鍙備繚淇℃伅");
/*    */     }
/* 37 */     List<Ac47> Ac47list = query.list();
/* 38 */     RuralMedInsureDTO ruralmedInsureDTO = new RuralMedInsureDTO();
/* 39 */     CopyIgnoreProperty.copy(Ac47list.get(0), ruralmedInsureDTO);
/* 40 */     Query queryEab009 = sess.createQuery("select a.aaa105 from Aa10 a where a.aaa100='EAZ076' and a.aaa102=:aaa102");
/* 41 */     queryEab009.setString("aaa102", ruralmedInsureDTO.getEaz076());
/* 42 */     List<String> listEab009 = queryEab009.list();
/* 43 */     if (listEab009.size() <= 0) {
/* 44 */       throw new AppException("鏈壘鍒扮浉鍏抽晣琛椾俊鎭紒");
/*    */     }
/* 46 */     ruralmedInsureDTO.setEab009(listEab009.get(0));
/* 47 */     Query queryAc06 = sess.createQuery("from Ac06 a where a.aae135 = (select b.aae135 from Ac01 b where b.aac001=:aac001) and a.aae001=:aae001");
/* 48 */     queryAc06.setLong("aac001", aac001.longValue());
/* 49 */     queryAc06.setLong("aae001", aae001.longValue());
/* 50 */     List<Ac06> listAc06 = queryAc06.list();
/* 51 */     if (listAc06.size() <= 0) {
/* 52 */       throw new AppException("鏈壘鍒拌浜哄憳鐨勫叕瀹夋暟鎹?);
/*    */     }
/* 54 */     Ac06 ac06 = listAc06.get(0);
/* 55 */     ruralmedInsureDTO.setAaa156(ac06.getAaa156());
/* 56 */     ruralmedInsureDTO.setEaz088(ac06.getEaz088());
/* 57 */     ruralmedInsureDTO.setEaz079(ac06.getEaz079());
/* 58 */     return ruralmedInsureDTO;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmedmgmt\bs\RuralMedTypeAlterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
