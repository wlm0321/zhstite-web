/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.CollectAmountAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ab70;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ab71;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.common.IEvent;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CollectAmountAlterEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private CollectAmountAlterDTO collectAmountAlterDTO;
/*     */   private List<Ab71> ab71Lst;
/*     */   
/*     */   public void audit() throws AppException {
/*  36 */     HBSession sess = HBUtil.getHBSession();
/*  37 */     for (int i = 0; i < this.ab71Lst.size(); i++) {
/*  38 */       Ab71 ab71 = this.ab71Lst.get(i);
/*  39 */       Ab02 ab02 = (Ab02)sess.load(Ab02.class, ab71.getAaz040());
/*     */       
/*  41 */       sess.update(ab02);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  52 */     HBSession sess = HBUtil.getHBSession();
/*  53 */     Query query = sess.createQuery("from Ab71 a where a.aaz308=:aaz308");
/*  54 */     query.setLong("aaz308", aaz308.longValue());
/*  55 */     this.ab71Lst = query.list();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*     */     Long aaz308;
/*  65 */     HBSession sess = HBUtil.getHBSession();
/*  66 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  67 */     eventDto.setAaz002(this.collectAmountAlterDTO.getAaz002());
/*  68 */     eventDto.setAaz309("AB70");
/*     */ 
/*     */     
/*     */     try {
/*  72 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  73 */     } catch (Exception e) {
/*  74 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*  76 */     Ab70 ab70 = new Ab70();
/*  77 */     ab70.setAae035(this.collectAmountAlterDTO.getAae035());
/*  78 */     ab70.setAaz308(aaz308);
/*  79 */     ab70.setAaz001(this.collectAmountAlterDTO.getAaz001());
/*  80 */     ab70.setEaz071(Long.valueOf(HBUtil.getSequence("SQ_EAZ071")));
/*  81 */     sess.save(ab70);
/*  82 */     JSONArray jList = JSONArray.fromObject(this.collectAmountAlterDTO.getAb02Data());
/*  83 */     for (int i = 0; i < jList.size(); i++) {
/*  84 */       JSONObject jObj = jList.getJSONObject(i);
/*  85 */       Ab71 ab71 = new Ab71();
/*  86 */       ab71.setAae140(jObj.getString("aae140"));
/*  87 */       ab71.setAaz001(this.collectAmountAlterDTO.getAaz001());
/*  88 */       ab71.setAaz308(aaz308);
/*  89 */       ab71.setEab023(Long.valueOf(jObj.getLong("eab023")));
/*  90 */       ab71.setEaz073(Long.valueOf(HBUtil.getSequence("SQ_EAZ073")));
/*  91 */       ab71.setAaz040(Long.valueOf(jObj.getLong("aaz040")));
/*  92 */       sess.save(ab71);
/*     */     } 
/*  94 */     return null;
/*     */   }
/*     */   
/*     */   public CollectAmountAlterDTO getCollectAmountAlterDTO() {
/*  98 */     return this.collectAmountAlterDTO;
/*     */   }
/*     */   
/*     */   public void setCollectAmountAlterDTO(CollectAmountAlterDTO collectAmountAlterDTO) {
/* 102 */     this.collectAmountAlterDTO = collectAmountAlterDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\CollectAmountAlterEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
