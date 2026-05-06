/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.enterprisealter;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDetailDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.oldage.bs.CompanyChangeDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.CompanyInfoDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterprisealterBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterprisealterDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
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
/*     */ public class EnterprisealterVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<EnterprisealterDTO> findOldageInfo(String aaz001, String aac001, String param1) throws AppException {
/*  33 */     EnterprisealterBS bs = new EnterprisealterBS();
/*  34 */     return bs.findOldageInfo(aaz001, aac001, param1);
/*     */   }
/*     */   
/*     */   public CompanyInfoDTO getEnterpriseaInfo(String aab001n) throws AppException {
/*  38 */     return (new EnterprisealterBS()).getEnterpriseaInfo(aab001n);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(CompanyChangeDTO companyChangeDTO) throws AppException {
/*  45 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10025", "2");
/*     */ 
/*     */     
/*  48 */     SysCal syscal = new SysCal();
/*  49 */     JSONArray jList = JSONArray.fromObject(companyChangeDTO.getListData());
/*     */     
/*  51 */     List<ArchivesAlterDTO> list_dto = new ArrayList<ArchivesAlterDTO>();
/*  52 */     for (int i = 0; i < jList.size(); i++) {
/*  53 */       JSONObject jObj = jList.getJSONObject(i);
/*  54 */       ArchivesAlterDTO dto = new ArchivesAlterDTO();
/*  55 */       Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD3");
/*  56 */       dto.setAaz002(aaz002);
/*  57 */       dto.setAae002(syscal.getPyym());
/*  58 */       dto.setAaz308(aaz308);
/*  59 */       dto.setAac001(Long.valueOf(jObj.getString("aac001")));
/*  60 */       dto.setAaz159(Long.valueOf(jObj.getString("aaz159")));
/*  61 */       list_dto.add(dto);
/*     */     } 
/*     */     
/*  64 */     EnterprisealterBS enterprisealterBS = new EnterprisealterBS();
/*     */     
/*  66 */     for (ArchivesAlterDTO newArchivesAlterDTO : list_dto) {
/*     */       
/*  68 */       ArchivesAlterDetailDTO archivesAlterDetailDTO = new ArchivesAlterDetailDTO();
/*  69 */       archivesAlterDetailDTO.setAaz308(newArchivesAlterDTO.getAaz308());
/*  70 */       archivesAlterDetailDTO.setEae001("AC60");
/*  71 */       archivesAlterDetailDTO.setEae015("AAZ001");
/*  72 */       archivesAlterDetailDTO.setEae016("鍗曚綅ID");
/*  73 */       archivesAlterDetailDTO.setEae017(companyChangeDTO.getAaz001());
/*  74 */       archivesAlterDetailDTO.setEae018(companyChangeDTO.getAaz001n());
/*     */ 
/*     */       
/*  77 */       List<ArchivesAlterDetailDTO> items = new ArrayList<ArchivesAlterDetailDTO>();
/*  78 */       items.add(archivesAlterDetailDTO);
/*     */       
/*  80 */       enterprisealterBS.setArchivesAlterDTO(newArchivesAlterDTO);
/*  81 */       enterprisealterBS.setItems(items);
/*  82 */       enterprisealterBS.save();
/*     */     } 
/*     */     
/*  85 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  96 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 109 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\enterprisealter\EnterprisealterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
