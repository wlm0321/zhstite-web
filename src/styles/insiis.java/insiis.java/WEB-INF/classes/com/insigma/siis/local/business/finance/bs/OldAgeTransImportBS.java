/*     */ package WEB.com.insigma.siis.local.business.finance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.finance.bs.FundTransInRegEventBS;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad54;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad61;
/*     */ import com.insigma.siis.local.module.financemgmt.oldagetransimport.OldAgeTransImportDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ public class OldAgeTransImportBS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   private List<OldAgeTransImportDTO> items;
/*     */   private Ad61 ad61;
/*     */   
/*     */   public Long getaaz002() {
/*  30 */     return this.aaz002;
/*     */   }
/*     */   
/*     */   public void setAaz002(Long aaz002) {
/*  34 */     this.aaz002 = aaz002;
/*     */   }
/*     */   
/*     */   public List<OldAgeTransImportDTO> getItems() {
/*  38 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<OldAgeTransImportDTO> items) {
/*  42 */     this.items = items;
/*     */   }
/*     */   
/*     */   public Ad61 getAd61() {
/*  46 */     return this.ad61;
/*     */   }
/*     */   
/*     */   public void setAd61(Ad61 ad61) {
/*  50 */     this.ad61 = ad61;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<OldAgeTransImportDTO> checkAccountInfoIsRight(List<OldAgeTransImportDTO> items) {
/*  56 */     for (OldAgeTransImportDTO dto : items) {
/*  57 */       if (dto.getEad131() == null || dto.getEad131().equals("")) {
/*  58 */         dto.setFlag("0");
/*  59 */         dto.setErrorMessage("鏀舵敮鏃ユ湡涓嶈兘涓虹┖"); continue;
/*     */       } 
/*     */       try {
/*  62 */         DateUtil.stringToDate(dto.getEad131(), 
/*  63 */             "yyyy-MM-dd");
/*  64 */       } catch (AppException e) {
/*  65 */         dto.setFlag("0");
/*  66 */         dto.setErrorMessage("杈撳叆鐨勬棩鏈熸牸寮忎笉姝ｇ‘");
/*     */       } 
/*  68 */       if (dto.getFlag() == null) {
/*  69 */         if (dto.getEad138() == null || dto.getEad138().equals("")) {
/*  70 */           dto.setFlag("0");
/*  71 */           dto.setErrorMessage("杞嚭鏈烘瀯涓嶈兘涓虹┖"); continue;
/*     */         } 
/*  73 */         String ead138 = String.valueOf(dto.getEad138()) + "(" + dto.getAae013() + ")";
/*  74 */         if (ead138.length() > 50) {
/*  75 */           dto.setFlag("0");
/*  76 */           dto.setErrorMessage("杞嚭鏈烘瀯鍜屾憳瑕佺殑鎬婚暱搴﹀お闀匡紝鏈€澶氬彧鍏佽48涓瓧绗?); continue;
/*     */         } 
/*  78 */         if (dto.getEad041() == null || dto.getEad041().equals("")) {
/*  79 */           dto.setFlag("0");
/*  80 */           dto.setErrorMessage("杞Щ鍩洪噾閲戦涓嶈兘涓虹┖"); continue;
/*  81 */         }  if (dto.getEad041().doubleValue() == 0.0D) {
/*  82 */           dto.setFlag("0");
/*  83 */           dto.setErrorMessage("杞Щ鍩洪噾閲戦涓嶈兘涓洪浂"); continue;
/*     */         } 
/*  85 */         dto.setFlag("1");
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  92 */     return items;
/*     */   }
/*     */   
/*     */   public Object save(OldAgeTransImportDTO dto) throws AppException {
/*  96 */     HBSession session = HBUtil.getHBSession();
/*     */     
/*  98 */     List<OldAgeTransImportDTO> list = new ArrayList<OldAgeTransImportDTO>();
/*  99 */     JSONArray jList = JSONArray.fromObject(dto.getSaveData());
/* 100 */     for (int i = 0; i < jList.size(); i++) {
/* 101 */       JSONObject jObj = jList.getJSONObject(i);
/* 102 */       OldAgeTransImportDTO ad61Dto = new OldAgeTransImportDTO();
/* 103 */       ad61Dto.setAaa121(jObj.getString("aaa121"));
/* 104 */       ad61Dto.setEad134(jObj.getString("ead134"));
/* 105 */       ad61Dto.setEad041(Double.valueOf(jObj.getDouble("ead041")));
/* 106 */       ad61Dto.setEad014(Long.valueOf(jObj.getLong("ead014")));
/* 107 */       ad61Dto.setEad138(String.valueOf(jObj.getString("ead138")) + "(" + 
/* 108 */           jObj.getString("aae013") + ")");
/* 109 */       ad61Dto.setEad131(jObj.getString("ead131"));
/* 110 */       list.add(ad61Dto);
/*     */     } 
/* 112 */     setItems(list);
/* 113 */     setAaz002(dto.getAaz002());
/*     */     
/* 115 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 116 */     eventDto.setAaz002(dto.getAaz002());
/* 117 */     eventDto.setAaz309("AD61");
/*     */     
/* 119 */     for (OldAgeTransImportDTO dto1 : this.items) {
/* 120 */       Ad61 ad61 = new Ad61();
/* 121 */       ad61.setAae013(Long.valueOf(0L));
/* 122 */       ad61.setAaz308(BusinessLogBS.initializeBusEvent(eventDto));
/* 123 */       CopyIgnoreProperty.copy(dto1, ad61);
/* 124 */       session.save(ad61);
/*     */     } 
/* 126 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 131 */     HBSession session = HBUtil.getHBSession();
/* 132 */     Query ad61_Query = session
/* 133 */       .createQuery("from Ad61 a where a.aaz308=:aaz308");
/* 134 */     ad61_Query.setLong("aaz308", aaz308.longValue());
/* 135 */     List<Ad61> ad61List = ad61_Query.list();
/* 136 */     this.ad61 = ad61List.get(0);
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {
/* 140 */     HBSession session = HBUtil.getHBSession();
/* 141 */     Ad54 ad54 = new Ad54();
/* 142 */     CopyIgnoreProperty.copy(this.ad61, ad54);
/* 143 */     session.save(ad54);
/* 144 */     FundTransInRegEventBS fbs = new FundTransInRegEventBS();
/* 145 */     fbs.audit(this.ad61.getAaz308().longValue());
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\OldAgeTransImportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
