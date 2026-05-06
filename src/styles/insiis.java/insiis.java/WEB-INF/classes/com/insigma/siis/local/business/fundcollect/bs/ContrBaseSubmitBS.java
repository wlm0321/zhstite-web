/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac04;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.ContrBaseSubmitDTO;
/*     */ import java.util.ArrayList;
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
/*     */ public class ContrBaseSubmitBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<ContrBaseSubmitDTO> getBaseByAaz001(Long aaz001) throws AppException {
/*  32 */     HBSession sess = HBUtil.getHBSession();
/*  33 */     Query queryAb02 = sess.createQuery("from Ab02 a where a.aaz001=:aaz001 and a.aab051=:aab051");
/*  34 */     queryAb02.setLong("aaz001", aaz001.longValue());
/*  35 */     queryAb02.setString("aab051", "1");
/*  36 */     if (queryAb02.list().size() <= 0) {
/*  37 */       throw new AppException("璇ュ崟浣嶄笉鍦ㄦ甯稿弬淇?);
/*     */     }
/*     */     
/*  40 */     Query queryAac001 = sess.createQuery("select distinct a.aac001 from Ac20 a where a.aaz001=:aaz001 and aac031=:aac031");
/*  41 */     queryAac001.setLong("aaz001", aaz001.longValue());
/*  42 */     queryAac001.setString("aac031", "1");
/*  43 */     List<Long> aac001list = queryAac001.list();
/*  44 */     if (aac001list.size() <= 0) {
/*  45 */       throw new AppException("鏈壘鍒拌鍗曚綅涓嬬殑浜哄憳淇℃伅");
/*     */     }
/*  47 */     List<ContrBaseSubmitDTO> list = new ArrayList<ContrBaseSubmitDTO>();
/*  48 */     for (Long i : aac001list) {
/*  49 */       ContrBaseSubmitDTO contrbasesubmitDTO = new ContrBaseSubmitDTO();
/*  50 */       contrbasesubmitDTO.setAac001(i);
/*     */       
/*  52 */       Query queryAc20 = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aaz001=:aaz001 and a.aac031=:aac031 and (aae140='10' or aae140='11' or aae140='20' or aae140='30' or aae140='40') and rownum=1");
/*     */       
/*  54 */       queryAc20.setLong("aac001", i.longValue());
/*  55 */       queryAc20.setLong("aaz001", aaz001.longValue());
/*  56 */       queryAc20.setString("aac031", "1");
/*  57 */       List<Ac20> Ac20list = queryAc20.list();
/*  58 */       if (Ac20list.size() > 0) {
/*  59 */         Ac20 ac20 = Ac20list.get(0);
/*  60 */         contrbasesubmitDTO.setAaz157(ac20.getAaz157());
/*     */ 
/*     */         
/*  63 */         Query queryAc01 = sess.createQuery("from Ac01 a where a.aac001=:aac001");
/*  64 */         queryAc01.setLong("aac001", i.longValue());
/*  65 */         Ac01 ac01 = queryAc01.list().get(0);
/*  66 */         contrbasesubmitDTO.setEac001(ac01.getEac001());
/*  67 */         contrbasesubmitDTO.setAac003(ac01.getAac003());
/*  68 */         contrbasesubmitDTO.setAae135(ac01.getAae135());
/*  69 */         list.add(contrbasesubmitDTO);
/*     */       } 
/*     */     } 
/*  72 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Double> getMinBase(Long aae003, List<Long> aaz157list) throws AppException {
/*  83 */     HBSession sess = HBUtil.getHBSession();
/*  84 */     YearPolicyParaBS bs = new YearPolicyParaBS();
/*  85 */     List<Double> aae180list = new ArrayList<Double>();
/*  86 */     for (Long i : aaz157list) {
/*     */       
/*  88 */       Query queryEaa016 = sess.createQuery("select a.eaa016 from Aa06 a where a.aaz136 in (select b.aaz136 from Aa05 b where b.aaz289 in (select c.aaz289 from Ac20 c where c.aaz157=:aaz157))");
/*     */       
/*  90 */       queryEaa016.setLong("aaz157", i.longValue());
/*  91 */       if (queryEaa016.list().size() <= 0) {
/*  92 */         throw new AppException("鏈壘鍒颁笅闄愬熀鏁帮紒");
/*     */       }
/*  94 */       String eaa022 = queryEaa016.list().get(0);
/*  95 */       Double aae180 = Double.valueOf(bs.getYearPolicyPara(eaa022, aae003));
/*  96 */       aae180list.add(aae180);
/*     */     } 
/*  98 */     return aae180list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Double> getMaxBase(Long aae003, List<Long> aaz157list) throws AppException {
/* 109 */     HBSession sess = HBUtil.getHBSession();
/* 110 */     YearPolicyParaBS bs = new YearPolicyParaBS();
/* 111 */     List<Double> aae180list = new ArrayList<Double>();
/* 112 */     for (Long i : aaz157list) {
/*     */       
/* 114 */       Query queryEaa015 = sess.createQuery("select a.eaa015 from Aa06 a where a.aaz136 in (select b.aaz136 from Aa05 b where b.aaz289 in (select c.aaz289 from Ac20 c where c.aaz157=:aaz157))");
/*     */       
/* 116 */       queryEaa015.setLong("aaz157", i.longValue());
/* 117 */       if (queryEaa015.list().size() <= 0) {
/* 118 */         throw new AppException("鏈壘鍒颁笂闄愬熀鏁帮紒");
/*     */       }
/* 120 */       String eaa022 = queryEaa015.list().get(0);
/* 121 */       Double aae180 = Double.valueOf(bs.getYearPolicyPara(eaa022, aae003));
/* 122 */       aae180list.add(aae180);
/*     */     } 
/* 124 */     return aae180list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<ContrBaseSubmitDTO> getSubmitBase(Long aaz001) throws AppException {
/* 135 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 137 */     Query queryAc04 = sess.createQuery("from Ac04 a where a.aaz001=:aaz001");
/* 138 */     queryAc04.setLong("aaz001", aaz001.longValue());
/* 139 */     List<Ac04> ac04list = queryAc04.list();
/* 140 */     if (ac04list.size() <= 0) {
/* 141 */       throw new AppException("鏈壘鍒拌鍗曚綅鐨勫勾搴︾即璐瑰熀鏁扮敵鎶ヤ俊鎭?);
/*     */     }
/* 143 */     List<ContrBaseSubmitDTO> list = new ArrayList<ContrBaseSubmitDTO>();
/* 144 */     for (Ac04 i : ac04list) {
/* 145 */       ContrBaseSubmitDTO contrbaseDTO = new ContrBaseSubmitDTO();
/* 146 */       BeanUtil.propertyCopy(i, contrbaseDTO);
/*     */       
/* 148 */       Query queryAc01 = sess.createQuery("from Ac01 a where a.aac001=:aac001");
/* 149 */       queryAc01.setLong("aac001", contrbaseDTO.getAac001().longValue());
/* 150 */       Ac01 ac01 = queryAc01.list().get(0);
/* 151 */       contrbaseDTO.setAac003(ac01.getAac003());
/* 152 */       contrbaseDTO.setAae135(ac01.getAae135());
/* 153 */       contrbaseDTO.setEac001(ac01.getEac001());
/* 154 */       list.add(contrbaseDTO);
/*     */     } 
/* 156 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Long> getAaz157byEac001(List<Long> eac001list) throws AppException {
/* 167 */     HBSession sess = HBUtil.getHBSession();
/* 168 */     List<Long> aaz157list = new ArrayList<Long>();
/* 169 */     for (Long i : eac001list) {
/* 170 */       Query queryAaz157 = sess.createQuery("select a.aaz157 from Ac20 a where a.aac001 in (select b.aac001 from Ac01 b where b.eac001=:eac001) and a.aac031=:aac031 and rownum=1");
/*     */       
/* 172 */       queryAaz157.setLong("eac001", i.longValue());
/* 173 */       queryAaz157.setString("aac031", "1");
/* 174 */       List<Long> list = queryAaz157.list();
/* 175 */       if (list.size() <= 0) {
/* 176 */         throw new AppException("鏈壘鍒扮ぞ淇濈紪鍙蜂负" + i + "鐨勪汉鍛樺弬淇濅俊鎭?);
/*     */       }
/* 178 */       Long aaz157 = list.get(0);
/* 179 */       aaz157list.add(aaz157);
/*     */     } 
/* 181 */     return aaz157list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Long> getAac001byEac001(List<Long> eac001list) throws AppException {
/* 191 */     HBSession sess = HBUtil.getHBSession();
/* 192 */     List<Long> aac001list = new ArrayList<Long>();
/* 193 */     for (Long i : eac001list) {
/* 194 */       Query queryAac001 = sess.createQuery("select a.aac001 from Ac01 a where a.eac001=:eac001");
/* 195 */       queryAac001.setLong("eac001", i.longValue());
/* 196 */       List<Long> list = queryAac001.list();
/* 197 */       if (list.size() <= 0) {
/* 198 */         throw new AppException("鏈壘鍒扮ぞ淇濈紪鐮佷负" + i + "鐨勪汉鍛樹俊鎭?);
/*     */       }
/* 200 */       Long aac001 = list.get(0);
/* 201 */       aac001list.add(aac001);
/*     */     } 
/* 203 */     return aac001list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\ContrBaseSubmitBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
