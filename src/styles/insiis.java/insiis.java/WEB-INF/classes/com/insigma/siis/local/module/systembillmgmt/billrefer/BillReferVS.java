/*     */ package WEB.com.insigma.siis.local.module.systembillmgmt.billrefer;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInfoDTO;
/*     */ import com.insigma.siis.local.business.systembillmgmt.bs.BillReferBS;
/*     */ import com.insigma.siis.local.business.systembillmgmt.bs.BillReferDTO;
/*     */ import com.insigma.siis.local.business.systembillmgmt.bs.OrgBillReferBS;
/*     */ import com.insigma.siis.local.business.systembillmgmt.bs.PersonReferBS;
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
/*     */ public class BillReferVS
/*     */   extends VSSupport
/*     */ {
/*     */   public void problemRefer(BillReferDTO dto) throws AppException {
/*  29 */     BillReferBS bs = new BillReferBS();
/*  30 */     bs.problemRefer(dto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BillReferDTO getBillInfoByModuleid(Long moduleid) throws AppException {
/*  40 */     return (new BillReferBS()).getBillInfoByModuleid(moduleid);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void sectionOfficeAuditing(BillReferDTO dto) throws AppException {
/*  49 */     BillReferBS bs = new BillReferBS();
/*  50 */     bs.sectionOfficeAuditing(dto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void guidanceAuditing(BillReferDTO dto) throws AppException {
/*  59 */     BillReferBS bs = new BillReferBS();
/*  60 */     bs.guidanceAuditing(dto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void moduleUpdate(BillReferDTO dto) throws AppException {
/*  69 */     BillReferBS bs = new BillReferBS();
/*  70 */     bs.moduleUpdate(dto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void xxTest(BillReferDTO dto) throws AppException {
/*  79 */     BillReferBS bs = new BillReferBS();
/*  80 */     bs.xxTest(dto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void ksTest(BillReferDTO dto) throws AppException {
/*  89 */     BillReferBS bs = new BillReferBS();
/*  90 */     bs.ksTest(dto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void billStateControl(BillReferDTO dto) throws AppException {
/*  99 */     BillReferBS bs = new BillReferBS();
/* 100 */     bs.billStateControl(dto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PersonInfoDTO getPersonInfo(String eac001) throws AppException {
/* 111 */     PersonPublicBS bs = new PersonPublicBS();
/* 112 */     return bs.getPersonInfo(eac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void personRefer(BillReferDTO dto) throws AppException {
/* 121 */     PersonReferBS bs = new PersonReferBS();
/* 122 */     bs.personRefer(dto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void personUpdate(BillReferDTO dto) throws AppException {
/* 131 */     PersonReferBS bs = new PersonReferBS();
/* 132 */     bs.personUpdate(dto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void personGuidanceAuditing(BillReferDTO dto) throws AppException {
/* 141 */     PersonReferBS bs = new PersonReferBS();
/* 142 */     bs.guidanceAuditing(dto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void reguidanceAuditing(BillReferDTO dto) throws AppException {
/* 151 */     PersonReferBS bs = new PersonReferBS();
/* 152 */     bs.reguidanceAuditing(dto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void confirm(BillReferDTO dto) throws AppException {
/* 161 */     PersonReferBS bs = new PersonReferBS();
/* 162 */     bs.confirm(dto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void personStateControl(BillReferDTO dto) throws AppException {
/* 171 */     PersonReferBS bs = new PersonReferBS();
/* 172 */     bs.personStateControl(dto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OrgInfoPublicDTO getOrgInfo(String eab001) throws AppException {
/* 182 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/* 183 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void orgRefer(BillReferDTO dto) throws AppException {
/* 192 */     OrgBillReferBS bs = new OrgBillReferBS();
/* 193 */     bs.problemRefer(dto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void orgSectionOfficeAuditing(BillReferDTO dto) throws AppException {
/* 202 */     OrgBillReferBS bs = new OrgBillReferBS();
/* 203 */     bs.sectionOfficeAuditing(dto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BillReferDTO getOrgBillInfoByModuleid(Long moduleid) throws AppException {
/* 213 */     return (new OrgBillReferBS()).getBillInfoByModuleid(moduleid);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void orgGuidanceAuditing(BillReferDTO dto) throws AppException {
/* 222 */     OrgBillReferBS bs = new OrgBillReferBS();
/* 223 */     bs.guidanceAuditing(dto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void orgxg(BillReferDTO dto) throws AppException {
/* 232 */     OrgBillReferBS bs = new OrgBillReferBS();
/* 233 */     bs.orgUpdate(dto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void orgXxTest(BillReferDTO dto) throws AppException {
/* 242 */     OrgBillReferBS bs = new OrgBillReferBS();
/* 243 */     bs.xxTest(dto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void orgBillStateControl(BillReferDTO dto) throws AppException {
/* 252 */     OrgBillReferBS bs = new OrgBillReferBS();
/* 253 */     bs.billStateControl(dto);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\systembillmgmt\billrefer\BillReferVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
