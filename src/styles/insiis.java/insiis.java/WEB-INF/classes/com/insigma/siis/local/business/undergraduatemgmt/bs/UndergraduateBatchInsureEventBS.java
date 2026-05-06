/*     */ package WEB.com.insigma.siis.local.business.undergraduatemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.undergraduatemgmt.bs.UndergraduateBatchInsureDTO;
/*     */ import com.insigma.siis.local.business.undergraduatemgmt.entity.Ac85;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UndergraduateBatchInsureEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private UndergraduateBatchInsureDTO dto;
/*     */   private Long aaz002;
/*     */   
/*     */   public Long getAaz002() {
/*  26 */     return this.aaz002;
/*     */   }
/*     */   
/*     */   public void setAaz002(Long aaz002) {
/*  30 */     this.aaz002 = aaz002;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*  35 */     Long aaz002 = this.dto.getAaz002();
/*  36 */     Long aae001 = this.dto.getAae001();
/*  37 */     String eac116 = this.dto.getEac116();
/*  38 */     Long aaz308 = Long.valueOf(0L);
/*  39 */     JSONArray jList = JSONArray.fromObject(this.dto.getGridData());
/*  40 */     HBSession sess = HBUtil.getHBSession();
/*  41 */     for (int i = 0; i < jList.size(); i++) {
/*  42 */       JSONObject jObj = jList.getJSONObject(i);
/*  43 */       aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AC85");
/*  44 */       Ac85 ac85 = new Ac85();
/*  45 */       ac85.setAaz308(aaz308);
/*  46 */       ac85.setAae001(aae001);
/*  47 */       ac85.setAae135(jObj.getString("aae135"));
/*  48 */       ac85.setAac003(jObj.getString("aac003"));
/*     */       
/*  50 */       Integer aac004 = Integer.valueOf(Integer.valueOf(ac85.getAae135().substring(16, 17)).intValue() % 2);
/*  51 */       if (aac004.intValue() == 0) {
/*  52 */         ac85.setAac004("2");
/*     */       }
/*  54 */       else if (aac004.intValue() == 1) {
/*  55 */         ac85.setAac004("1");
/*     */       } else {
/*     */         
/*  58 */         ac85.setAac004("9");
/*     */       } 
/*  60 */       ac85.setEac116(eac116);
/*  61 */       ac85.setEac117(jObj.getString("eac117"));
/*  62 */       ac85.setEac118(jObj.getString("eac118"));
/*  63 */       ac85.setEac119(jObj.getString("eac119"));
/*  64 */       ac85.setEac120(jObj.getString("eac120"));
/*  65 */       ac85.setEac121(Long.valueOf(jObj.getString("eac121")));
/*  66 */       ac85.setAae100("0");
/*  67 */       sess.save(ac85);
/*     */     } 
/*  69 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */   
/*     */   public void audit() throws AppException {
/*  76 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  77 */     HBSession sess = HBUtil.getHBSession();
/*     */     try {
/*  79 */       CallableStatement proc = sess.connection().prepareCall(
/*  80 */           "{call SBP_DENIZENMEDICAREMGMT.p_UndergraduteBatchInsureAudit(?,?,?,?)}");
/*  81 */       proc.setLong(1, this.aaz002.longValue());
/*  82 */       proc.setString(2, aae011);
/*  83 */       proc.registerOutParameter(3, 4);
/*  84 */       proc.registerOutParameter(4, 12);
/*  85 */       proc.execute();
/*  86 */       int return_ret = proc.getInt(3);
/*  87 */       String return_msg = proc.getString(4);
/*  88 */       proc.close();
/*  89 */       if (return_ret == -1) {
/*  90 */         throw new AppException(return_msg);
/*     */       }
/*  92 */     } catch (Exception e) {
/*  93 */       throw new AppException("璋冪敤瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public UndergraduateBatchInsureDTO getDto() {
/*  98 */     return this.dto;
/*     */   }
/*     */   public void setDto(UndergraduateBatchInsureDTO dto) {
/* 101 */     this.dto = dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\undergraduatemgmt\bs\UndergraduateBatchInsureEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
