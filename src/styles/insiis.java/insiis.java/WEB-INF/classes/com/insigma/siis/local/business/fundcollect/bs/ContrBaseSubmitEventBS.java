/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac04;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.ContrBaseSubmitBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.ContrBaseSubmitDTO;
/*     */ import com.insigma.siis.local.common.IEvent;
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
/*     */ 
/*     */ public class ContrBaseSubmitEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private ContrBaseSubmitDTO contrbasesubmitDTO;
/*     */   private Ac04 ac04;
/*     */   
/*     */   public Object save() throws AppException {
/*  32 */     HBSession sess = HBUtil.getHBSession();
/*  33 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  34 */     eventDto.setAaz002(this.contrbasesubmitDTO.getBusinessID());
/*  35 */     eventDto.setAaz309("AC04");
/*     */     
/*  37 */     Long aaz001 = this.contrbasesubmitDTO.getAaz001();
/*  38 */     JSONArray jList = JSONArray.fromObject(this.contrbasesubmitDTO.getGridData());
/*  39 */     ContrBaseSubmitBS bs = new ContrBaseSubmitBS();
/*  40 */     List<Long> aaz157list = new ArrayList<Long>();
/*  41 */     List<Long> aac001list = new ArrayList<Long>();
/*  42 */     JSONObject obj = jList.getJSONObject(0);
/*  43 */     if (obj.get("aaz157") == null || obj.get("aaz157").equals("")) {
/*  44 */       List<Long> eac001list = new ArrayList<Long>();
/*  45 */       for (int j = 0; j < jList.size(); j++) {
/*  46 */         JSONObject jObj = jList.getJSONObject(j);
/*  47 */         Long eac001 = Long.valueOf(jObj.getLong("eac001"));
/*  48 */         eac001list.add(eac001);
/*     */       } 
/*  50 */       aaz157list = bs.getAaz157byEac001(eac001list);
/*  51 */       aac001list = bs.getAac001byEac001(eac001list);
/*     */     } else {
/*     */       
/*  54 */       for (int j = 0; j < jList.size(); j++) {
/*  55 */         JSONObject jObj = jList.getJSONObject(j);
/*  56 */         Long aaz157 = Long.valueOf(jObj.getLong("aaz157"));
/*  57 */         Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/*  58 */         aaz157list.add(aaz157);
/*  59 */         aac001list.add(aac001);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  66 */     Long aae003 = Long.valueOf(this.contrbasesubmitDTO.getAae012().longValue() * 100L + 1L);
/*  67 */     List<Double> min = bs.getMinBase(aae003, aaz157list);
/*  68 */     List<Double> max = bs.getMaxBase(aae003, aaz157list);
/*  69 */     for (int i = 0; i < jList.size(); i++) {
/*  70 */       JSONObject jObj = jList.getJSONObject(i);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  78 */       Long aac001 = aac001list.get(i);
/*     */       
/*  80 */       Query queryAc04 = sess.createQuery("from Ac04 a where a.aac001=:aac001");
/*  81 */       queryAc04.setLong("aac001", aac001.longValue());
/*  82 */       if (queryAc04.list().size() > 0)
/*     */       {
/*  84 */         throw new AppException(String.valueOf(jObj.getString("aac003")) + "璇ヤ汉鍛樺凡杩涜鐢虫姤");
/*     */       }
/*  86 */       ContrBaseSubmitDTO contrbaseDTO = new ContrBaseSubmitDTO();
/*  87 */       if (jObj.getDouble("aac040") < ((Double)min.get(i)).doubleValue()) {
/*  88 */         contrbaseDTO.setAac040(min.get(i));
/*     */       }
/*  90 */       else if (jObj.getDouble("aac040") > ((Double)max.get(i)).doubleValue()) {
/*  91 */         contrbaseDTO.setAac040(max.get(i));
/*     */       } else {
/*     */         
/*  94 */         contrbaseDTO.setAac040(Double.valueOf(jObj.getDouble("aac040")));
/*     */       } 
/*  96 */       contrbaseDTO.setAaz001(aaz001);
/*  97 */       contrbaseDTO.setAaz157(aaz157list.get(i));
/*  98 */       contrbaseDTO.setAac001(aac001);
/*     */       
/* 100 */       contrbaseDTO.setAae180(Double.valueOf(jObj.getDouble("aae180")));
/* 101 */       contrbaseDTO.setAae012(this.contrbasesubmitDTO.getAae012());
/* 102 */       contrbaseDTO.setEac108("0");
/* 103 */       Long aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 104 */       contrbaseDTO.setAaz308(aaz308);
/* 105 */       Ac04 ac04 = new Ac04();
/* 106 */       BeanUtil.propertyCopy(contrbaseDTO, ac04);
/* 107 */       sess.save(ac04);
/*     */     } 
/* 109 */     return null;
/*     */   }
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 113 */     this.ac04 = new Ac04();
/* 114 */     HBSession sess = HBUtil.getHBSession();
/* 115 */     Query query = sess.createQuery("from Ac04 a where a.aaz308=:aaz308");
/* 116 */     query.setLong("aaz308", aaz308.longValue());
/* 117 */     this.ac04 = query.list().get(0);
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {
/* 121 */     HBSession sess = HBUtil.getHBSession();
/* 122 */     this.ac04.setEac108("1");
/* 123 */     sess.update(this.ac04);
/*     */   }
/*     */   
/*     */   public ContrBaseSubmitDTO getContrbasesubmitDTO() {
/* 127 */     return this.contrbasesubmitDTO;
/*     */   }
/*     */   
/*     */   public void setContrbasesubmitDTO(ContrBaseSubmitDTO contrbasesubmitDTO) {
/* 131 */     this.contrbasesubmitDTO = contrbasesubmitDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\ContrBaseSubmitEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
