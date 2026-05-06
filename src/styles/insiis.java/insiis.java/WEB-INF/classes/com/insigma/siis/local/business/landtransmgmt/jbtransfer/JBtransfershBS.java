/*     */ package WEB.com.insigma.siis.local.business.landtransmgmt.jbtransfer;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ic18;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.module.insuredmgmt.jbtransfer.Grid1DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.jbtransfersh.JBtransfershForm;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.Date;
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
/*     */ public class JBtransfershBS
/*     */   extends BSSupport
/*     */ {
/*     */   private Ic18 ic18;
/*     */   
/*     */   public Long getAaz159(Long aac001, String aae140) throws AppException {
/*  47 */     HBSession sess = HBUtil.getHBSession();
/*  48 */     List<Ac20> li_ac20 = sess.createQuery("from Ac20 where aac001=" + aac001 + " and aae140='" + aae140 + "'").list();
/*  49 */     if (li_ac20.size() == 1) {
/*  50 */       return ((Ac20)li_ac20.get(0)).getAaz159();
/*     */     }
/*  52 */     throw new AppException("鍙備繚鍏崇郴鑾峰彇澶辫触");
/*     */   }
/*     */   public void save(JBtransfershForm form, Long aaz002) throws AppException {
/*     */     Long aaz308;
/*  56 */     List<Grid1DTO> grid = DateFactory.JsonOne(Grid1DTO.class, form.getSaveDate(), null);
/*  57 */     HBSession sess = HBUtil.getHBSession();
/*  58 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  59 */     eventDto.setAaz002(aaz002);
/*  60 */     eventDto.setAaz309("AC28");
/*     */ 
/*     */     
/*     */     try {
/*  64 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  65 */     } catch (Exception e) {
/*  66 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*     */     
/*  69 */     Ic18 ic18 = new Ic18();
/*  70 */     CopyIgnoreProperty.copy(form, ic18);
/*  71 */     Long aaz259 = new Long(HBUtil.getSequence("SQ_AAZ259"));
/*  72 */     ic18.setAaz259(aaz259);
/*  73 */     ic18.setAaz308(aaz308);
/*  74 */     ic18.setEac071(form.getEac071());
/*  75 */     ic18.setAac001(form.getAac001());
/*  76 */     ic18.setAaz002(aaz002);
/*  77 */     ic18.setAaz159(form.getAaz159());
/*  78 */     Date date = new Date();
/*  79 */     ic18.setAae033(DateFactory.DateTranLong8(date));
/*  80 */     ic18.setAae035(DateFactory.DateTranLong8(date));
/*  81 */     ic18.setAae036(date);
/*  82 */     ic18.setAaz160(aaz308);
/*  83 */     ic18.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  84 */     Double aae257 = Double.valueOf(0.0D);
/*  85 */     Double aae254 = Double.valueOf(0.0D);
/*  86 */     Double aae260 = Double.valueOf(0.0D);
/*  87 */     Long aae201 = Long.valueOf(0L);
/*     */     
/*  89 */     Double aic102 = Double.valueOf(0.0D);
/*  90 */     ic18.setEac071("9");
/*  91 */     ic18.setEad001(Long.valueOf(0L));
/*  92 */     ic18.setEad137(Long.valueOf(9L));
/*  93 */     ic18.setAae201(aae201);
/*  94 */     ic18.setAic102(aic102);
/*  95 */     ic18.setAae257(aae257);
/*  96 */     ic18.setAae254(aae254);
/*  97 */     ic18.setAae260(aae260);
/*  98 */     ic18.setAic102(aic102);
/*  99 */     ic18.setAic079(Long.valueOf(12L));
/* 100 */     sess.save(ic18);
/* 101 */     PrintManager.addBillPrint("JX01019097", "", "aaz308 " + aaz308, true, 1);
/* 102 */     PrintManager.addBillPrint("JX01019098", "", "aaz308 " + aaz308, true, 1);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landtransmgmt\jbtransfer\JBtransfershBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
