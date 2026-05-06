/*     */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.disbility;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInfoDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.DisbilityRegisterAndPersonDTO;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.DisbilityRegisterBS;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn2;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acna;
/*     */ import com.insigma.siis.local.module.insuredmgmt.archivereg.ArchiveRegVSDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.List;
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
/*     */ public class DisabilityRegisterVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   private Long aaz308;
/*     */   
/*     */   public String checkIdCard(String idCard) throws AppException {
/*  39 */     IdCardManageBS bs = new IdCardManageBS();
/*  40 */     return bs.checkIdCard(idCard);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkIdCardRepeated(String idCard) throws AppException {
/*  51 */     PersonPublicBS bs = new PersonPublicBS();
/*  52 */     return bs.checkIdCardRepeated(idCard);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public char getSex(String idCard) throws AppException {
/*  63 */     IdCardManageBS bs = new IdCardManageBS();
/*  64 */     return bs.getSexFromIdCard(idCard);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBirthday(String idCard) throws AppException {
/*  75 */     IdCardManageBS bs = new IdCardManageBS();
/*  76 */     return bs.getBirthdayFromIdCard(idCard);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String createEac001() throws AppException {
/*  84 */     PersonPublicBS bs = new PersonPublicBS();
/*  85 */     return bs.createEac001();
/*     */   }
/*     */   public Long createAac001() throws AppException {
/*  88 */     PersonPublicBS bs = new PersonPublicBS();
/*  89 */     return bs.createAac001();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PersonInfoDTO getPerInfo_Qmcb(String aae135) throws AppException {
/*  99 */     return (new PersonPublicBS()).getPerInfo_Qmcb(aae135);
/*     */   }
/*     */   public String save(DisbilityRegisterAndPersonDTO drapd) throws AppException {
/* 102 */     this.aaz002 = BusinessLogBS.initializeBusLog("A78787", "1");
/* 103 */     this.aaz308 = BusinessLogBS.initializeBusEvent(this.aaz002, "AC01");
/* 104 */     drapd.setAaz002(this.aaz002);
/* 105 */     drapd.setAaz308(this.aaz308);
/* 106 */     drapd.setAaa029("1");
/* 107 */     drapd.setAaa084("1");
/* 108 */     drapd.setFlag("1");
/* 109 */     drapd.setAae147("1");
/* 110 */     drapd.setAld004("0");
/*     */     
/* 112 */     ArchiveRegVSDTO vsdto = new ArchiveRegVSDTO();
/*     */     
/* 114 */     HBSession sess = HBUtil.getHBSession();
/* 115 */     List<Acn2> li_acn2 = sess.createQuery("from Acn2 where aac001=" + drapd.getAac001()).list();
/* 116 */     Acn2 acn2 = null;
/* 117 */     if (li_acn2.size() > 0) {
/* 118 */       acn2 = li_acn2.get(0);
/*     */     } else {
/* 120 */       acn2 = new Acn2();
/* 121 */       CopyIgnoreProperty.copy(drapd, acn2);
/*     */     } 
/* 123 */     Acna acna = new Acna();
/* 124 */     Ac01 ac01 = new Ac01();
/* 125 */     CopyIgnoreProperty.copy(drapd, acna);
/* 126 */     CopyIgnoreProperty.copy(drapd, ac01);
/* 127 */     ac01.setAac028("1");
/* 128 */     acna.setCJLX(acna.getEac134());
/* 129 */     acna.setEac134("02");
/* 130 */     acn2.setEac134("02");
/* 131 */     acn2.setEac130(drapd.getEac130());
/* 132 */     acn2.setEac131(drapd.getEac131());
/* 133 */     acn2.setEac132(drapd.getEac132());
/* 134 */     DisbilityRegisterBS dr = new DisbilityRegisterBS();
/* 135 */     String str = dr.save(acna, acn2, ac01);
/* 136 */     AuditManager.addAudit(this.aaz002);
/* 137 */     return str;
/*     */   }
/*     */   public DisbilityRegisterAndPersonDTO seleOneAllInfo(Long aac001) throws AppException {
/* 140 */     return (new DisbilityRegisterBS()).seleOneAllInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 147 */     DisbilityRegisterBS dr = new DisbilityRegisterBS();
/* 148 */     dr.audit(aaz002);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\disbility\DisabilityRegisterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
