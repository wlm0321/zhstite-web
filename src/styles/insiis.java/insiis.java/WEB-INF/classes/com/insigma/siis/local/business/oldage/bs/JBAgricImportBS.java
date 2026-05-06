/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.ruralmgmt.entity.Acn1;
/*     */ import com.insigma.siis.local.module.oldagemgmt.jbagricimport.GridDataDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.jbagricimport.JBAgricImportDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class JBAgricImportBS
/*     */   extends BSSupport
/*     */ {
/*     */   public JBAgricImportDTO getAc02Info(Long aac001) throws AppException {
/*  29 */     Query query = HBUtil.getHBSession().createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140 ='14' ");
/*  30 */     query.setLong("aac001", aac001.longValue());
/*  31 */     List<Ac02> ac02Lst = query.list();
/*  32 */     JBAgricImportDTO dto = new JBAgricImportDTO();
/*  33 */     if (ac02Lst.isEmpty()) {
/*  34 */       throw new AppException("璇ヤ汉鏃犲弬淇濊褰?);
/*     */     }
/*     */     
/*  37 */     dto.setAaz159(((Ac02)ac02Lst.get(0)).getAaz159());
/*     */     
/*  39 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public JBAgricImportDTO getAc20Info(Long aac001) throws AppException {
/*  44 */     Query query = HBUtil.getHBSession().createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140 ='14'");
/*  45 */     query.setLong("aac001", aac001.longValue());
/*  46 */     List<Ac20> ac20Lst = query.list();
/*  47 */     JBAgricImportDTO dto = new JBAgricImportDTO();
/*  48 */     if (ac20Lst.isEmpty()) {
/*  49 */       throw new AppException("璇ヤ汉鏃犲弬淇濊褰?);
/*     */     }
/*     */     
/*  52 */     dto.setAaz001(((Ac20)ac20Lst.get(0)).getAaz001());
/*     */     
/*  54 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(JBAgricImportDTO dto) throws AppException {
/*  59 */     HBSession sess = HBUtil.getHBSession();
/*  60 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  61 */     SysCal syscal = new SysCal();
/*  62 */     Long aaz308 = null;
/*  63 */     eventDto.setAaz002(dto.getAaz002());
/*  64 */     eventDto.setAaz309("ACN1");
/*     */     try {
/*  66 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  67 */     } catch (Exception e) {
/*  68 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*  70 */     List<GridDataDTO> items = new ArrayList<GridDataDTO>();
/*  71 */     JSONArray jList = JSONArray.fromObject(dto.getSaveData());
/*     */     
/*     */     int i;
/*  74 */     for (i = 0; i < jList.size(); i++) {
/*  75 */       JSONObject jObj = jList.getJSONObject(i);
/*  76 */       GridDataDTO gdto = new GridDataDTO();
/*  77 */       gdto.setAae022(Double.valueOf(jObj.getDouble("aae022")));
/*  78 */       if (jObj.containsKey("aae024")) {
/*  79 */         gdto.setAae024(Double.valueOf(jObj.getDouble("aae024")));
/*     */       }
/*  81 */       if (jObj.containsKey("aae058")) {
/*  82 */         gdto.setAae058(Double.valueOf(jObj.getDouble("aae058")));
/*     */       }
/*     */ 
/*     */ 
/*     */       
/*  87 */       gdto.setEae046(jObj.getString("eae046"));
/*  88 */       gdto.setEnc110(jObj.getString("enc110"));
/*  89 */       items.add(gdto);
/*     */     } 
/*  91 */     for (i = 0; i < jList.size(); i++) {
/*  92 */       Acn1 acn1 = new Acn1();
/*  93 */       acn1.setAac001(dto.getAac001());
/*  94 */       acn1.setAae002(syscal.getOpym());
/*  95 */       acn1.setAae022(Double.valueOf(((GridDataDTO)items.get(i)).getAae022().doubleValue()));
/*  96 */       acn1.setAae024(Double.valueOf(((GridDataDTO)items.get(i)).getAae024().doubleValue()));
/*  97 */       acn1.setAae058(Double.valueOf(Double.valueOf(((GridDataDTO)items.get(i)).getAae022().doubleValue()).doubleValue() + Double.valueOf(((GridDataDTO)items.get(i)).getAae024().doubleValue()).doubleValue()));
/*  98 */       acn1.setAae140("14");
/*  99 */       acn1.setAaz001(dto.getAaz001());
/* 100 */       acn1.setAaz159(dto.getAaz159());
/* 101 */       acn1.setAaz223(Long.valueOf(HBUtil.getSequence("SQ_AAZ223")));
/* 102 */       acn1.setAaz308(aaz308);
/* 103 */       acn1.setEae045(Double.valueOf(0.0D));
/* 104 */       acn1.setEae046(DateUtil.compactStringToDate(((GridDataDTO)items.get(i)).getEae046()));
/* 105 */       acn1.setEaz058(Long.valueOf(0L));
/* 106 */       acn1.setEnc110(((GridDataDTO)items.get(i)).getEnc110());
/* 107 */       sess.save(acn1);
/* 108 */       sess.flush();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\JBAgricImportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
