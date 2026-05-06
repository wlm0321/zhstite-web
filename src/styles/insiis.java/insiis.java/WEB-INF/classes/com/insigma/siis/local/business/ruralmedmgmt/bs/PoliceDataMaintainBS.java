/*     */ package WEB.com.insigma.siis.local.business.ruralmedmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureDTO;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac06;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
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
/*     */ public class PoliceDataMaintainBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<RuralMedInsureDTO> getPoliceData(String eaz088, String aae135, String aac003) throws AppException {
/*  33 */     HBSession sess = HBUtil.getHBSession();
/*  34 */     String hql = "from Ac06 a where ";
/*  35 */     if (eaz088 != null && !eaz088.equals("")) {
/*  36 */       hql = String.valueOf(hql) + "eaz088=:eaz088";
/*     */     }
/*  38 */     else if (aae135 != null && !aae135.equals("")) {
/*  39 */       hql = String.valueOf(hql) + "aae135=:aae135";
/*     */     }
/*  41 */     else if (aac003 != null && !aac003.equals("")) {
/*  42 */       hql = String.valueOf(hql) + "aac003=:aac003";
/*     */     } 
/*  44 */     Query query = sess.createQuery(hql);
/*  45 */     if (eaz088 != null && !eaz088.equals("")) {
/*  46 */       query.setString("eaz088", eaz088);
/*     */     }
/*  48 */     else if (aae135 != null && !aae135.equals("")) {
/*  49 */       query.setString("aae135", aae135);
/*     */     }
/*  51 */     else if (aac003 != null && !aac003.equals("")) {
/*  52 */       query.setString("aac003", aac003);
/*     */     } 
/*  54 */     List<Ac06> Ac06list = query.list();
/*  55 */     if (Ac06list.size() <= 0) {
/*  56 */       throw new AppException("鏈壘鍒扮浉鍏充汉鍛樹俊鎭紒");
/*     */     }
/*  58 */     List<RuralMedInsureDTO> list = new ArrayList<RuralMedInsureDTO>();
/*  59 */     for (Ac06 i : Ac06list) {
/*  60 */       RuralMedInsureDTO dto = new RuralMedInsureDTO();
/*  61 */       CopyIgnoreProperty.copy(i, dto);
/*  62 */       Query query_Eab009 = sess.createQuery("select a.aaa105 from Aa10 a where a.aaa100='EAZ076' and a.aaa102=:eaz076");
/*  63 */       query_Eab009.setString("eaz076", dto.getEaz076());
/*  64 */       List<String> list_Eab009 = query_Eab009.list();
/*  65 */       if (list_Eab009.size() > 0) {
/*  66 */         dto.setEab009(list_Eab009.get(0));
/*     */       }
/*  68 */       list.add(dto);
/*     */     } 
/*  70 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkIdCardRepeated(String aae135, Long aae001) throws AppException {
/*  80 */     HBSession sess = HBUtil.getHBSession();
/*  81 */     Query query = sess.createQuery("from Ac06 a where a.aae135=:aae135 and a.aae001=:aae001");
/*  82 */     query.setString("aae135", aae135);
/*  83 */     query.setLong("aae001", aae001.longValue());
/*  84 */     if (query.list().size() <= 0) {
/*  85 */       return false;
/*     */     }
/*     */     
/*  88 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkIdCardRepeated(String aae135) throws AppException {
/*  98 */     HBSession sess = HBUtil.getHBSession();
/*  99 */     Query query = sess.createQuery("from Ac06 a where a.aae135=:aae135");
/* 100 */     query.setString("aae135", aae135);
/* 101 */     if (query.list().size() <= 0) {
/* 102 */       return false;
/*     */     }
/*     */     
/* 105 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> getEaz077(String eaz076, Long aae001) throws AppException {
/* 116 */     HBSession sess = HBUtil.getHBSession();
/* 117 */     Query query = sess.createQuery("select a.eaz077, b.aaa103 from Aa10 b, Ea07 a where b.aaa100='EAZ077' and a.eaz077=b.aaa102 and a.eaz076=:eaz076 and a.aae001=:aae001");
/* 118 */     query.setString("eaz076", eaz076);
/* 119 */     query.setLong("aae001", aae001.longValue());
/* 120 */     Iterator<?> iterator = query.iterate();
/* 121 */     List<KeyAndValueDTO<String, String>> list = new ArrayList<KeyAndValueDTO<String, String>>();
/* 122 */     if (iterator.hasNext()) {
/* 123 */       while (iterator.hasNext()) {
/* 124 */         Object[] obj = (Object[])iterator.next();
/* 125 */         KeyAndValueDTO<String, String> dto = new KeyAndValueDTO();
/* 126 */         dto.setKey(obj[0]);
/* 127 */         dto.setValue(obj[1]);
/* 128 */         list.add(dto);
/*     */       } 
/*     */     } else {
/* 131 */       throw new AppException("鏈壘鍒板搴旂殑琛楄矾宸蜂俊鎭紒");
/*     */     } 
/* 133 */     return list;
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
/*     */   public RuralMedInsureDTO getPoliceData(String aae135, Long aae001) throws AppException {
/* 163 */     HBSession sess = HBUtil.getHBSession();
/* 164 */     String hql = "from Ac06 a where a.aae135=:aae135 and a.aae001=:aae001";
/* 165 */     Query query = sess.createQuery(hql);
/* 166 */     query.setString("aae135", aae135);
/* 167 */     query.setLong("aae001", aae001.longValue());
/* 168 */     List<Ac06> Ac06list = query.list();
/* 169 */     if (Ac06list.size() <= 0) {
/* 170 */       throw new AppException("鏈壘鍒扮浉鍏充汉鍛樹俊鎭紒");
/*     */     }
/* 172 */     RuralMedInsureDTO dto = new RuralMedInsureDTO();
/* 173 */     BeanUtil.propertyCopy(Ac06list.get(0), dto);
/* 174 */     Query queryEab009 = sess.createQuery("select a.aaa105 from Aa10 a where a.aaa100='EAZ076' and a.aaa102=:aaa102");
/* 175 */     queryEab009.setString("aaa102", dto.getEaz076());
/* 176 */     List<String> listEab009 = queryEab009.list();
/* 177 */     if (listEab009.size() <= 0) {
/* 178 */       throw new AppException("鏈壘鍒扮浉鍏抽晣琛椾俊鎭紒");
/*     */     }
/* 180 */     dto.setEab009(listEab009.get(0));
/* 181 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<String> getEaz076(String eab009) throws AppException {
/* 186 */     HBSession sess = HBUtil.getHBSession();
/* 187 */     Query query = sess.createQuery("select a.aaa102 from Aa10 a where a.aaa100='EAZ076' and a.aaa105=:eab009");
/* 188 */     query.setString("eab009", eab009);
/* 189 */     List<String> list = query.list();
/* 190 */     if (list.size() <= 0) {
/* 191 */       return null;
/*     */     }
/* 193 */     List<String> listEaz076 = new ArrayList<String>();
/* 194 */     listEaz076.addAll(list);
/* 195 */     return listEaz076;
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
/*     */   public List<RuralMedInsureDTO> getPoliceData(Long aae001, String eaz088, String aae135, String aac003) throws AppException {
/* 208 */     HBSession sess = HBUtil.getHBSession();
/* 209 */     String hql = "from Ac06 a where ";
/* 210 */     if (eaz088 != null && !eaz088.equals("")) {
/* 211 */       hql = String.valueOf(hql) + "eaz088=:eaz088";
/*     */     }
/* 213 */     else if (aae135 != null && !aae135.equals("")) {
/* 214 */       hql = String.valueOf(hql) + "aae135=:aae135";
/*     */     }
/* 216 */     else if (aac003 != null && !aac003.equals("")) {
/* 217 */       hql = String.valueOf(hql) + "aac003=:aac003";
/*     */     } 
/* 219 */     hql = String.valueOf(hql) + " and aae001=:aae001";
/* 220 */     Query query = sess.createQuery(hql);
/* 221 */     if (eaz088 != null && !eaz088.equals("")) {
/* 222 */       query.setString("eaz088", eaz088);
/*     */     }
/* 224 */     else if (aae135 != null && !aae135.equals("")) {
/* 225 */       query.setString("aae135", aae135);
/*     */     }
/* 227 */     else if (aac003 != null && !aac003.equals("")) {
/* 228 */       query.setString("aac003", aac003);
/*     */     } 
/* 230 */     query.setLong("aae001", aae001.longValue());
/* 231 */     List<Ac06> Ac06list = query.list();
/* 232 */     if (Ac06list.size() <= 0) {
/* 233 */       throw new AppException("鏈壘鍒扮浉鍏充汉鍛樹俊鎭紒");
/*     */     }
/* 235 */     List<RuralMedInsureDTO> list = new ArrayList<RuralMedInsureDTO>();
/* 236 */     for (Ac06 i : Ac06list) {
/* 237 */       RuralMedInsureDTO dto = new RuralMedInsureDTO();
/* 238 */       CopyIgnoreProperty.copy(i, dto);
/* 239 */       Query query_Eab009 = sess.createQuery("select a.aaa105 from Aa10 a where a.aaa100='EAZ076' and a.aaa102=:eaz076");
/* 240 */       query_Eab009.setString("eaz076", dto.getEaz076());
/* 241 */       List<String> list_Eab009 = query_Eab009.list();
/* 242 */       if (list_Eab009.size() > 0) {
/* 243 */         dto.setEab009(list_Eab009.get(0));
/*     */       }
/* 245 */       list.add(dto);
/*     */     } 
/* 247 */     return list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmedmgmt\bs\PoliceDataMaintainBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
