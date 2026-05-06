/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.OrgFunAdjustDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ab10;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Aba1;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Aba2;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Aba2Id;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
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
/*     */ public class OrgFunAdjustEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private OrgFunAdjustDTO orgFunAdjustDTO;
/*     */   private Long aaz308;
/*     */   private List<Aba2> aba2List;
/*     */   private List<OrgFunAdjustDTO> orgFundlist;
/*     */   
/*     */   public Object save() throws AppException {
/*     */     Long aaz308;
/*  38 */     HBSession session = HBUtil.getHBSession();
/*  39 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  40 */     eventDto.setAaz002(this.orgFunAdjustDTO.getAaz002());
/*  41 */     eventDto.setAaz309("ABA1");
/*     */     
/*     */     try {
/*  44 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  45 */     } catch (Exception e) {
/*  46 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */     } 
/*  48 */     Aba1 aba1 = new Aba1();
/*  49 */     aba1.setAaz308(aaz308);
/*  50 */     aba1.setAae002((new SysCal()).getOpym());
/*  51 */     aba1.setAaz002(this.orgFunAdjustDTO.getAaz002());
/*  52 */     aba1.setAae013(this.orgFunAdjustDTO.getAae013());
/*  53 */     aba1.setAaz001(this.orgFunAdjustDTO.getAaz001());
/*  54 */     session.save(aba1);
/*  55 */     for (int i = 0; i < this.orgFundlist.size(); i++) {
/*  56 */       Aba2 aba2 = new Aba2();
/*  57 */       Aba2Id aba2Id = new Aba2Id();
/*  58 */       aba2Id.setAae140(((OrgFunAdjustDTO)this.orgFundlist.get(i)).getAae140());
/*  59 */       aba2Id.setAaz308(aaz308);
/*  60 */       aba2Id.setAaz001(((OrgFunAdjustDTO)this.orgFundlist.get(i)).getAaz001());
/*  61 */       aba2.setAab033(((OrgFunAdjustDTO)this.orgFundlist.get(i)).getAab033());
/*  62 */       aba2.setEaa035("1");
/*  63 */       aba2.setAab120(((OrgFunAdjustDTO)this.orgFundlist.get(i)).getAab120());
/*  64 */       aba2.setAae020(((OrgFunAdjustDTO)this.orgFundlist.get(i)).getAae020());
/*  65 */       aba2.setAae022(((OrgFunAdjustDTO)this.orgFundlist.get(i)).getAae022());
/*  66 */       aba2.setEab024(((OrgFunAdjustDTO)this.orgFundlist.get(i)).getEab024());
/*  67 */       aba2.setId(aba2Id);
/*  68 */       session.save(aba2);
/*     */     } 
/*  70 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  78 */     Query query_aba2 = HBUtil.getHBSession().createQuery(
/*  79 */         "from Aba2 a where a.id.aaz308=:aaz308");
/*  80 */     query_aba2.setLong("aaz308", aaz308.longValue());
/*  81 */     this.aba2List = query_aba2.list();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/*  89 */     HBSession session = HBUtil.getHBSession();
/*  90 */     for (int i = 0; i < this.aba2List.size(); i++) {
/*  91 */       Ab10 ab10 = new Ab10();
/*  92 */       ab10.setEaz035(Long.valueOf(HBUtil.getSequence("SQ_EAZ035")));
/*  93 */       ab10.setEaz058(Long.valueOf(HBUtil.getSequence("SQ_EAZ058")));
/*  94 */       ab10.setAaz001(((Aba2)this.aba2List.get(i)).getId().getAaz001());
/*  95 */       ab10.setAae140(((Aba2)this.aba2List.get(i)).getId().getAae140());
/*  96 */       ab10.setAab033(((Aba2)this.aba2List.get(i)).getAab033());
/*  97 */       ab10.setAac001(Long.valueOf(0L));
/*  98 */       Query ab01query = session.createQuery("from Ab01 a where a.aaz001=" + ((Aba2)this.aba2List.get(i)).getId().getAaz001());
/*  99 */       List<Ab01> ab01list = ab01query.list();
/* 100 */       ab10.setAab019(((Ab01)ab01list.get(0)).getAab019());
/* 101 */       ab10.setAab020(((Ab01)ab01list.get(0)).getAab020());
/* 102 */       ab10.setAae002((new SysCal()).getOpym());
/*     */ 
/*     */ 
/*     */       
/* 106 */       ab10.setAae020(((Aba2)this.aba2List.get(i)).getAae020());
/* 107 */       ab10.setAae021(Double.valueOf(0.0D));
/* 108 */       ab10.setAae022(((Aba2)this.aba2List.get(i)).getAae022());
/* 109 */       ab10.setAae023(Double.valueOf(0.0D));
/* 110 */       ab10.setAae024(Double.valueOf(0.0D));
/* 111 */       ab10.setAae025(Double.valueOf(0.0D));
/* 112 */       ab10.setAae026(Double.valueOf(0.0D));
/* 113 */       ab10.setAae027(Double.valueOf(0.0D));
/* 114 */       ab10.setAae028(Double.valueOf(0.0D));
/* 115 */       ab10.setAae029(Double.valueOf(0.0D));
/* 116 */       ab10.setAae079(Long.valueOf(0L));
/*     */       
/* 118 */       if (((Aba2)this.aba2List.get(i)).getAab120().doubleValue() < 0.0D || ((Aba2)this.aba2List.get(i)).getEab024().doubleValue() < 0.0D || ((Aba2)this.aba2List.get(i)).getAae020().doubleValue() < 0.0D || ((Aba2)this.aba2List.get(i)).getAae022().doubleValue() < 0.0D) {
/* 119 */         ab10.setAaa121("A30001");
/*     */       } else {
/* 121 */         ab10.setAaa121("A30003");
/*     */       } 
/* 123 */       ab10.setAaz308(((Aba2)this.aba2List.get(i)).getId().getAaz308());
/* 124 */       ab10.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 125 */       ab10.setAae036((new SysCal()).getSysdate());
/*     */       
/* 127 */       ab10.setEad001(Long.valueOf(0L));
/* 128 */       ab10.setEaa035("1");
/* 129 */       ab10.setAaa027("330728");
/* 130 */       ab10.setAae017("0");
/* 131 */       ab10.setAae078("0");
/* 132 */       ab10.setAab119(Long.valueOf(1L));
/* 133 */       session.save(ab10);
/*     */     } 
/*     */   }
/*     */   
/*     */   public OrgFunAdjustDTO getOrgFunAdjustDTO() {
/* 138 */     return this.orgFunAdjustDTO;
/*     */   }
/*     */   public void setOrgFunAdjustDTO(OrgFunAdjustDTO orgFunAdjustDTO) {
/* 141 */     this.orgFunAdjustDTO = orgFunAdjustDTO;
/*     */   }
/*     */   public List<OrgFunAdjustDTO> getOrgFundlist() {
/* 144 */     return this.orgFundlist;
/*     */   }
/*     */   public void setOrgFundlist(List<OrgFunAdjustDTO> orgFundlist) {
/* 147 */     this.orgFundlist = orgFundlist;
/*     */   }
/*     */   public Long getAaz308() {
/* 150 */     return this.aaz308;
/*     */   }
/*     */   public void setAaz308(Long aaz308) {
/* 153 */     this.aaz308 = aaz308;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\OrgFunAdjustEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
