/*     */ package WEB.com.insigma.siis.local.module.accoutmgmt.medtransinapply;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccoutPublicBS;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.MedTransinApplyDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.MedTransinApplyEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OldageTransinApplysBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Kc05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.AuditingBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.finance.bs.FundTransInDetailDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.FundTransInRegEventBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalAccountBS;
/*     */ import com.insigma.siis.local.business.task.taskdto.ZY7106DTO;
/*     */ import com.insigma.siis.local.business.task.taskdto.ZYD01DTO;
/*     */ import com.insigma.siis.local.business.task.taskdto.ZYD12;
/*     */ import com.insigma.siis.local.business.task.tasktable.TaskTableBS;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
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
/*     */ public class MedTransinApplyVS
/*     */   extends VSSupport
/*     */ {
/*     */   public Boolean checkPersonIsMedicalTransferOrNot(Long aac001) throws AppException {
/*  51 */     if (!AuditingBS.checkPersonAuditingIsDoneOrNot(aac001, "kc05", "A20023").booleanValue()) {
/*  52 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囧尰淇濆紓鍦拌浆鍏ョ敵璇凤紝浣嗘湭瀹℃牳锛岃鍘诲鏍哥獥鍙ｏ紒");
/*     */     }
/*     */ 
/*     */     
/*  56 */     return Boolean.valueOf(false);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<ZYD12> getzyd12(Long aaz308) throws AppException {
/*  61 */     HBSession sess = HBUtil.getHBSession();
/*  62 */     List<ZYD12> zyd12lst = new ArrayList<ZYD12>();
/*  63 */     SQLQuery query = sess.createSQLQuery("select aaz159,aaz308,bke262,bke265,bke554 from ZY_D12 where aaz308=:aaz308");
/*  64 */     query.setLong("aaz308", aaz308.longValue());
/*  65 */     Iterator<Object[]> ite = query.list().iterator();
/*  66 */     while (ite.hasNext()) {
/*  67 */       Object[] obj = ite.next();
/*  68 */       ZYD12 d12dto = new ZYD12();
/*  69 */       d12dto.setAaz159(Long.valueOf(Long.parseLong(obj[0].toString())));
/*  70 */       d12dto.setAaz308(Long.valueOf(Long.parseLong(obj[1].toString())));
/*  71 */       d12dto.setBke262((obj[2] == null) ? "" : obj[2].toString());
/*  72 */       d12dto.setBke265((obj[3] == null) ? "" : obj[3].toString());
/*  73 */       d12dto.setBke554((obj[4] == null) ? "" : obj[4].toString());
/*  74 */       zyd12lst.add(d12dto);
/*     */     } 
/*  76 */     return zyd12lst;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<ZYD01DTO> getzyd01(Long aaz308, Long aac001) throws AppException {
/*  81 */     HBSession sess = HBUtil.getHBSession();
/*  82 */     String aab301 = "330400";
/*  83 */     List<?> aab301List = sess.createSQLQuery("select b.aab301 from ac20ac25 a,ae10 b where a.aaz001=b.aaz001 and  aac001=" + aac001 + " and aae140=20 and aac031=1").list();
/*  84 */     if (aab301List.size() > 0) {
/*  85 */       aab301 = aab301List.get(0).toString();
/*     */     }
/*     */ 
/*     */     
/*  89 */     List<ZYD01DTO> zyd01lst = new ArrayList<ZYD01DTO>();
/*  90 */     SQLQuery query = sess.createSQLQuery("select aab301,aae140,bac213,aae030,aae031 from ZY_D01 where aaz308=:aaz308 and aae140='310' order by xh");
/*  91 */     query.setLong("aaz308", aaz308.longValue());
/*  92 */     Iterator<Object[]> ite = query.list().iterator();
/*  93 */     while (ite.hasNext()) {
/*  94 */       Object[] obj = ite.next();
/*  95 */       ZYD01DTO d01dto = new ZYD01DTO();
/*  96 */       d01dto.setAab301((obj[0] == null) ? "" : obj[0].toString());
/*  97 */       d01dto.setAae140((obj[1] == null) ? "" : obj[1].toString());
/*  98 */       d01dto.setBac213((obj[2] == null) ? "" : obj[2].toString());
/*  99 */       d01dto.setAae030((obj[3] == null) ? "" : obj[3].toString());
/* 100 */       d01dto.setAae031((obj[4] == null) ? "" : obj[4].toString());
/* 101 */       d01dto.setAaa027(aab301);
/* 102 */       zyd01lst.add(d01dto);
/*     */     } 
/* 104 */     return zyd01lst;
/*     */   }
/*     */   
/*     */   public ZY7106DTO get7106(Long aaz308) throws AppException {
/* 108 */     HBSession sess = HBUtil.getHBSession();
/* 109 */     ZY7106DTO zy7106dto = new ZY7106DTO();
/* 110 */     zy7106dto.setAKC336("0");
/* 111 */     List<?> akc336jine = sess.createSQLQuery("select nvl(akc336,0) akc336 from zy_7106 a where (aaz308,aaz159) in (select aaz308,max(aaz159) from zy_7106 where aaz308=" + aaz308 + " group by aaz308)").list();
/* 112 */     if (akc336jine.size() > 0) {
/* 113 */       zy7106dto.setAKC336(akc336jine.get(0).toString());
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 118 */     SQLQuery query1 = sess.createSQLQuery("select aab301,aae140,bac213,aae030,aae031 from ZY_D01 where aaz308=:aaz308 and aae140='310' order by xh");
/* 119 */     query1.setLong("aaz308", aaz308.longValue());
/* 120 */     Iterator<Object[]> ite1 = query1.list().iterator();
/* 121 */     Long aae201 = Long.valueOf(0L);
/* 122 */     while (ite1.hasNext()) {
/* 123 */       Object[] obj = ite1.next();
/* 124 */       ZYD01DTO d01dto = new ZYD01DTO();
/* 125 */       zy7106dto.setAac077((obj[0] == null) ? "" : obj[0].toString());
/* 126 */       aae201 = Long.valueOf(aae201.longValue() + Long.parseLong((obj[2] == null) ? "" : obj[2].toString()));
/*     */     } 
/* 128 */     zy7106dto.setAae201(aae201.toString());
/* 129 */     return zy7106dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long checkPersonMedicalInsureState(Long aac001) throws AppException {
/* 139 */     OldageTransinApplysBS bs = new OldageTransinApplysBS();
/*     */     
/* 141 */     List<ArchiveregDTO.ArchiveInsurePara> lst = bs.getInsuranceInfo(aac001, "20");
/* 142 */     if (lst != null && !lst.isEmpty()) {
/* 143 */       ArchiveregDTO.ArchiveInsurePara p = lst.get(0);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 148 */       return p.getAaz159();
/*     */     } 
/* 150 */     throw new AppException("璇ヤ汉鍛樺尰鐤楅櫓绉嶄笉鏄湪鑱岀即璐圭姸鎬侊紝鏃犳硶鍋氬熀閲戠殑寮傚湴杞叆锛?);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MedTransinApplyDTO getSIInfo(String aac079) throws AppException {
/* 156 */     MedTransinApplyEventBS bsout = new MedTransinApplyEventBS();
/* 157 */     MedTransinApplyDTO retdto = new MedTransinApplyDTO();
/* 158 */     retdto = bsout.getSIInfo(aac079);
/* 159 */     return retdto;
/*     */   }
/*     */   
/*     */   public void saveSIInfo(MedTransinApplyDTO dto) throws AppException {
/* 163 */     MedTransinApplyEventBS bs = new MedTransinApplyEventBS();
/* 164 */     bs.saveSIInfo(dto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedTransinApplyDTO getMedTransinApplyReason(Long aac001, Long aaz159) throws AppException {
/* 175 */     AccoutPublicBS bs = new AccoutPublicBS();
/*     */     
/* 177 */     MedTransinApplyDTO dto = new MedTransinApplyDTO();
/* 178 */     dto.getClass(); MedTransinApplyDTO.MedTransinApplyPara p = new MedTransinApplyDTO.MedTransinApplyPara(dto);
/*     */     
/* 180 */     p.setAae200(bs.getLikePayForMonths(aaz159));
/* 181 */     Long aae201 = MedicalAccountBS.getCollectMonths(aac001, aaz159);
/* 182 */     if (aae201 == null) {
/* 183 */       aae201 = Long.valueOf(0L);
/*     */     }
/* 185 */     p.setAae201(aae201.toString());
/* 186 */     dto.setMedTransinApplyPara(p);
/* 187 */     return dto;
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
/*     */   public List<FundTransInDetailDTO> fundTransInDetail(String ead134, String aaa121, String ead164, String aac003) throws AppException {
/* 200 */     FundTransInRegEventBS bs = new FundTransInRegEventBS();
/* 201 */     return bs.fundTransInDetail(ead134, aaa121, ead164, aac003);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String save(MedTransinApplyDTO medTransinApplyDTO) throws Exception {
/* 210 */     Long aaz002 = null;
/*     */     try {
/* 212 */       aaz002 = BusinessLogBS.initializeBusLog("A20023", "1");
/* 213 */     } catch (Exception e) {
/* 214 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 216 */     String jyxx = checkKc05(medTransinApplyDTO.getAac001(), medTransinApplyDTO.getAkc111());
/* 217 */     MedTransinApplyEventBS medTransinApplyEventBS = new MedTransinApplyEventBS();
/* 218 */     medTransinApplyDTO.setAaz002(aaz002);
/* 219 */     medTransinApplyEventBS.setMedTransinApplyDTO(medTransinApplyDTO);
/* 220 */     medTransinApplyEventBS.save();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 251 */     if (medTransinApplyDTO.getAaz308_7106() != null && !medTransinApplyDTO.getAaz308_7106().equals("") && !medTransinApplyDTO.getAaz308_7106().equals("null")) {
/* 252 */       (new TaskTableBS()).SaveZy_7106Zhu(Long.valueOf(Long.parseLong(medTransinApplyDTO.getAaz308_7106())), medTransinApplyDTO.getAac001().toString(), aaz002);
/*     */     }
/*     */     
/* 255 */     AuditManager.addAudit(aaz002);
/* 256 */     return jyxx;
/*     */   }
/*     */   
/*     */   public String checkKc05(Long aac001, Double akc111) throws AppException {
/* 260 */     HBSession sess = HBUtil.getHBSession();
/* 261 */     Query query = sess.createQuery("from Kc05 a where a.aac001=:aac001 and a.akc111=:akc111 ");
/* 262 */     query.setLong("aac001", aac001.longValue());
/* 263 */     query.setDouble("akc111", akc111.doubleValue());
/* 264 */     List<Kc05> kc05Lst = query.list();
/* 265 */     if (kc05Lst != null && !kc05Lst.isEmpty()) {
/* 266 */       String jyxx = "鏈湴宸插瓨鍦ㄧ浉鍚岄噾棰濈殑杞叆璁板綍";
/* 267 */       return jyxx;
/*     */     } 
/* 269 */     return null;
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 281 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/*     */     try {
/* 367 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 368 */     } catch (Exception e) {
/* 369 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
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
/*     */   
/*     */   public Boolean checkPerson(Long aac001) throws AppException {
/* 386 */     HBSession session = HBUtil.getHBSession();
/* 387 */     Query query = session.createQuery(" from Kc05 a where a.eac071  in ('0','1','4') and a.aac001=" + aac001);
/* 388 */     List<Kc05> list = query.list();
/* 389 */     if (list != null && !list.isEmpty()) {
/* 390 */       return Boolean.valueOf(false);
/*     */     }
/* 392 */     return Boolean.valueOf(true);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\medtransinapply\MedTransinApplyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
