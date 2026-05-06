/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.jbbenefitonline221;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.jbbenefitonline221BS;
/*     */ import com.insigma.siis.local.module.oldagemgmt.jbbenefitonline221.jbbenefitonline221DTO;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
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
/*     */ public class jbbenefitonline221VS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> getCheckPerson(Long aac001) throws AppException {
/*  36 */     return (new jbbenefitonline221BS()).getCheckPerson(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void checkPersonInsure(Long aac001, String aae140) throws AppException {
/*  45 */     (new jbbenefitonline221BS()).checkPersonInsure(aac001, aae140, "0");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getac10(Long aac001) throws AppException {
/*  55 */     return (new jbbenefitonline221BS()).getac01(aac001);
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
/*     */   
/*     */   public jbbenefitonline221DTO calculateBenefitOnline(Long aac001, String aae140, Long aae030, String eac044) throws AppException {
/*  70 */     jbbenefitonline221DTO jbbenefitonline221DTO = new jbbenefitonline221DTO();
/*  71 */     jbbenefitonline221BS bsonline = new jbbenefitonline221BS();
/*  72 */     jbbenefitonline221DTO.setAac001(aac001);
/*  73 */     jbbenefitonline221DTO.setAae140(aae140);
/*  74 */     jbbenefitonline221DTO.setAae042(aae030);
/*  75 */     List<BenefitDTO> list_aaz159 = bsonline.calculateBenefitOnline(aac001, aae140);
/*  76 */     List<BenefitDTO> list1_aaz159 = bsonline.calculateBenefitOnline(aac001, "17");
/*     */     
/*  78 */     bsonline.OldAccountAccrual(list_aaz159, "4", aae030);
/*     */     
/*  80 */     bsonline.OldAccountAccrual(list1_aaz159, "4", aae030);
/*     */     
/*  82 */     KeyAndValueDTO<Double, Double> dto = bsonline.getIncumbencyPersonnelAccount(list_aaz159);
/*  83 */     jbbenefitonline221DTO.setAae020((Double)dto.getKey());
/*  84 */     jbbenefitonline221DTO.setAae021((Double)dto.getValue());
/*     */     
/*  86 */     KeyAndValueDTO<Double, Double> dto1 = bsonline.getIncumbencyPersonnelAccount(list1_aaz159);
/*  87 */     jbbenefitonline221DTO.setAae022((Double)dto1.getValue());
/*  88 */     jbbenefitonline221DTO.setAae023((Double)dto1.getKey());
/*  89 */     jbbenefitonline221DTO.setEac046(Double.valueOf(Arith.add(((Double)dto.getKey()).doubleValue(), ((Double)dto1.getValue()).doubleValue())));
/*     */     
/*  91 */     return jbbenefitonline221DTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(jbbenefitonline221DTO jbbenefitonline221DTO1) throws AppException {
/* 101 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 102 */     logDto.setAaa121("T20022");
/*     */     
/*     */     try {
/* 105 */       this.aaz002 = BusinessLogBS.initializeBusLog(logDto.getAaa121(), "2");
/* 106 */     } catch (Exception e) {
/* 107 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 109 */     jbbenefitonline221BS bs = new jbbenefitonline221BS(this.aaz002, jbbenefitonline221DTO1);
/* 110 */     bs.save();
/* 111 */     Long aac001 = jbbenefitonline221DTO1.getAac001();
/* 112 */     AuditManager.addAudit(aac001);
/* 113 */     PrintManager.addBillPrint("JX01010925", "", "aac001 " + jbbenefitonline221DTO1.getAac001() + " eae021 " + jbbenefitonline221DTO1.getEae021() + " aae136 " + jbbenefitonline221DTO1.getAae136() + " aae042 " + jbbenefitonline221DTO1.getAae042(), true, 1);
/*     */ 
/*     */ 
/*     */     
/* 117 */     return this.aaz002;
/*     */   }
/*     */   
/*     */   public void audit(Long aac001) throws AppException {
/* 121 */     jbbenefitonline221BS bs = new jbbenefitonline221BS();
/* 122 */     HBSession session = HBUtil.getHBSession();
/* 123 */     Query query = session.createQuery("from Ac02 where aac001 =:aac001   and eac070 in ('0','1') and aae140 ='12' ");
/* 124 */     query.setLong("aac001", aac001.longValue());
/* 125 */     List<Ac02> list = query.list();
/* 126 */     if (((Ac02)list.get(0)).getAac008().equals("1"))
/* 127 */       bs.endinsure(aac001); 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\jbbenefitonline221\jbbenefitonline221VS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
