/*     */ package WEB.com.insigma.siis.local.business.ruralmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab03;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.OrgInsureRegDTO;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class OrgInfoPublicBS
/*     */   extends BSSupport
/*     */   implements IEvent {
/*     */   private OrgInsureRegDTO orgInsureRegDTO;
/*     */   
/*     */   public OrgInsureRegDTO getOrgInsureRegDTO() {
/*  25 */     return this.orgInsureRegDTO;
/*     */   }
/*     */   
/*     */   public void setOrgInsureRegDTO(OrgInsureRegDTO orgInsureRegDTO) {
/*  29 */     this.orgInsureRegDTO = orgInsureRegDTO;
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
/*     */   public void eab001Verify(String eab001) throws AppException {
/*  43 */     HBSession sess = HBUtil.getHBSession();
/*  44 */     String hql = "from Ab01 a where a.eab001=:eab001";
/*  45 */     Query query = sess.createQuery(hql);
/*  46 */     query.setString("eab001", eab001);
/*     */     
/*  48 */     List<Ab01> list = query.list();
/*     */     
/*  50 */     if (!list.isEmpty()) {
/*  51 */       throw new AppException("杈撳叆鐨勫崟浣嶇紪鐮佸凡瀛樺湪,璇烽噸鏂拌緭鍏ワ紒");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*  59 */     Long aaz001 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ001")));
/*     */ 
/*     */     
/*  62 */     SysCal syscal = new SysCal();
/*     */     
/*  64 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  66 */     Ab01 ab01 = new Ab01();
/*  67 */     BeanUtil.propertyCopy(this.orgInsureRegDTO, ab01);
/*  68 */     ab01.setAaz001(aaz001);
/*  69 */     ab01.setAab020("900");
/*  70 */     ab01.setEab010("0");
/*  71 */     ab01.setEab014("4");
/*  72 */     sess.save(ab01);
/*     */     
/*  74 */     Ae10 ae10 = new Ae10();
/*  75 */     BeanUtil.propertyCopy(this.orgInsureRegDTO, ae10);
/*  76 */     ae10.setAaz001(aaz001);
/*  77 */     ae10.setAae045("鍐滀繚鏂板");
/*  78 */     ae10.setAae047(Long.valueOf(Long.parseLong(DateUtil.formatDate(HBUtil.getSysdate()).replaceAll("-", ""))));
/*  79 */     sess.save(ae10);
/*     */     
/*  81 */     Ab02 ab02 = new Ab02();
/*  82 */     BeanUtil.propertyCopy(this.orgInsureRegDTO, ab02);
/*  83 */     ab02.setAaz040(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ040"))));
/*  84 */     ab02.setAaz001(aaz001);
/*  85 */     ab02.setAae140("14");
/*  86 */     ab02.setAab033("3");
/*  87 */     ab02.setAab050(Long.valueOf(Long.parseLong(DateUtil.formatDate(HBUtil.getSysdate()).replaceAll("-", ""))));
/*     */     
/*  89 */     ab02.setAab051("2");
/*  90 */     ab02.setAaz289(new Long(0L));
/*  91 */     sess.save(ab02);
/*     */     
/*  93 */     Ab03 ab03 = new Ab03();
/*  94 */     ab03.setEab017(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAB017"))));
/*  95 */     ab03.setAaz001(aaz001);
/*  96 */     ab03.setAaz312("EAB009N");
/*  97 */     ab03.setAaz313(this.orgInsureRegDTO.getEab009n());
/*  98 */     sess.save(ab03);
/*     */     
/* 100 */     return null;
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {}
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmgmt\bs\OrgInfoPublicBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
