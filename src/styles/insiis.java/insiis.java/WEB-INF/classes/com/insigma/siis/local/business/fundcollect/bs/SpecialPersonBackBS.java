/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.comm.CodeManager;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Aa51DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac45DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.DeferredParaBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionCalculateIntFace;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ public class SpecialPersonBackBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<Ac45DTO> calculates(String aab034, Double aic020, Double aaa116, SubsequentCollectionDTO dto, SubsequentCollectionCalculateIntFace ifs, boolean flag) throws AppException {
/*  25 */     if (dto.getList().size() < 1)
/*  26 */       throw new AppException("娌℃湁闇€瑕佺即璐圭殑淇℃伅锛?); 
/*  27 */     HBSession session = HBUtil.getHBSession();
/*  28 */     for (int i = 0; i < dto.getList().size(); i++) {
/*  29 */       ((SubsequentCollectionDTO.Inner)dto.getList().get(i)).setAab033(dto.getAab033());
/*  30 */       if (ifs.getNoSubsequentCollectionInsurance().contains((
/*  31 */           (SubsequentCollectionDTO.Inner)dto.getList().get(i)).getAae140())) {
/*  32 */         throw new AppException(
/*  33 */             String.valueOf(CodeManager.getValueByCode("AAE140", ((SubsequentCollectionDTO.Inner)dto.getList().get(i)).getAae140())) + 
/*  34 */             "涓嶈兘缂磋垂锛?);
/*     */       }
/*     */     } 
/*  37 */     List<Ac45DTO> list = new ArrayList<Ac45DTO>();
/*  38 */     List<Aa51DTO> list_aa51 = new ArrayList<Aa51DTO>();
/*  39 */     Ac01 ac01 = null;
/*  40 */     Long aaa054 = new Long(0L);
/*  41 */     for (int j = 0; j < dto.getList().size(); j++) {
/*  42 */       ifs.checkBegin(((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEaz036(), (
/*  43 */           (SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEaz037(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAae140());
/*  44 */       list_aa51.clear();
/*  45 */       Query query = session
/*  46 */         .createQuery("select a from Ac01 a,Ac02 b where a.aac001 = b.aac001 and b.aaz159=:aaz159");
/*  47 */       query.setLong("aaz159", ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAaz159().longValue());
/*  48 */       if (((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAae140().startsWith("2")) {
/*  49 */         ac01 = query.list().get(0);
/*  50 */         aaa054 = Long.valueOf(String.valueOf((int)Arith.div(
/*  51 */                 DateUtil.monthsBetween_D(DateUtil.sysDateToNum(), 
/*  52 */                   ac01.getAac006()), 12.0D)));
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  59 */       DeferredParaBS bs = new DeferredParaBS();
/*  60 */       list_aa51 = bs.get_DeferredPara(dto.getAaa121(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEaz036(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEaz037(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAaz157(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAic020(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEaa048(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAae140(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEzd001(), aaa054, flag);
/*  61 */       list.addAll(
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  68 */           calculatethree(dto.getAaa121(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAaz157(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAaz159(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAaz001(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAac001(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAae140(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEzd001(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAab033(), dto.getEaa035(), dto.getEaz133(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEac003(), dto.getAaa115(), list_aa51, ifs));
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  77 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac45DTO> calculatethree(String aaa121, Long aaz157, Long aaz159, Long aaz001, Long aac001, String aae140, String ezd001, String aab033, String eaa035, String eaz133, Long eac003, String aaa115, List<Aa51DTO> lst, SubsequentCollectionCalculateIntFace ifs) throws AppException {
/*  85 */     if (lst == null || lst.size() < 1)
/*  86 */       return null; 
/*  87 */     List<Ac45DTO> list = new ArrayList<Ac45DTO>();
/*  88 */     for (int i = 0; i < lst.size(); i++) {
/*  89 */       Ac45DTO ac45 = new Ac45DTO();
/*  90 */       ac45.setAaa121(aaa121);
/*  91 */       ac45.setAaz157(aaz157);
/*  92 */       ac45.setAaz159(aaz159);
/*  93 */       ac45.setAaz001(aaz001);
/*  94 */       ac45.setAac001(aac001);
/*  95 */       ac45.setAae140(((Aa51DTO)lst.get(i)).getAae140());
/*  96 */       ac45.setAab033(aab033);
/*  97 */       ac45.setEac003(eac003);
/*  98 */       ac45.setAaa115(aaa115);
/*  99 */       ac45.setEaa035(eaa035);
/* 100 */       ac45.setEaz133(eaz133);
/* 101 */       ac45.setEzd001(ezd001);
/* 102 */       ifs.calculate(ac45, lst.get(i), eac003);
/* 103 */       list.add(ac45);
/*     */     } 
/* 105 */     return list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\SpecialPersonBackBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
