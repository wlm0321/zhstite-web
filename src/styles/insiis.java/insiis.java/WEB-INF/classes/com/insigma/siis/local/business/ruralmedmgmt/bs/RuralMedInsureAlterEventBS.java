/*     */ package WEB.com.insigma.siis.local.business.ruralmedmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureDTO;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac07;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac09;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.DateUtil;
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
/*     */ 
/*     */ 
/*     */ public class RuralMedInsureAlterEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private RuralMedInsureDTO insurealterDTO;
/*     */   
/*     */   public Object save() throws AppException {
/*  33 */     String eac114 = this.insurealterDTO.getEac114();
/*  34 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  36 */     JSONArray jList = JSONArray.fromObject(this.insurealterDTO.getRuralmedlistData());
/*  37 */     if (jList.size() <= 0) {
/*  38 */       throw new AppException("鏈湁鏂板啘鍖诲弬淇濅慨鏀逛俊鎭紒");
/*     */     }
/*  40 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  41 */     eventDto.setAaz002(BusinessLogBS.initializeBusLog("A20039", "1"));
/*  42 */     eventDto.setAaz309("AC09");
/*     */     
/*  44 */     for (int i = 0; i < jList.size(); i++) {
/*  45 */       JSONObject jObj = jList.getJSONObject(i);
/*  46 */       RuralMedInsureDTO insurealterDTO = new RuralMedInsureDTO();
/*     */       
/*  48 */       Long eaz089 = Long.valueOf(Long.parseLong(jObj.getString("eaz089")));
/*  49 */       Long aae001 = Long.valueOf(Long.parseLong(jObj.getString("aae001")));
/*  50 */       Query query = sess.createQuery("from Ac07 a where a.eaz089=:eaz089 and a.aae001=:aae001");
/*  51 */       query.setLong("eaz089", eaz089.longValue());
/*  52 */       query.setLong("aae001", aae001.longValue());
/*  53 */       if (query.list().size() <= 0) {
/*  54 */         throw new AppException("鏈壘鍒版柊鍐滃尰鍙備繚浜哄憳淇℃伅");
/*     */       }
/*  56 */       Ac07 ac07 = new Ac07();
/*  57 */       ac07 = query.list().get(0);
/*  58 */       BeanUtil.propertyCopy(ac07, insurealterDTO);
/*  59 */       ac07.setEaz090(jObj.getString("eaz090"));
/*  60 */       ac07.setEac099(jObj.getString("eac099"));
/*     */       
/*  62 */       Long aaz289_old = ac07.getAaz289();
/*  63 */       if (!ac07.getEaz090().equals("0")) {
/*  64 */         String eae049 = "";
/*  65 */         if (ac07.getEac094().equals("0") && ac07.getEac048().equals("0") && 
/*  66 */           ac07.getEac095().equals("0") && ac07.getEac096().equals("0") && 
/*  67 */           ac07.getEac097().equals("0") && ac07.getEac098().equals("0")) {
/*  68 */           eae049 = "3";
/*     */         
/*     */         }
/*  71 */         else if (!ac07.getEac097().equals("0") || !ac07.getEac098().equals("0")) {
/*  72 */           eae049 = "2";
/*     */         } else {
/*     */           
/*  75 */           eae049 = "1";
/*     */         } 
/*     */ 
/*     */         
/*  79 */         Query queryAan1 = sess.createQuery("select a.aaz289 from Aan1 a where a.id.aae140=:aae140 and a.id.eae049=:eae049");
/*  80 */         queryAan1.setString("aae140", ac07.getEaz090());
/*  81 */         queryAan1.setString("eae049", eae049);
/*  82 */         List<Long> listAaz289 = queryAan1.list();
/*  83 */         if (listAaz289.size() <= 0) {
/*  84 */           throw new AppException("鏈壘鍒板緛缂磋鍒欏弬鏁?);
/*     */         }
/*  86 */         ac07.setAaz289(listAaz289.get(0));
/*     */       } else {
/*     */         
/*  89 */         ac07.setAaz289(Long.valueOf(0L));
/*     */       } 
/*  91 */       if (!eac114.equals("1") && 
/*  92 */         !aaz289_old.toString().equalsIgnoreCase(ac07.getAaz289().toString())) {
/*  93 */         Ac09 ac09 = new Ac09();
/*  94 */         Long aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  95 */         ac09.setAaz308(aaz308);
/*  96 */         ac09.setEaz089(ac07.getEaz089());
/*  97 */         ac09.setAae001(ac07.getAae001());
/*  98 */         ac09.setEae036(jObj.getString("eaz090_old"));
/*  99 */         ac09.setEaz090(ac07.getEaz090());
/* 100 */         ac09.setEaz099(aaz289_old);
/* 101 */         ac09.setAaz289(ac07.getAaz289());
/* 102 */         ac09.setAac050(" ");
/* 103 */         ac09.setAae160("绐楀彛鍙備繚淇℃伅淇敼");
/* 104 */         ac09.setAae035(DateUtil.sysDateToNum());
/* 105 */         sess.save(ac09);
/*     */       } 
/*     */       
/* 108 */       if (!aaz289_old.toString().equalsIgnoreCase(ac07.getAaz289().toString())) {
/* 109 */         ac07.setEac114(eac114);
/* 110 */         sess.update(ac07);
/*     */       } 
/*     */     } 
/* 113 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */   
/*     */   public void audit() throws AppException {}
/*     */   
/*     */   public RuralMedInsureDTO getInsurealterDTO() {
/* 122 */     return this.insurealterDTO;
/*     */   }
/*     */   public void setInsurealterDTO(RuralMedInsureDTO insurealterDTO) {
/* 125 */     this.insurealterDTO = insurealterDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmedmgmt\bs\RuralMedInsureAlterEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
