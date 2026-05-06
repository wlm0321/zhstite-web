/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.regulationdiseasedrugimport;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.entity.Ka17;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka02;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka03;
/*     */ import com.insigma.siis.local.module.medicalmgmt.regulationdiseasedrugimport.RegulationDiseaseDrugImportDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RegulationDiseaseDrugImportBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<RegulationDiseaseDrugImportDTO> check(String listData) throws AppException {
/*  24 */     List<RegulationDiseaseDrugImportDTO> batchList = new ArrayList<RegulationDiseaseDrugImportDTO>();
/*  25 */     JSONArray list = JSONArray.fromObject(listData);
/*  26 */     for (int i = 0; i < list.size(); i++) {
/*  27 */       JSONObject jObj = list.getJSONObject(i);
/*  28 */       boolean checked = jObj.getBoolean("check");
/*  29 */       if (checked) {
/*  30 */         RegulationDiseaseDrugImportDTO dto = new RegulationDiseaseDrugImportDTO();
/*  31 */         StringBuffer error = new StringBuffer();
/*  32 */         dto.setCheck(true);
/*  33 */         if (jObj.containsKey("ake001") && jObj.getString("ake001").trim().length() != 0) {
/*  34 */           dto.setAke001(jObj.getString("ake001"));
/*     */         } else {
/*  36 */           error.append("鍖讳繚缂栫爜涓嶈兘涓虹┖!");
/*  37 */           dto.setCheck(false);
/*  38 */           dto.setError(error.toString());
/*  39 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  42 */         if (jObj.containsKey("ake002") && jObj.getString("ake002").trim().length() != 0) {
/*  43 */           dto.setAke002(jObj.getString("ake002"));
/*     */         } else {
/*  45 */           error.append("鍖讳繚涓枃鍚嶇О涓嶈兘涓虹┖锛?);
/*  46 */           dto.setCheck(false);
/*  47 */           dto.setError(error.toString());
/*  48 */           batchList.add(dto);
/*     */           
/*     */           i++;
/*     */         } 
/*     */         
/*  53 */         Query query = HBUtil.getHBSession().createQuery("from Ka02 where ake001=:ake001 and to_char(sysdate,'yyyymmdd') <= nvl(aae031,99999999) ");
/*  54 */         query.setString("ake001", jObj.getString("ake001"));
/*  55 */         List<Ka02> list1 = query.list();
/*  56 */         query = HBUtil.getHBSession().createQuery("from Ka03 where ake001=:ake001 and to_char(sysdate,'yyyymmdd') <= nvl(aae031,99999999) ");
/*  57 */         query.setString("ake001", jObj.getString("ake001"));
/*  58 */         List<Ka03> list2 = query.list();
/*  59 */         if (list1.size() == 0 && list2.size() == 0) {
/*  60 */           error.append("鍖讳繚缂栫爜鍦ㄧ郴缁熶腑涓嶅瓨鍦ㄦ湁鏁堢殑鏁版嵁");
/*  61 */           dto.setCheck(false);
/*  62 */           dto.setError(error.toString());
/*  63 */           batchList.add(dto);
/*     */         }
/*     */         else {
/*     */           
/*  67 */           batchList.add(dto);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*  73 */     return batchList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(RegulationDiseaseDrugImportDTO dto) throws AppException {
/*  80 */     HBSession sess = HBUtil.getHBSession();
/*  81 */     String sql = "";
/*  82 */     JSONArray list = JSONArray.fromObject(dto.getGrid1data());
/*  83 */     for (int i = 0; i < list.size(); i++) {
/*  84 */       JSONObject jObj = list.getJSONObject(i);
/*     */ 
/*     */       
/*  87 */       sql = "from Ka02  where Ake001='" + jObj.getString("ake001") + "' and to_char(sysdate,'yyyymmdd') <= nvl(aae031,99999999)";
/*  88 */       Query query = sess.createQuery(sql);
/*  89 */       List<Ka02> list2 = query.list();
/*  90 */       sql = "From Ka17 Where Ake001 ='" + jObj.getString("ake001") + "' And Aka120 = '" + dto.getAka035() + "'";
/*  91 */       query = sess.createQuery(sql);
/*  92 */       List<Ka17> list17 = query.list();
/*  93 */       if (list17.size() == 0)
/*     */       {
/*  95 */         if (list2.size() != 0) {
/*     */           
/*  97 */           Ka17 ka17 = new Ka17();
/*  98 */           ka17.setAaz254(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_Aaz254"))));
/*  99 */           ka17.setAke001(jObj.getString("ake001"));
/* 100 */           ka17.setAka120(dto.getAka035());
/* 101 */           ka17.setAae030(((Ka02)list2.get(0)).getAae030());
/* 102 */           ka17.setAae013("");
/* 103 */           ka17.setAka057(Double.valueOf(0.0D));
/* 104 */           ka17.setAae100("1");
/* 105 */           ka17.setAae011(
/* 106 */               SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 107 */           ka17.setAae036(HBUtil.getSysdate());
/* 108 */           sess.save(ka17);
/*     */         } 
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 114 */       sql = "from Ka03  where Ake001='" + jObj.getString("ake001") + "' and to_char(sysdate,'yyyymmdd') <= nvl(aae031,99999999)";
/* 115 */       query = sess.createQuery(sql);
/* 116 */       List<Ka03> list3 = query.list();
/* 117 */       sql = "From Ka17 Where Ake001 ='" + jObj.getString("ake001") + "' And Aka120 = '" + dto.getAka035() + "'";
/* 118 */       query = sess.createQuery(sql);
/* 119 */       list17 = query.list();
/* 120 */       if (list17.size() == 0)
/*     */       {
/* 122 */         if (list3.size() != 0) {
/*     */           
/* 124 */           Ka17 Ka17 = new Ka17();
/* 125 */           Ka17.setAaz254(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_Aaz254"))));
/* 126 */           Ka17.setAke001(jObj.getString("ake001"));
/* 127 */           Ka17.setAka120(dto.getAka035());
/* 128 */           Ka17.setAae030(((Ka03)list3.get(0)).getAae030());
/* 129 */           Ka17.setAae013("");
/* 130 */           Ka17.setAka057(Double.valueOf(0.0D));
/* 131 */           Ka17.setAae100("1");
/* 132 */           Ka17.setAae011(
/* 133 */               SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 134 */           Ka17.setAae036(HBUtil.getSysdate());
/* 135 */           sess.save(Ka17);
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\regulationdiseasedrugimport\RegulationDiseaseDrugImportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
