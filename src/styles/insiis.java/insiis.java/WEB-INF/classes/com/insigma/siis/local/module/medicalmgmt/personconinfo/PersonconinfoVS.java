/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.personconinfo;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.siis.local.business.common.bs.MedicalSearchBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PersonconinfoBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PersonconinfoBSDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kc55;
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
/*     */ public class PersonconinfoVS
/*     */   extends VSSupport
/*     */ {
/*     */   public Kc55 getcheckRetrieAdminAudit(PersonconinfoBSDTO bsdto) throws AppException {
/*  23 */     PersonconinfoBS bs = new PersonconinfoBS();
/*  24 */     return bs.checkRetrieAdminAudit(bsdto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEac014(Long aac001) throws AppException {
/*  31 */     MedicalSearchBS bs = new MedicalSearchBS();
/*  32 */     return bs.getEac014(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEac015(Long aac001) throws AppException {
/*  38 */     MedicalSearchBS bs = new MedicalSearchBS();
/*  39 */     return bs.getEac015(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEac016(Long aac001) throws AppException {
/*  46 */     MedicalSearchBS bs = new MedicalSearchBS();
/*  47 */     return bs.getEac016(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTelToAcc001(Long aac001) throws AppException {
/*  54 */     MedicalSearchBS bs = new MedicalSearchBS();
/*  55 */     return bs.getTelToAcc001(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAae005dy(Long aac001) throws AppException {
/*  62 */     MedicalSearchBS bs = new MedicalSearchBS();
/*  63 */     return bs.getAae005dy(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAae005zj(Long aac001) throws AppException {
/*  71 */     MedicalSearchBS bs = new MedicalSearchBS();
/*  72 */     return bs.getAae005zj(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEac101zj(Long aac001) throws AppException {
/*  79 */     MedicalSearchBS bs = new MedicalSearchBS();
/*  80 */     return bs.getEac101zj(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAae006dy(Long aac001) throws AppException {
/*  87 */     MedicalSearchBS bs = new MedicalSearchBS();
/*  88 */     return bs.getAae006dy(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAae007dy(Long aac001) throws AppException {
/*  95 */     MedicalSearchBS bs = new MedicalSearchBS();
/*  96 */     return bs.getAae007dy(aac001);
/*     */   }
/*     */   
/*     */   public Kc55 save(PersonconinfoBSDTO bsdto) throws AppException {
/* 100 */     PersonconinfoBS bs = new PersonconinfoBS();
/*     */     
/* 102 */     if (bsdto.getFlag().equals("1")) {
/* 103 */       return bs.goback(bsdto);
/*     */     }
/*     */     
/* 106 */     return bs.save(bsdto);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\personconinfo\PersonconinfoVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
