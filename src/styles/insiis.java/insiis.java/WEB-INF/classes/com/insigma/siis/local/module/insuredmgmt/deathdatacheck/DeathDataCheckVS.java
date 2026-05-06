/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.deathdatacheck;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.DeathDataCheckBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.DeathDataCheckDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInsuAlterEventBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ public class DeathDataCheckVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<DeathDataCheckDTO> check(String grid) throws AppException {
/*  34 */     List<DeathDataCheckDTO> items = new ArrayList<DeathDataCheckDTO>();
/*  35 */     JSONArray jList = JSONArray.fromObject(grid);
/*     */     
/*  37 */     for (int i = 0; i < jList.size(); i++) {
/*  38 */       JSONObject jObj = jList.getJSONObject(i);
/*  39 */       DeathDataCheckDTO dto = new DeathDataCheckDTO();
/*  40 */       dto.setAac003(jObj.getString("aac003"));
/*  41 */       dto.setAae135(jObj.getString("aae135"));
/*  42 */       items.add(dto);
/*     */     } 
/*  44 */     DeathDataCheckBS bs = new DeathDataCheckBS();
/*  45 */     return bs.check(items);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(DeathDataCheckDTO deathdataDTO) throws AppException {
/*  54 */     DeathDataCheckBS bs = new DeathDataCheckBS();
/*     */ 
/*     */ 
/*     */     
/*  58 */     Long aaz002 = BusinessLogBS.initializeBusLog("A20007", "1");
/*     */     
/*  60 */     PersonInsuAlterEventBS alterBs = new PersonInsuAlterEventBS();
/*  61 */     JSONArray jList = JSONArray.fromObject(deathdataDTO.getSaveData());
/*  62 */     for (int i = 0; i < jList.size(); i++) {
/*  63 */       JSONObject jObj = jList.getJSONObject(i);
/*  64 */       ArchiveregDTO archiveregDto = new ArchiveregDTO();
/*  65 */       archiveregDto.setAac001(jObj.getString("aac001"));
/*  66 */       archiveregDto.setAac050("22");
/*  67 */       archiveregDto.setAae160("211");
/*  68 */       archiveregDto.setAae035(DateUtil.sysDateToNum().toString());
/*     */       
/*  70 */       List<InsureDTO> list = bs.queryAc20(Long.valueOf(jObj.getLong("aac001")));
/*  71 */       for (InsureDTO dto : list) {
/*     */ 
/*     */         
/*  74 */         alterBs.setInsureDto(dto);
/*  75 */         alterBs.setArchiveregDto(archiveregDto);
/*  76 */         alterBs.setFlag("A20007");
/*  77 */         alterBs.save();
/*     */       } 
/*  79 */       bs.save(Long.valueOf(jObj.getLong("aac001")));
/*     */     } 
/*     */     
/*  82 */     AuditManager.addAudit(aaz002);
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
/*     */   public void audit(Long aaz002) throws AppException {
/*  97 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 120 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\deathdatacheck\DeathDataCheckVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
