/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.entity.Ka08;
/*     */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.entity.Ka17;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka02;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka03;
/*     */ import com.insigma.siis.local.module.medicalmgmt.chronicdiseasedrugsimport.ChronicDiseaseDrugImportDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ChronicDiseaseDrugsImportBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<ChronicDiseaseDrugImportDTO> check(String listData) throws AppException {
/*  28 */     List<ChronicDiseaseDrugImportDTO> batchList = new ArrayList<ChronicDiseaseDrugImportDTO>();
/*  29 */     JSONArray list = JSONArray.fromObject(listData);
/*  30 */     for (int i = 0; i < list.size(); i++) {
/*  31 */       JSONObject jObj = list.getJSONObject(i);
/*  32 */       boolean checked = jObj.getBoolean("check");
/*  33 */       if (checked) {
/*  34 */         ChronicDiseaseDrugImportDTO dto = new ChronicDiseaseDrugImportDTO();
/*  35 */         StringBuffer error = new StringBuffer();
/*  36 */         dto.setCheck(true);
/*  37 */         if (jObj.containsKey("ake001") && jObj.getString("ake001").trim().length() != 0) {
/*  38 */           dto.setAke001(jObj.getString("ake001"));
/*     */         } else {
/*  40 */           error.append("鍖讳繚缂栫爜涓嶈兘涓虹┖!");
/*  41 */           dto.setCheck(false);
/*  42 */           dto.setError(error.toString());
/*  43 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  46 */         if (jObj.containsKey("ake002") && jObj.getString("ake002").trim().length() != 0) {
/*  47 */           dto.setAke002(jObj.getString("ake002"));
/*     */         } else {
/*  49 */           error.append("鍖讳繚涓枃鍚嶇О涓嶈兘涓虹┖锛?);
/*  50 */           dto.setCheck(false);
/*  51 */           dto.setError(error.toString());
/*  52 */           batchList.add(dto);
/*     */           
/*     */           i++;
/*     */         } 
/*     */         
/*  57 */         Query query = HBUtil.getHBSession().createQuery("from Ka02 where ake001=:ake001 and to_char(sysdate,'yyyymmdd') <= nvl(aae031,99999999) ");
/*  58 */         query.setString("ake001", jObj.getString("ake001"));
/*  59 */         List<Ka02> list1 = query.list();
/*  60 */         query = HBUtil.getHBSession().createQuery("from Ka03 where ake001=:ake001 and to_char(sysdate,'yyyymmdd') <= nvl(aae031,99999999) ");
/*  61 */         query.setString("ake001", jObj.getString("ake001"));
/*  62 */         List<Ka03> list2 = query.list();
/*  63 */         if (list1.size() == 0 && list2.size() == 0) {
/*  64 */           error.append("鍖讳繚缂栫爜鍦ㄧ郴缁熶腑涓嶅瓨鍦ㄦ湁鏁堢殑鏁版嵁");
/*  65 */           dto.setCheck(false);
/*  66 */           dto.setError(error.toString());
/*  67 */           batchList.add(dto);
/*     */         }
/*     */         else {
/*     */           
/*  71 */           batchList.add(dto);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*  77 */     return batchList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(ChronicDiseaseDrugImportDTO dto) throws AppException {
/*  84 */     HBSession sess = HBUtil.getHBSession();
/*  85 */     JSONArray list = JSONArray.fromObject(dto.getGrid1data());
/*  86 */     String sql = "from Ka08 where Eke071='8' and Aae100='1' order by Aka035";
/*  87 */     Query query = sess.createQuery(sql);
/*  88 */     List<Ka08> list8 = query.list();
/*  89 */     for (int i = 0; i < list.size(); i++) {
/*  90 */       JSONObject jObj = list.getJSONObject(i);
/*     */       int j;
/*  92 */       for (j = 0; j < list8.size(); j++) {
/*  93 */         sql = "from Ka02  where Ake001='" + jObj.getString("ake001") + "' and to_char(sysdate,'yyyymmdd') <= nvl(aae031,99999999)";
/*  94 */         query = sess.createQuery(sql);
/*  95 */         List<Ka02> list2 = query.list();
/*  96 */         sql = "From Ka17 Where Ake001 ='" + jObj.getString("ake001") + "' And Aka120 = '" + ((Ka08)list8.get(j)).getAka035() + "'";
/*  97 */         query = sess.createQuery(sql);
/*  98 */         List<Ka17> list17 = query.list();
/*  99 */         if (list17.size() == 0)
/*     */         {
/* 101 */           if (list2.size() != 0) {
/*     */ 
/*     */             
/* 104 */             Ka17 ka17 = new Ka17();
/* 105 */             ka17.setAaz254(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_Aaz254"))));
/* 106 */             ka17.setAke001(jObj.getString("ake001"));
/* 107 */             ka17.setAka120(((Ka08)list8.get(j)).getAka035());
/* 108 */             ka17.setAae030(((Ka02)list2.get(0)).getAae030());
/* 109 */             ka17.setAae013("");
/* 110 */             ka17.setAka057(Double.valueOf(0.0D));
/* 111 */             ka17.setAae100("1");
/* 112 */             ka17.setAae011(
/* 113 */                 SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 114 */             ka17.setAae036(HBUtil.getSysdate());
/* 115 */             sess.save(ka17);
/*     */           }  } 
/*     */       } 
/* 118 */       for (j = 0; j < list8.size(); j++) {
/* 119 */         sql = "from Ka03  where Ake001='" + jObj.getString("ake001") + "' and  to_char(sysdate,'yyyymmdd') <= nvl(aae031,99999999) ";
/* 120 */         query = sess.createQuery(sql);
/* 121 */         List<Ka03> list3 = query.list();
/* 122 */         sql = "From Ka17 Where Ake001='" + jObj.getString("ake001") + "' And Aka120 ='" + ((Ka08)list8.get(j)).getAka035() + "'";
/* 123 */         query = sess.createQuery(sql);
/* 124 */         List<Ka17> list17 = query.list();
/* 125 */         if (list17.size() == 0)
/*     */         {
/* 127 */           if (list3.size() != 0) {
/*     */             
/* 129 */             Ka17 ka17 = new Ka17();
/* 130 */             ka17.setAaz254(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_Aaz254"))));
/* 131 */             ka17.setAke001(jObj.getString("ake001"));
/* 132 */             ka17.setAka120(((Ka08)list8.get(j)).getAka035());
/* 133 */             ka17.setAae030(((Ka03)list3.get(0)).getAae030());
/* 134 */             ka17.setAae013("");
/* 135 */             ka17.setAka057(Double.valueOf(0.0D));
/* 136 */             ka17.setAae100("1");
/* 137 */             ka17.setAae011(
/* 138 */                 SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 139 */             ka17.setAae036(HBUtil.getSysdate());
/* 140 */             sess.save(ka17);
/*     */           } 
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalcatalogmgmt\bs\ChronicDiseaseDrugsImportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
