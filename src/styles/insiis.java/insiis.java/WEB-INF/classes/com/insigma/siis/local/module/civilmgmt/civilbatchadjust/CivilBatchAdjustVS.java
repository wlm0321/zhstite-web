/*     */ package WEB.com.insigma.siis.local.module.civilmgmt.civilbatchadjust;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.comm.entity.Aa10;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.civilmgmt.civilbatchadjust.CivilBatchAdjustBS;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc1;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc3;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.module.civilmgmt.civilbatchadjust.CivilBatchAdjustDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.oldinforeg.OldInfoRegFormDTO;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Calendar;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CivilBatchAdjustVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<Aa10> getUserAreaList(String userid) throws AppException {
/*  33 */     return (new CivilBatchAdjustBS()).takeUserAreaList(userid);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CivilBatchAdjustDTO getStandard() throws AppException {
/*  44 */     CivilBatchAdjustDTO dto = new CivilBatchAdjustDTO();
/*  45 */     HBSession session = HBUtil.getHBSession();
/*  46 */     String sql = "select eaa022,eaa023 from aa02 t where t.eaa022 in ('800', '801') and t.eaa021 =(select max(eaa021) from aa02 a where a.eaa022 in ('800', '801'))";
/*  47 */     List<Object[]> it = session.createSQLQuery(sql).list();
/*  48 */     if (it != null && it.size() > 0) {
/*  49 */       Object[] obj1 = it.get(0);
/*  50 */       if (obj1 != null) {
/*  51 */         if (obj1[0].toString().equals("800")) {
/*  52 */           dto.setHkc183(new Double(obj1[1].toString()));
/*  53 */         } else if (obj1[0].toString().equals("801")) {
/*  54 */           dto.setHkc182(new Double(obj1[1].toString()));
/*     */         } 
/*     */       }
/*     */ 
/*     */       
/*  59 */       Object[] obj2 = it.get(1);
/*  60 */       if (obj2 != null) {
/*  61 */         if (obj2[0].toString().equals("800")) {
/*  62 */           dto.setHkc183(new Double(obj2[1].toString()));
/*  63 */         } else if (obj2[0].toString().equals("801")) {
/*  64 */           dto.setHkc182(new Double(obj2[1].toString()));
/*     */         }
/*     */       
/*     */       }
/*     */     } else {
/*     */       
/*  70 */       throw new AppException("鑾峰彇鏈€鏂颁綆淇濇爣鍑嗗け璐?");
/*     */     } 
/*  72 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OldInfoRegFormDTO calc(String sql) throws AppException {
/*  83 */     OldInfoRegFormDTO dto = new OldInfoRegFormDTO();
/*  84 */     HBSession session = HBUtil.getHBSession();
/*  85 */     List<Object[]> it = session.createSQLQuery(sql).list();
/*  86 */     if (it != null && it.size() > 0) {
/*  87 */       Object[] obj = it.get(0);
/*  88 */       if (obj != null) {
/*  89 */         dto.setHkc014(obj[0].toString());
/*  90 */         dto.setHkc176(new Long(obj[1].toString()));
/*  91 */         dto.setHkc077(new Double(obj[2].toString()));
/*     */       } 
/*     */     } 
/*  94 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(CivilBatchAdjustDTO dto) throws AppException {
/* 104 */     HBSession sess = HBUtil.getHBSession();
/* 105 */     Long aaz002 = Long.valueOf(0L);
/* 106 */     String eae003 = "";
/* 107 */     String aaa036 = "";
/* 108 */     String xm = "";
/* 109 */     String sfz = "";
/* 110 */     Long hCount = Long.valueOf(0L);
/*     */     try {
/* 112 */       aaz002 = BusinessLogBS.initializeBusLog("H00038", "2");
/*     */     }
/* 114 */     catch (Exception e) {
/* 115 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/*     */     
/*     */     try {
/* 119 */       CommonQueryBS query = new CommonQueryBS();
/* 120 */       query.setConnection(sess.connection());
/* 121 */       String sqlAll = dto.getExecSql();
/* 122 */       query.setQuerySQL(sqlAll);
/* 123 */       Vector<?> vector = query.query();
/* 124 */       Iterator<?> iterator = vector.iterator();
/* 125 */       if (iterator != null) {
/* 126 */         while (iterator.hasNext()) {
/* 127 */           HashMap tmp = (HashMap)iterator.next();
/* 128 */           String hkc077_old = tmp.get("hkc077_old").toString();
/* 129 */           String hkc077 = tmp.get("hkc077").toString();
/* 130 */           String hkc182 = tmp.get("hkc182").toString();
/* 131 */           String hkc183 = tmp.get("hkc183").toString();
/* 132 */           String hkc001 = tmp.get("hkc001").toString();
/* 133 */           String aac003 = tmp.get("aac003").toString();
/* 134 */           String hkc009 = tmp.get("hkc009").toString();
/* 135 */           String aae135 = tmp.get("aae135").toString();
/* 136 */           xm = aac003;
/* 137 */           sfz = aae135;
/*     */           
/* 139 */           if (!hkc077_old.equals(hkc077) || !dto.getHkc182_new().equals(hkc182) || !dto.getHkc183_new().equals(hkc183)) {
/* 140 */             Hkc1 hkc1 = (Hkc1)sess.createQuery("from Hkc1 where hkc001=" + hkc001 + " and aae100='1'").uniqueResult();
/* 141 */             Hkc3 hkc3 = (Hkc3)sess.createQuery("from Hkc3 where hkc001=" + hkc001 + " ").uniqueResult();
/* 142 */             if (hkc1 != null) {
/* 143 */               hkc1.setAaz002(aaz002);
/* 144 */               hkc1.setHkc077(Double.valueOf(Double.parseDouble(hkc077)));
/* 145 */               hkc1.setHkc182(Double.valueOf(Double.parseDouble(dto.getHkc182_new())));
/* 146 */               hkc1.setHkc183(Double.valueOf(Double.parseDouble(dto.getHkc183_new())));
/* 147 */               sess.update(hkc1);
/* 148 */               hkc3.setHkc096(Double.valueOf(Double.parseDouble(hkc077)));
/* 149 */               if (hkc009.equals("1") || hkc009.equals("3") || hkc009.equals("5")) {
/* 150 */                 hkc3.setHkc098(Double.valueOf(Double.parseDouble(dto.getHkc183_new())));
/* 151 */               } else if (hkc009.equals("2") || hkc009.equals("4") || hkc009.equals("6")) {
/* 152 */                 hkc3.setHkc098(Double.valueOf(Double.parseDouble(dto.getHkc182_new())));
/*     */               } 
/* 154 */               sess.update(hkc3);
/*     */             } else {
/*     */               
/* 157 */               throw new AppException("<" + aac003 + ":" + aae135 + ">璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */             } 
/*     */             
/* 160 */             if (hkc009.equals("1") || hkc009.equals("2")) {
/* 161 */               eae003 = "80";
/* 162 */               aaa036 = "800001";
/* 163 */             } else if (hkc009.equals("3") || hkc009.equals("4")) {
/* 164 */               eae003 = "81";
/* 165 */               aaa036 = "810001";
/* 166 */             } else if (hkc009.equals("5") || hkc009.equals("6")) {
/* 167 */               eae003 = "83";
/* 168 */               aaa036 = "830001";
/*     */             } 
/*     */ 
/*     */             
/* 172 */             SimpleDateFormat sdf = new SimpleDateFormat("yyyyMM");
/* 173 */             Calendar c = Calendar.getInstance();
/* 174 */             c.add(2, 1);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 182 */             String aae041 = "";
/* 183 */             String ym = sdf.format(c.getTime());
/* 184 */             String sql = "select max(aae041) from ac61 t where t.aac001=" + hkc1.getAac001() + " and t.aaa036=" + aaa036 + " and t.aae041<=" + ym + " and (t.aae042>=" + ym + " or t.aae042 is null)";
/* 185 */             List<?> it = sess.createSQLQuery(sql).list();
/* 186 */             if (it.get(0) == null) {
/* 187 */               throw new AppException("<" + aac003 + ":" + aae135 + "|" + hkc1.getAac001() + ">璇ヤ汉鍛樹笉瀛樺湪鏈夋晥鐨勫畾鏈熷緟閬囬」鐩槑缁嗕俊鎭紒");
/*     */             }
/* 189 */             aae041 = it.get(0).toString();
/* 190 */             Ac61 ac61 = (Ac61)sess.createQuery("from Ac61 where aac001=" + hkc1.getAac001() + " and aaa036=" + aaa036 + " and aae041<=" + ym + " and (aae042>=" + ym + " or aae042 is null) and aae041=" + aae041).uniqueResult();
/* 191 */             if (ac61 != null) {
/* 192 */               ac61.setAae019(Double.valueOf(Double.parseDouble(hkc077)));
/* 193 */               sess.update(ac61);
/*     */             } else {
/* 195 */               throw new AppException("<" + aac003 + ":" + aae135 + ">璇ヤ汉鍛樼殑瀹氭湡寰呴亣椤圭洰鏄庣粏淇℃伅涓嶅瓨鍦紒");
/*     */             } 
/* 197 */             hCount = Long.valueOf(hCount.longValue() + 1L);
/*     */           } 
/*     */         } 
/*     */       } else {
/* 201 */         throw new AppException("娌℃湁闇€瑕佸鐞嗙殑鏁版嵁!");
/*     */       }
/*     */     
/* 204 */     } catch (Exception e) {
/* 205 */       e.printStackTrace();
/* 206 */       throw new AppException("<" + xm + ":" + sfz + ">" + e.toString());
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\civilbatchadjust\CivilBatchAdjustVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
