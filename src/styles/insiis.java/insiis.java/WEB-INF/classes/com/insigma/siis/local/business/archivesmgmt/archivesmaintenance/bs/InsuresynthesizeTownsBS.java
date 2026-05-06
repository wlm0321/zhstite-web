/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InsuresynthesizeTownsBS
/*     */   extends BSSupport
/*     */ {
/*     */   public boolean checkPersonInsuredInStraightpipeunits(Long aac001) throws AppException {
/*  64 */     HBSession sess = HBUtil.getHBSession();
/*  65 */     StringBuffer sql = new StringBuffer();
/*  66 */     sql.append("Select a.aac001 From Ac20ac25 a,ab01 b Where a.aaz001=b.aaz001 And b.eab014='6' and a.aac001=" + aac001);
/*  67 */     CommonQueryBS query = new CommonQueryBS();
/*  68 */     query.setConnection(sess.connection());
/*  69 */     query.setQuerySQL(sql.toString());
/*  70 */     Vector<?> vector = query.query();
/*  71 */     Iterator<?> iterator = vector.iterator();
/*  72 */     if (iterator.hasNext()) {
/*  73 */       return true;
/*     */     }
/*  75 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkPersonInsuredInStraightpipeunits2(String aae135) throws AppException {
/*  85 */     HBSession sess = HBUtil.getHBSession();
/*  86 */     StringBuffer sql = new StringBuffer();
/*  87 */     sql.append("Select a.aac001 From Ac20ac25 a,ab01 b,ac01 c Where a.aac001=c.aac001 And a.aaz001=b.aaz001 And b.eab014='6' and c.aae135='" + aae135 + "'");
/*  88 */     CommonQueryBS query = new CommonQueryBS();
/*  89 */     query.setConnection(sess.connection());
/*  90 */     query.setQuerySQL(sql.toString());
/*  91 */     Vector<?> vector = query.query();
/*  92 */     Iterator<?> iterator = vector.iterator();
/*  93 */     if (iterator.hasNext()) {
/*  94 */       return true;
/*     */     }
/*  96 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void judgeStraightpipeunits(Long aaz001) throws AppException {
/* 104 */     HBSession sess = HBUtil.getHBSession();
/* 105 */     Query queryAb01 = sess.createQuery(" from Ab01 where eab014='6' and aaz001=:aaz001");
/* 106 */     queryAb01.setLong("aaz001", aaz001.longValue());
/* 107 */     List<Ab01> ab01List = queryAb01.list();
/* 108 */     if (ab01List.size() <= 0)
/*     */     {
/*     */       
/* 111 */       throw new AppException("璇ュ崟浣嶄笉鏄洿绠″崟浣?);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public String checkAac003AndAae135(String aac003, String aae135) throws AppException {
/* 117 */     HBSession sess = HBUtil.getHBSession();
/* 118 */     Query queryAc01 = sess.createQuery("from Ac01 where aae135=:aae135");
/* 119 */     queryAc01.setString("aae135", aae135.trim());
/* 120 */     List<Ac01> ac01List = queryAc01.list();
/* 121 */     if (ac01List.size() == 1) {
/* 122 */       Query queryAc01_2 = sess.createQuery("from Ac01 where aac003=:aac003 and aae135=:aae135");
/* 123 */       queryAc01_2.setString("aac003", aac003.trim());
/* 124 */       queryAc01_2.setString("aae135", aae135.trim());
/* 125 */       List<Ac01> ac01_2List = queryAc01_2.list();
/* 126 */       if (ac01_2List.size() > 0) {
/* 127 */         return "2";
/*     */       }
/* 129 */       return "1";
/*     */     } 
/* 131 */     if (ac01List.size() == 0) {
/* 132 */       return "0";
/*     */     }
/* 134 */     return "0";
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\InsuresynthesizeTownsBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
