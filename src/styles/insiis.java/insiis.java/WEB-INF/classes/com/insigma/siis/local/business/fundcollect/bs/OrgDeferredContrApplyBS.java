/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.OrgPerInfoDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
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
/*     */ public class OrgDeferredContrApplyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<OrgPerInfoDTO> getPersonnelInsuranceInfo(Long aaz001, String aae140) throws AppException {
/*  31 */     HBSession sess = HBUtil.getHBSession();
/*  32 */     Query queryAc20 = sess.createQuery("select a.aaz157, a.aac001, b.aac003, b.eac001, a.aae180, a.aab033 from Ac20 a, Ac01 b where a.aaz001=:aaz001 and a.aae140=:aae140 and a.aac031=:aac031 and a.aac001=b.aac001");
/*     */     
/*  34 */     queryAc20.setLong("aaz001", aaz001.longValue());
/*  35 */     queryAc20.setString("aae140", aae140);
/*  36 */     queryAc20.setString("aac031", "1");
/*  37 */     List<OrgPerInfoDTO> list = new ArrayList<OrgPerInfoDTO>();
/*  38 */     Iterator<?> iterator = queryAc20.iterate();
/*  39 */     Long aaz157 = null;
/*  40 */     Long aac001 = null;
/*  41 */     String aac003 = null;
/*  42 */     String eac001 = null;
/*  43 */     Double aae180 = null;
/*  44 */     String aab033 = null;
/*  45 */     if (iterator.hasNext()) {
/*  46 */       while (iterator.hasNext()) {
/*  47 */         Object[] obj = (Object[])iterator.next();
/*  48 */         aaz157 = (Long)obj[0];
/*  49 */         aac001 = (Long)obj[1];
/*  50 */         aac003 = (String)obj[2];
/*  51 */         eac001 = (String)obj[3];
/*  52 */         aae180 = (Double)obj[4];
/*  53 */         aab033 = (String)obj[5];
/*  54 */         OrgPerInfoDTO dto = new OrgPerInfoDTO();
/*  55 */         dto.setAaz157(aaz157);
/*  56 */         dto.setAac001(aac001);
/*  57 */         dto.setEac001(eac001);
/*  58 */         dto.setAac003(aac003);
/*  59 */         dto.setAae140(aae140);
/*  60 */         dto.setAae180(aae180);
/*  61 */         dto.setAab033(aab033);
/*  62 */         list.add(dto);
/*     */       } 
/*     */     } else {
/*  65 */       throw new AppException("鏈壘鍒颁汉鍛樹俊鎭紒");
/*     */     } 
/*  67 */     return list;
/*     */   }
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
/*     */   public Long get(Long aaz001, Long aac001) throws AppException {
/* 102 */     HBSession sess = HBUtil.getHBSession();
/* 103 */     Query query = sess.createQuery("select a.aaz157 from Ac20 a where a.aaz001=:aaz001 and a.aac001=:aac001 and aae140=:aae140 and a.aac031=:aac031");
/* 104 */     query.setLong("aaz001", aaz001.longValue());
/* 105 */     query.setLong("aac001", aac001.longValue());
/* 106 */     query.setString("aae140", "21");
/* 107 */     query.setString("aac031", "1");
/* 108 */     List<Long> list = query.list();
/* 109 */     if (list.size() <= 0) {
/* 110 */       Query queryAc01 = sess.createQuery("select b.aac003 from Ac01 b where aac001=:aac001");
/* 111 */       queryAc01.setLong("aac001", aac001.longValue());
/* 112 */       String aac003 = queryAc01.list().get(0).toString();
/* 113 */       throw new AppException(String.valueOf(aac003) + "鏈弬鍔犲ぇ鐥咃紒");
/*     */     } 
/* 115 */     return list.get(0);
/*     */   }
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
/*     */   public List<Long> getPerson(Long aaz001, String aae140, Long aae041, Long aae042) throws AppException {
/* 129 */     HBSession sess = HBUtil.getHBSession();
/* 130 */     CommonQueryBS query = new CommonQueryBS();
/* 131 */     query.setConnection(sess.connection());
/* 132 */     String sql = "select distinct(b.aac001) aac001 from ac20 a, ac43 b where a.aac001=b.aac001 and a.aae140=b.aae140 and a.aae140=" + 
/* 133 */       aae140 + 
/* 134 */       " and a.aac031='1' and a.aaz001=" + aaz001 + " and b.aae003 between " + aae041 + " and " + aae042;
/* 135 */     query.setQuerySQL(sql);
/* 136 */     Vector<?> vector = query.query();
/* 137 */     Iterator<?> iterator = vector.iterator();
/* 138 */     List<Long> list = new ArrayList<Long>();
/* 139 */     if (iterator.hasNext()) {
/* 140 */       while (iterator.hasNext()) {
/* 141 */         HashMap tmp = (HashMap)iterator.next();
/* 142 */         list.add(Long.valueOf(tmp.get("aac001").toString()));
/*     */       } 
/*     */     } else {
/* 145 */       return null;
/*     */     } 
/* 147 */     return list;
/*     */   }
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
/*     */   public Long getAaz001(Long aaz157) throws AppException {
/* 178 */     HBSession sess = HBUtil.getHBSession();
/* 179 */     Query query = sess.createQuery("select b.aaz001 from Ac20 b where b.aaz157=:aaz157");
/* 180 */     query.setLong("aaz157", aaz157.longValue());
/* 181 */     List<Long> list = query.list();
/* 182 */     if (list.size() <= 0) {
/* 183 */       throw new AppException("鎵句笉鍒板崟浣岻D");
/*     */     }
/* 185 */     return list.get(0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAab033(String aae140, Long aaz001) throws AppException {
/* 197 */     HBSession sess = HBUtil.getHBSession();
/* 198 */     Query query = sess.createQuery("select a.aab033 from Ab02 a where a.aab051='1' and a.aae140=:aae140 and a.aaz001=:aaz001");
/*     */     
/* 200 */     query.setLong("aaz001", aaz001.longValue());
/* 201 */     query.setString("aae140", aae140);
/* 202 */     List<String> list = query.list();
/* 203 */     if (list.size() <= 0) {
/* 204 */       throw new AppException("鎵句笉鍒板崟浣嶇殑璇ラ櫓绉嶅緛鏀舵柟寮?);
/*     */     }
/* 206 */     return list.get(0);
/*     */   }
/*     */ 
/*     */   
/*     */   public void check(Long aaz157) throws AppException {
/* 211 */     HBSession sess = HBUtil.getHBSession();
/* 212 */     Query query = sess.createQuery("select a from Ac43 a, Ac20 b where a.aac001=b.aac001 and a.aae140='10' and a.aaa115='4' and b.aaz157=:aaz157");
/*     */     
/* 214 */     query.setLong("aaz157", aaz157.longValue());
/* 215 */     List<Ac43> list = query.list();
/* 216 */     if (!list.isEmpty())
/* 217 */       throw new AppException("璇ヤ汉鍛樹负鍓嶈ˉ浜哄憳锛屼笉鍏佽浜?6000锛?); 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\OrgDeferredContrApplyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
