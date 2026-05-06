/*     */ package WEB.com.insigma.siis.local.business.ruralmedmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedBackDTO;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureDTO;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac47;
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RuralMedBackBS
/*     */   extends BSSupport
/*     */ {
/*     */   public RuralMedInsureDTO getVillageInfo(Long aac001, Long aae001) throws AppException {
/*  31 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  33 */     Query queryAc47 = sess.createQuery("from Ac47 a where a.aac001=:aac001 and a.aae001=:aae001");
/*  34 */     queryAc47.setLong("aac001", aac001.longValue());
/*  35 */     queryAc47.setLong("aae001", aae001.longValue());
/*  36 */     List<Ac47> listAc47 = queryAc47.list();
/*  37 */     if (listAc47.size() <= 0) {
/*  38 */       throw new AppException("鏈浜哄憳鐨勬柊鍐滃尰淇℃伅锛?);
/*     */     }
/*  40 */     RuralMedInsureDTO ruralmedinsDTO = new RuralMedInsureDTO();
/*  41 */     Ac47 ac47 = listAc47.get(0);
/*  42 */     BeanUtil.propertyCopy(ac47, ruralmedinsDTO);
/*  43 */     Query queryEab009 = sess.createQuery("select a.aaa105 from Aa10 a where a.aaa100='EAZ076' and a.aaa102=:aaa102");
/*  44 */     queryEab009.setString("aaa102", ruralmedinsDTO.getEaz076());
/*  45 */     List<String> listEab009 = queryEab009.list();
/*  46 */     if (listEab009.size() <= 0) {
/*  47 */       throw new AppException("鏈壘鍒扮浉鍏抽晣琛椾俊鎭紒");
/*     */     }
/*  49 */     ruralmedinsDTO.setEab009(listEab009.get(0));
/*  50 */     return ruralmedinsDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RuralMedBackDTO getRuralMedInfo(Long aac001, Long aae001) throws AppException {
/*  61 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  63 */     Query queryAc47 = sess.createQuery("from Ac47 a where a.aac001=:aac001 and a.aae001=:aae001");
/*  64 */     queryAc47.setLong("aac001", aac001.longValue());
/*  65 */     queryAc47.setLong("aae001", aae001.longValue());
/*  66 */     List<Ac47> list = queryAc47.list();
/*  67 */     if (list.size() <= 0) {
/*  68 */       throw new AppException("璇ヤ汉鍛樻湰骞村害鏈繘琛屾柊鍐滃尰鍙備繚锛?);
/*     */     }
/*  70 */     Ac47 ac47 = list.get(0);
/*  71 */     if (ac47.getEaz080().equals("0")) {
/*  72 */       throw new AppException("璇ヤ汉鍛樻湰骞村害鏈敓鎴愭柊鍐滃尰缂磋垂鏁版嵁锛?);
/*     */     }
/*  74 */     if (ac47.getEaz080().equals("2")) {
/*  75 */       throw new AppException("璇ヤ汉鍛樻湰骞村害鏂板啘鍖荤即璐瑰凡閫€杩橈紒");
/*     */     }
/*     */     
/*  78 */     Query queryAc46 = sess.createQuery("select sum(a.aae022) from Ac46 a where a.aae001=:aae001 and a.aac001=:aac001");
/*     */     
/*  80 */     queryAc46.setLong("aac001", aac001.longValue());
/*  81 */     queryAc46.setLong("aae001", aae001.longValue());
/*  82 */     List<Double> aae022list = queryAc46.list();
/*  83 */     if (aae022list.size() <= 0) {
/*  84 */       throw new AppException("璇ヤ汉鍛樻湰骞村害鏈繘琛屾柊鍐滃尰缂磋垂锛?);
/*     */     }
/*  86 */     RuralMedBackDTO ruralmedbackDTO = new RuralMedBackDTO();
/*  87 */     ruralmedbackDTO.setAae022(aae022list.get(0));
/*  88 */     Double ekc001 = Double.valueOf(0.0D);
/*  89 */     Double lx = Double.valueOf(0.0D);
/*     */     try {
/*  91 */       CallableStatement proc = sess.connection().prepareCall(
/*  92 */           "{call Sim_Medicare.p_Computemedaccount(?,?,?,?,?,?)}");
/*  93 */       proc.setLong(1, aac001.longValue());
/*  94 */       proc.setString(2, ac47.getAae140());
/*  95 */       proc.registerOutParameter(3, 8);
/*  96 */       proc.registerOutParameter(4, 8);
/*  97 */       proc.registerOutParameter(5, 4);
/*  98 */       proc.registerOutParameter(6, 12);
/*  99 */       proc.execute();
/* 100 */       ekc001 = Double.valueOf(proc.getDouble(3));
/* 101 */       lx = Double.valueOf(proc.getDouble(4));
/* 102 */       int return_ret = proc.getInt(5);
/* 103 */       String return_msg = proc.getString(6);
/* 104 */       proc.close();
/* 105 */       if (return_ret == -1) {
/* 106 */         throw new AppException(return_msg);
/*     */       }
/* 108 */     } catch (Exception e) {
/* 109 */       throw new AppException("璋冪敤瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/* 111 */     ruralmedbackDTO.setEkc001(ekc001);
/* 112 */     ruralmedbackDTO.setAae239(lx);
/* 113 */     return ruralmedbackDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmedmgmt\bs\RuralMedBackBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
