/*     */ package WEB.com.insigma.siis.local.module.xianshangylzy.ybzr;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccoutPublicBS;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.MedTransinApplyDTO;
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
/*     */ import com.insigma.siis.local.business.xianshangylzy.ybzr.MedTransinApplyEventBS;
/*     */ import com.insigma.siis.local.module.xianshangylzy.ybzr.ZYD01;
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
/*     */ public class ylydzrShVS
/*     */   extends VSSupport
/*     */ {
/*     */   public Boolean checkPersonIsMedicalTransferOrNot(Long aac001) throws AppException {
/*  50 */     if (!AuditingBS.checkPersonAuditingIsDoneOrNot(aac001, "kc05", "A20023").booleanValue()) {
/*  51 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囧尰淇濆紓鍦拌浆鍏ョ敵璇凤紝浣嗘湭瀹℃牳锛岃鍘诲鏍哥獥鍙ｏ紒");
/*     */     }
/*     */ 
/*     */     
/*  55 */     return Boolean.valueOf(false);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<ZYD12> getzyd12(Long aaz308) throws AppException {
/*  60 */     HBSession sess = HBUtil.getHBSession();
/*  61 */     List<ZYD12> zyd12lst = new ArrayList<ZYD12>();
/*  62 */     SQLQuery query = sess.createSQLQuery("select aaz159,aaz308,bke262,bke265,bke554 from ZY_D12 where aaz308=:aaz308");
/*  63 */     query.setLong("aaz308", aaz308.longValue());
/*  64 */     Iterator<Object[]> ite = query.list().iterator();
/*  65 */     while (ite.hasNext()) {
/*  66 */       Object[] obj = ite.next();
/*  67 */       ZYD12 d12dto = new ZYD12();
/*  68 */       d12dto.setAaz159(Long.valueOf(Long.parseLong(obj[0].toString())));
/*  69 */       d12dto.setAaz308(Long.valueOf(Long.parseLong(obj[1].toString())));
/*  70 */       d12dto.setBke262((obj[2] == null) ? "" : obj[2].toString());
/*  71 */       d12dto.setBke265((obj[3] == null) ? "" : obj[3].toString());
/*  72 */       d12dto.setBke554((obj[4] == null) ? "" : obj[4].toString());
/*  73 */       zyd12lst.add(d12dto);
/*     */     } 
/*  75 */     return zyd12lst;
/*     */   }
/*     */ 
/*     */   
/*     */   public Long getzyd01(Long aaz308, Long aac001) throws AppException {
/*  80 */     HBSession sess = HBUtil.getHBSession();
/*  81 */     String aab301 = "330400";
/*  82 */     List<?> aab301List = sess.createSQLQuery("select b.aab301 from ac20ac25 a,ae10 b where a.aaz001=b.aaz001 and  aac001=" + aac001 + " and aae140=20 and aac031=1").list();
/*  83 */     if (aab301List.size() > 0) {
/*  84 */       aab301 = aab301List.get(0).toString();
/*     */     }
/*     */ 
/*     */     
/*  88 */     List<ZYD01DTO> zyd01lst = new ArrayList<ZYD01DTO>();
/*  89 */     SQLQuery query = sess.createSQLQuery("select nvl(sum(bac213),0) aae021 from ZY_D01 where aaz308=:aaz308 and aae140='310'");
/*  90 */     query.setLong("aaz308", aaz308.longValue());
/*  91 */     List<E> ite = query.list();
/*  92 */     Long aae021 = Long.valueOf(0L);
/*  93 */     if (ite.size() > 0) {
/*  94 */       aae021 = Long.valueOf(Long.parseLong(ite.get(0).toString()));
/*     */     }
/*     */     
/*  97 */     return aae021;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<ZYD01> get2zyd01(String aga001) throws AppException {
/* 104 */     HBSession sess = HBUtil.getHBSession();
/* 105 */     List<ZYD01> zyd01lst = new ArrayList<ZYD01>();
/* 106 */     SQLQuery query = sess.createSQLQuery("select a.aaz308,a.aab301,max(a.aae031) aae031,(select aac001 from ac01 where (aae135,aac003)=(select aac002,aac003 from zy_7106 where aaz308=a.aaz308)) aac001,to_char(sysdate,'yyyymm') sysd,(select aac003 from zy_7106 where aaz308=a.aaz308) aac003,(select nvl(akc336,0) from zy_7106 where aaz308=a.aaz308) akc336 from ZY_D01 a where exists(select 1 from TASK_TABLE where cmd=7106 and aaz308=a.aaz308 and aae016=0 and aae100=1 and aga001=:aga001) group by a.aaz308,a.aab301 order by aae031 desc");
/* 107 */     query.setString("aga001", aga001);
/* 108 */     Iterator<Object[]> ite = query.list().iterator();
/* 109 */     while (ite.hasNext()) {
/* 110 */       Object[] obj = ite.next();
/* 111 */       ZYD01 d01dto = new ZYD01();
/* 112 */       d01dto.setAaz308(Long.valueOf(Long.parseLong(obj[0].toString())));
/* 113 */       d01dto.setAab301((obj[1] == null) ? "" : obj[1].toString());
/* 114 */       d01dto.setAae031((obj[2] == null) ? "" : obj[2].toString());
/* 115 */       d01dto.setAac001((obj[3] == null) ? "" : obj[3].toString());
/* 116 */       d01dto.setSysdate((obj[4] == null) ? "" : obj[4].toString());
/* 117 */       d01dto.setAac003((obj[5] == null) ? "" : obj[5].toString());
/* 118 */       d01dto.setAkc336((obj[6] == null) ? "" : obj[6].toString());
/*     */ 
/*     */       
/* 121 */       zyd01lst.add(d01dto);
/*     */     } 
/* 123 */     return zyd01lst;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<ZYD01> getgrid(String aaz308) throws AppException {
/* 129 */     HBSession sess = HBUtil.getHBSession();
/* 130 */     List<ZYD01> zyd01lst = new ArrayList<ZYD01>();
/* 131 */     SQLQuery query = sess.createSQLQuery("select distinct nvl((select aab301 from jgzhb where aab303=a.aab301 and rownum=1),a.aab301) aab301,a.aae030,a.aae031 from ZY_D01 a where a.aae140='310' and a.aaz308=:aaz308");
/* 132 */     query.setString("aaz308", aaz308);
/* 133 */     Iterator<Object[]> ite = query.list().iterator();
/* 134 */     while (ite.hasNext()) {
/* 135 */       Object[] obj = ite.next();
/* 136 */       ZYD01 d01dto = new ZYD01();
/* 137 */       d01dto.setAab301((obj[0] == null) ? "" : obj[0].toString());
/* 138 */       d01dto.setAae030((obj[1] == null) ? "" : obj[1].toString());
/* 139 */       d01dto.setAae031((obj[2] == null) ? "" : obj[2].toString());
/*     */       
/* 141 */       zyd01lst.add(d01dto);
/*     */     } 
/* 143 */     return zyd01lst;
/*     */   }
/*     */   
/*     */   public ZY7106DTO get7106(Long aaz308) throws AppException {
/* 147 */     HBSession sess = HBUtil.getHBSession();
/* 148 */     ZY7106DTO zy7106dto = new ZY7106DTO();
/* 149 */     zy7106dto.setAKC336("0");
/* 150 */     List<?> akc336jine = sess.createSQLQuery("select nvl(akc336,0) akc336 from zy_7106 a where (aaz308,aaz159) in (select aaz308,max(aaz159) from zy_7106 where aaz308=" + aaz308 + " group by aaz308)").list();
/* 151 */     if (akc336jine.size() > 0) {
/* 152 */       zy7106dto.setAKC336(akc336jine.get(0).toString());
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 157 */     SQLQuery query1 = sess.createSQLQuery("select aab301,aae140,bac213,aae030,aae031 from ZY_D01 where aaz308=:aaz308 and aae140='310' order by xh");
/* 158 */     query1.setLong("aaz308", aaz308.longValue());
/* 159 */     Iterator<Object[]> ite1 = query1.list().iterator();
/* 160 */     Long aae201 = Long.valueOf(0L);
/* 161 */     while (ite1.hasNext()) {
/* 162 */       Object[] obj = ite1.next();
/* 163 */       ZYD01DTO d01dto = new ZYD01DTO();
/* 164 */       zy7106dto.setAac077((obj[0] == null) ? "" : obj[0].toString());
/* 165 */       aae201 = Long.valueOf(aae201.longValue() + Long.parseLong((obj[2] == null) ? "" : obj[2].toString()));
/*     */     } 
/* 167 */     zy7106dto.setAae201(aae201.toString());
/* 168 */     return zy7106dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long checkPersonMedicalInsureState(Long aac001) throws AppException {
/* 178 */     OldageTransinApplysBS bs = new OldageTransinApplysBS();
/*     */     
/* 180 */     List<ArchiveregDTO.ArchiveInsurePara> lst = bs.getInsuranceInfo(aac001, "20");
/* 181 */     if (lst != null && !lst.isEmpty()) {
/* 182 */       ArchiveregDTO.ArchiveInsurePara p = lst.get(0);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 187 */       return p.getAaz159();
/*     */     } 
/* 189 */     throw new AppException("璇ヤ汉鍛樺尰鐤楅櫓绉嶄笉鏄湪鑱岀即璐圭姸鎬侊紝鏃犳硶鍋氬熀閲戠殑寮傚湴杞叆锛?);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MedTransinApplyDTO getSIInfo(String aac079) throws AppException {
/* 195 */     MedTransinApplyEventBS bsout = new MedTransinApplyEventBS();
/* 196 */     MedTransinApplyDTO retdto = new MedTransinApplyDTO();
/* 197 */     retdto = bsout.getSIInfo(aac079);
/* 198 */     return retdto;
/*     */   }
/*     */   
/*     */   public void saveSIInfo(MedTransinApplyDTO dto) throws AppException {
/* 202 */     MedTransinApplyEventBS bs = new MedTransinApplyEventBS();
/* 203 */     bs.saveSIInfo(dto);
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
/* 214 */     AccoutPublicBS bs = new AccoutPublicBS();
/*     */     
/* 216 */     MedTransinApplyDTO dto = new MedTransinApplyDTO();
/* 217 */     dto.getClass(); MedTransinApplyDTO.MedTransinApplyPara p = new MedTransinApplyDTO.MedTransinApplyPara(dto);
/*     */     
/* 219 */     p.setAae200(bs.getLikePayForMonths(aaz159));
/* 220 */     Long aae201 = MedicalAccountBS.getCollectMonths(aac001, aaz159);
/* 221 */     if (aae201 == null) {
/* 222 */       aae201 = Long.valueOf(0L);
/*     */     }
/* 224 */     p.setAae201(aae201.toString());
/* 225 */     dto.setMedTransinApplyPara(p);
/* 226 */     return dto;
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
/* 239 */     FundTransInRegEventBS bs = new FundTransInRegEventBS();
/* 240 */     return bs.fundTransInDetail(ead134, aaa121, ead164, aac003);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String save(MedTransinApplyDTO medTransinApplyDTO) throws Exception {
/* 249 */     Long aaz002 = null;
/*     */     try {
/* 251 */       aaz002 = BusinessLogBS.initializeBusLog("X20023", "1");
/* 252 */     } catch (Exception e) {
/* 253 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 255 */     String jyxx = checkKc05(medTransinApplyDTO.getAac001(), medTransinApplyDTO.getAkc111());
/* 256 */     if (!medTransinApplyDTO.getZhij().equals("1")) {
/* 257 */       MedTransinApplyEventBS medTransinApplyEventBS = new MedTransinApplyEventBS();
/* 258 */       medTransinApplyDTO.setAaz002(aaz002);
/* 259 */       medTransinApplyEventBS.setMedTransinApplyDTO(medTransinApplyDTO);
/* 260 */       medTransinApplyEventBS.save();
/* 261 */       if (medTransinApplyDTO.getAaz308_7106() != null && !medTransinApplyDTO.getAaz308_7106().equals("") && !medTransinApplyDTO.getAaz308_7106().equals("null")) {
/* 262 */         (new TaskTableBS()).SaveZy_7106Zhu(Long.valueOf(Long.parseLong(medTransinApplyDTO.getAaz308_7106())), medTransinApplyDTO.getAac001().toString(), aaz002);
/*     */       }
/*     */     } else {
/* 265 */       MedTransinApplyEventBS medTransinApplyEventBS = new MedTransinApplyEventBS();
/* 266 */       medTransinApplyDTO.setAaz002(aaz002);
/* 267 */       medTransinApplyEventBS.setMedTransinApplyDTO(medTransinApplyDTO);
/* 268 */       medTransinApplyEventBS.saveError();
/* 269 */       (new TaskTableBS()).SaveZy_7106Zhu(Long.valueOf(Long.parseLong(medTransinApplyDTO.getAaz308_7106())), medTransinApplyDTO.getAac001().toString(), aaz002);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 275 */     AuditManager.addAudit(aaz002);
/* 276 */     return jyxx;
/*     */   }
/*     */ 
/*     */   
/*     */   public String checkKc05(Long aac001, Double akc111) throws AppException {
/* 281 */     HBSession sess = HBUtil.getHBSession();
/* 282 */     Query query = sess.createQuery("from Kc05 a where a.aac001=:aac001 and a.akc111=:akc111 ");
/* 283 */     query.setLong("aac001", aac001.longValue());
/* 284 */     query.setDouble("akc111", akc111.doubleValue());
/* 285 */     List<Kc05> kc05Lst = query.list();
/* 286 */     if (kc05Lst != null && !kc05Lst.isEmpty()) {
/* 287 */       String jyxx = "鏈湴宸插瓨鍦ㄧ浉鍚岄噾棰濈殑杞叆璁板綍";
/* 288 */       return jyxx;
/*     */     } 
/* 290 */     return null;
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 303 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 330 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 331 */     } catch (Exception e) {
/* 332 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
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
/* 349 */     HBSession session = HBUtil.getHBSession();
/* 350 */     Query query = session.createQuery(" from Kc05 a where a.eac071  in ('0','1','4') and a.aac001=" + aac001);
/* 351 */     List<Kc05> list = query.list();
/* 352 */     if (list != null && !list.isEmpty()) {
/* 353 */       return Boolean.valueOf(false);
/*     */     }
/* 355 */     return Boolean.valueOf(true);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\xianshangylzy\ybzr\ylydzrShVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
