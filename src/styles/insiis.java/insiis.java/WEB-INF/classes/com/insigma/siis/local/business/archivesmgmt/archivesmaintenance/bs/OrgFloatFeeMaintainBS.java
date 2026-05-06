/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab04;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgFloatFeeMaintainDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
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
/*     */ 
/*     */ 
/*     */ public class OrgFloatFeeMaintainBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<OrgFloatFeeMaintainDTO> getOrgFloatFeeInfo() throws AppException {
/*  32 */     Query query = HBUtil.getHBSession().createQuery("from Ab04 a");
/*  33 */     List<Ab04> ab04list = query.list();
/*  34 */     if (ab04list.size() <= 0) {
/*  35 */       throw new AppException("鏈壘鍒板崟浣嶆诞鍔ㄨ垂鐜囧弬鏁颁俊鎭?);
/*     */     }
/*  37 */     List<OrgFloatFeeMaintainDTO> list = new ArrayList<OrgFloatFeeMaintainDTO>();
/*  38 */     for (Ab04 i : ab04list) {
/*  39 */       OrgFloatFeeMaintainDTO dto = new OrgFloatFeeMaintainDTO();
/*  40 */       CopyIgnoreProperty.copy(i, dto);
/*  41 */       list.add(dto);
/*     */     } 
/*  43 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(OrgFloatFeeMaintainDTO feeDto) throws AppException {
/*  53 */     if (feeDto.getFlag().longValue() == 0L) {
/*  54 */       Ab04 ab04add = new Ab04();
/*  55 */       CopyIgnoreProperty.copy(feeDto, ab04add);
/*  56 */       ab04add.setEab020(Long.valueOf(HBUtil.getSequence("SQ_EAB020")));
/*  57 */       HBUtil.getHBSession().save(ab04add);
/*     */     } else {
/*     */       
/*  60 */       Ab04 ab04update = new Ab04();
/*  61 */       CopyIgnoreProperty.copy(feeDto, ab04update);
/*  62 */       HBUtil.getHBSession().update(ab04update);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OrgFloatFeeMaintainDTO load(Long aaz001) throws AppException {
/*  71 */     HBSession session = HBUtil.getHBSession();
/*  72 */     Query query = session.createQuery("from Ab01 a where a.aaz001=:aaz001");
/*  73 */     query.setLong("aaz001", aaz001.longValue());
/*  74 */     List<Ab01> ab01Lst = query.list();
/*  75 */     if (ab01Lst.size() <= 0) {
/*  76 */       throw new AppException("鍗曚綅缂栫爜涓嶅瓨鍦?);
/*     */     }
/*  78 */     Ab01 ab01 = ab01Lst.get(0);
/*  79 */     Ae10 ae10 = (Ae10)session.get(Ae10.class, aaz001);
/*  80 */     OrgFloatFeeMaintainDTO dto = new OrgFloatFeeMaintainDTO();
/*     */ 
/*     */     
/*  83 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<OrgFloatFeeMaintainDTO> getOrgFeeInfoByAaz001(Long aaz001) throws AppException {
/*  94 */     Query query = HBUtil.getHBSession().createQuery("from Ab04 a where a.aaz001=" + aaz001);
/*  95 */     List<Ab04> ab04list = query.list();
/*  96 */     if (ab04list.size() <= 0) {
/*  97 */       throw new AppException("鏈壘鍒板崟浣嶆诞鍔ㄨ垂鐜囧弬鏁颁俊鎭?);
/*     */     }
/*  99 */     List<OrgFloatFeeMaintainDTO> list = new ArrayList<OrgFloatFeeMaintainDTO>();
/* 100 */     for (Ab04 i : ab04list) {
/* 101 */       OrgFloatFeeMaintainDTO dto = new OrgFloatFeeMaintainDTO();
/* 102 */       CopyIgnoreProperty.copy(i, dto);
/* 103 */       list.add(dto);
/*     */     } 
/* 105 */     return list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\OrgFloatFeeMaintainBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
