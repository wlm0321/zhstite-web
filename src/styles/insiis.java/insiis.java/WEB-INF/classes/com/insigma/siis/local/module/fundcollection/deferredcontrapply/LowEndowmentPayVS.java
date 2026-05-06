/*     */ package WEB.com.insigma.siis.local.module.fundcollection.deferredcontrapply;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac45DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.DeferredContrApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffFill;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffSubsequentCollectionBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionCalculateIntFace;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac45;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class LowEndowmentPayVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long sno;
/*     */   
/*     */   public List<Ac20DTO> getPersonnelEndowmentInfo(Long aac001, Long aaz001) throws AppException {
/*  45 */     List<Ac20DTO> list = (new ArchivesPublicBS()).getFillInsuranceInfo(aac001, aaz001, "1");
/*  46 */     List<Ac20DTO> ac20Lst = new ArrayList<Ac20DTO>();
/*  47 */     if (list == null || list.isEmpty()) {
/*  48 */       throw new AppException("璇ヤ汉鍛樻病鏈夊吇鑰佸弬淇濅俊鎭?");
/*     */     }
/*  50 */     for (int i = 0; i < list.size(); i++) {
/*  51 */       if (((Ac20DTO)list.get(i)).getAae140().equals("10")) {
/*  52 */         Ac20DTO dto = list.get(i);
/*  53 */         ac20Lst.add(dto);
/*     */       } 
/*     */     } 
/*     */     
/*  57 */     if (ac20Lst != null && !ac20Lst.isEmpty()) {
/*  58 */       return ac20Lst;
/*     */     }
/*  60 */     throw new AppException("璇ヤ汉鍛樻病鏈夊吇鑰佸弬淇濅俊鎭?");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String checkEaz133(Long aaz001) throws AppException {
/*  66 */     return (new StaffFill()).getEab014(aaz001);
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
/*     */   public List<Ac45DTO> lowEndowmentcalculate(String grid, String aaa121, String aaa115, String eaa035, String eaz133) throws AppException {
/*  78 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  79 */     JSONArray jList = JSONArray.fromObject(grid);
/*  80 */     SubsequentCollectionDTO dto = new SubsequentCollectionDTO();
/*  81 */     dto.setAaa115(aaa115);
/*  82 */     dto.setAaa121(aaa121);
/*  83 */     dto.setEaz133(eaz133);
/*  84 */     for (int i = 0; i < jList.size(); i++) {
/*  85 */       JSONObject jObj = jList.getJSONObject(i);
/*  86 */       boolean checked = jObj.getBoolean("check");
/*  87 */       if (checked) {
/*  88 */         Long eaz036 = Long.valueOf(jObj.getLong("eaz036"));
/*  89 */         Long eaz037 = Long.valueOf(jObj.getLong("eaz037"));
/*  90 */         double aic020 = jObj.getDouble("aic020");
/*  91 */         double eaa048 = jObj.getDouble("eaa048");
/*  92 */         Long aaz157 = Long.valueOf(jObj.getLong("aaz157"));
/*  93 */         Long aaz001 = Long.valueOf(jObj.getLong("aaz001"));
/*  94 */         Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/*  95 */         Long aaz159 = Long.valueOf(jObj.getLong("aaz159"));
/*  96 */         String aac003 = jObj.getString("aac003");
/*  97 */         String aae140 = jObj.getString("aae140");
/*  98 */         String ezd001 = jObj.getString("ezd001");
/*  99 */         String aab033 = jObj.getString("aab033");
/* 100 */         dto.setParameters(aaz159, aaz157, aaz001, aac001, aac003, aae140, ezd001, aic020, eaa048, aab033, eaz036, eaz037);
/*     */       } 
/*     */     } 
/* 103 */     return bs.calculate(dto, (SubsequentCollectionCalculateIntFace)new StaffSubsequentCollectionBS(), true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object lowEndowmentSave(SubsequentCollectionDTO dto) throws AppException {
/* 112 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 113 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 114 */     logDto.setAaa121(dto.getAaa121());
/* 115 */     List<Ac45DTO> list = bs.calculate(dto, (SubsequentCollectionCalculateIntFace)new StaffSubsequentCollectionBS(), true);
/* 116 */     if (list == null || list.size() < 1) {
/* 117 */       throw new AppException("娌℃湁闇€瑕佺即璐圭殑淇℃伅锛?);
/*     */     }
/*     */     try {
/* 120 */       this.sno = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 121 */       dto.setSno(this.sno);
/* 122 */     } catch (Exception e) {
/* 123 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 125 */     (new DeferredContrApplyBS(this.sno)).save(list);
/* 126 */     AuditManager.addAudit(this.sno);
/* 127 */     PrintManager.addBillPrint("JX01010016", "", "sno " + this.sno, true, 1);
/* 128 */     PrintManager.addBillPrint("JX01010017", "", "sno " + this.sno, true, 1);
/* 129 */     PrintManager.addBillPrint("JX01010018", "", "sno " + this.sno, true, 1);
/* 130 */     PrintManager.addBillPrint("JX01010023", "", "sno " + this.sno, true, 1);
/* 131 */     return this.sno;
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/* 136 */     HBSession sess = HBUtil.getHBSession();
/* 137 */     Query query = sess.createQuery("from Aa50 where aaz002=:aaz002 ");
/* 138 */     query.setLong("aaz002", businessID.longValue());
/* 139 */     List<Aa50> listAa50 = query.list();
/* 140 */     if (listAa50.size() <= 0) {
/* 141 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 143 */     for (int i = 0; i < listAa50.size(); i++) {
/* 144 */       Long aaz308 = ((Aa50)listAa50.get(i)).getAaz308();
/* 145 */       Query query1 = sess.createQuery("from Ac45 where aaz308=:aaz308 and aaa121='A20098'");
/* 146 */       query1.setLong("aaz308", aaz308.longValue());
/* 147 */       List<Ac45> ac45Lst = query1.list();
/* 148 */       if (ac45Lst != null && !ac45Lst.isEmpty()) {
/* 149 */         for (int h = 0; h < ac45Lst.size(); h++) {
/* 150 */           Long aaz159 = ((Ac45)ac45Lst.get(h)).getAaz159();
/* 151 */           Long eaz036 = ((Ac45)ac45Lst.get(h)).getEaz036();
/* 152 */           Long eaz037 = ((Ac45)ac45Lst.get(h)).getEaz037();
/* 153 */           Query query2 = sess.createQuery("from Ac43 where aaz159=:aaz159 and ezd001='10' and aae003>=:eaz036 and aae003<=:eaz037 ");
/* 154 */           query2.setLong("aaz159", aaz159.longValue());
/* 155 */           query2.setLong("eaz036", eaz036.longValue());
/* 156 */           query2.setLong("eaz037", eaz037.longValue());
/* 157 */           List<Ac43> ac43Lst = query2.list();
/* 158 */           if (ac43Lst != null && !ac43Lst.isEmpty()) {
/* 159 */             for (int j = 0; j < ac43Lst.size(); j++) {
/* 160 */               Ac43 ac43 = ac43Lst.get(j);
/* 161 */               ac43.setEzd001("00");
/* 162 */               sess.update(ac43);
/*     */             } 
/*     */           }
/*     */         } 
/*     */       }
/*     */     } 
/* 168 */     sess.flush();
/* 169 */     (new DeferredContrApplyBS(businessID)).audit((SubsequentCollectionCalculateIntFace)new StaffSubsequentCollectionBS());
/*     */     
/* 171 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\deferredcontrapply\LowEndowmentPayVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
